package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class m2 extends AsyncTask {

    /* renamed from: c, reason: collision with root package name */
    public static final String f136175c = "https://" + w9.a(R.string.fxu) + "/tencentMapTouch/app/download/wx_android_download_ico.png";

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f136176a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f136177b;

    public m2(Context context, View view) {
        this.f136176a = new WeakReference(context);
        this.f136177b = new WeakReference(view);
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) throws IOException {
        String[] strArr = (String[]) objArr;
        Context context = (Context) this.f136176a.get();
        if (context == null) {
            return "";
        }
        InputStream inputStreamOpenStream = null;
        if (!w4.s(context)) {
            x3.h(new k2(this, context));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TrackMapUI", "fail, network not ready", null);
            return "";
        }
        if (!eo.i.b()) {
            x3.h(new l2(this, context));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TrackMapUI", "fail, sdcard not ready", null);
            return "";
        }
        if (strArr.length != 1) {
            return "";
        }
        try {
            try {
                inputStreamOpenStream = new URL(strArr[0]).openStream();
                byte[] bArr = new byte[1024];
                inputStreamOpenStream.read(bArr);
                String str = new String(bArr);
                try {
                    inputStreamOpenStream.close();
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TrackMapUI", "download json, close input stream failure, msg: %s.", e16.getMessage());
                }
                return str;
            } catch (Throwable th6) {
                if (inputStreamOpenStream != null) {
                    try {
                        inputStreamOpenStream.close();
                    } catch (Exception e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TrackMapUI", "download json, close input stream failure, msg: %s.", e17.getMessage());
                    }
                }
                throw th6;
            }
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TrackMapUI", "download failure, msg: %s.", e18.getMessage());
            if (inputStreamOpenStream == null) {
                return "";
            }
            try {
                inputStreamOpenStream.close();
                return "";
            } catch (Exception e19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TrackMapUI", "download json, close input stream failure, msg: %s.", e19.getMessage());
                return "";
            }
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        String str = (String) obj;
        View view = (View) this.f136177b.get();
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/TrackMapUI$GetTencentMapDownloadInfoTask", "onPostExecute", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/location/ui/impl/TrackMapUI$GetTencentMapDownloadInfoTask", "onPostExecute", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Context context = (Context) this.f136176a.get();
        if (context == null) {
            return;
        }
        try {
            if (x8.K0(str)) {
                return;
            }
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("apkInfos");
            if (jSONArrayOptJSONArray == null) {
                co.a.makeText(context, context.getString(R.string.ju8), 0).show();
                return;
            }
            int length = jSONArrayOptJSONArray.length();
            Intent intent = new Intent();
            for (int i16 = 0; i16 < length; i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optString("cid").equals("00008")) {
                    String strOptString = jSONObjectOptJSONObject.optString("apkPath");
                    String strOptString2 = jSONObjectOptJSONObject.optString("size");
                    long jLongValue = TextUtils.isDigitsOnly(strOptString2) ? Long.valueOf(strOptString2).longValue() : 0L;
                    String strOptString3 = jSONObjectOptJSONObject.optString("md5");
                    if (jLongValue > 0 && !eo.i.c(jLongValue)) {
                        co.a.makeText(context, context.getString(R.string.ju_), 0).show();
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TrackMapUI", "fail, not enough space, require size = " + jLongValue, null);
                        return;
                    }
                    if (x8.K0(strOptString)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TrackMapUI", "doAddDownloadTask fail, url is null", null);
                        return;
                    }
                    intent.putExtra("task_name", "TencentMap");
                    intent.putExtra("task_url", strOptString);
                    intent.putExtra("task_size", jLongValue);
                    intent.putExtra("file_md5", strOptString3);
                    intent.putExtra("thumb_url", f136175c);
                    intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "\u817e\u8baf\u5730\u56fe");
                    intent.addFlags(268435456);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewDownloadUI", intent, null);
                    return;
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TrackMapUI", "deal json string failure, msg: %s.", e16.getMessage());
            co.a.makeText(context, context.getString(R.string.ju8), 0).show();
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        View view = (View) this.f136177b.get();
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/TrackMapUI$GetTencentMapDownloadInfoTask", "onPreExecute", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/location/ui/impl/TrackMapUI$GetTencentMapDownloadInfoTask", "onPreExecute", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
