package ss1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;
import com.tencent.mm.plugin.downloader_app.api.DownloadWidgetTaskInfo;
import com.tencent.mm.plugin.downloader_app.model.i0;
import com.tencent.mm.plugin.downloader_app.model.k0;
import com.tencent.mm.plugin.downloader_app.model.r0;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import gx.v1;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes.dex */
public class q extends bv4.w implements ts1.s {
    public static String ga(String str) throws JSONException, UnsupportedEncodingException {
        JSONObject jSONObject = null;
        if (!x8.K0(str)) {
            try {
                str = URLDecoder.decode(str, ProtocolPackage.ServerEncoding);
            } catch (UnsupportedEncodingException unused) {
            }
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception unused2) {
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject.optInt("OpInWidget") == 1) {
            jSONObject.remove("OpInWidget");
        }
        try {
            jSONObject.put("DownloadInWidget", 1);
        } catch (JSONException unused3) {
        }
        try {
            return URLEncoder.encode(jSONObject.toString(), ProtocolPackage.ServerEncoding);
        } catch (UnsupportedEncodingException unused4) {
            return str;
        }
    }

    public long aa(com.tencent.mm.plugin.downloader_app.model.a aVar, ts1.b bVar) {
        aVar.f91880j = ga(aVar.f91880j);
        return com.tencent.mm.plugin.downloader_app.model.o.c(aVar, bVar);
    }

    public LinkedList da() {
        r0.d();
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(r0.f91957a);
        if (x8.L0(linkedList)) {
            return null;
        }
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            DownloadWidgetTaskInfo downloadWidgetTaskInfo = new DownloadWidgetTaskInfo();
            downloadWidgetTaskInfo.f91864d = str;
            ((v1) ((hx.v1) n0.c(hx.v1.class))).getClass();
            FileDownloadTaskInfo fileDownloadTaskInfoQ = com.tencent.mm.plugin.downloader.model.r0.i().q(str);
            if (fileDownloadTaskInfoQ != null) {
                downloadWidgetTaskInfo.f91865e = fileDownloadTaskInfoQ.f91600d;
                int i16 = fileDownloadTaskInfoQ.f91602f;
                downloadWidgetTaskInfo.f91870m = i16;
                if (i16 == 1) {
                    downloadWidgetTaskInfo.f91866f = "downloading";
                } else if (i16 == 2) {
                    downloadWidgetTaskInfo.f91866f = "download_pause";
                } else if (i16 == 3) {
                    downloadWidgetTaskInfo.f91866f = "download_succ";
                } else if (i16 != 4) {
                    downloadWidgetTaskInfo.f91866f = "default";
                } else {
                    downloadWidgetTaskInfo.f91866f = "download_fail";
                }
                long j16 = fileDownloadTaskInfoQ.f91607n;
                if (j16 > 0) {
                    long j17 = fileDownloadTaskInfoQ.f91606m;
                    downloadWidgetTaskInfo.f91867g = (int) ((100 * j17) / j16);
                    downloadWidgetTaskInfo.f91869i = (j17 * 100.0f) / j16;
                }
                if (fileDownloadTaskInfoQ.f91611r) {
                    downloadWidgetTaskInfo.f91868h = true;
                }
                linkedList2.add(downloadWidgetTaskInfo);
            }
        }
        return linkedList2;
    }

    public void fa(Context context, Bundle bundle) {
        if (context == null || bundle == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtras(bundle);
        if (!((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.game_luggage, true)) {
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        } else {
            if (x8.K0(intent.getStringExtra("rawUrl"))) {
                return;
            }
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        }
    }

    public boolean ma() {
        LinkedList linkedList = k0.f91919v;
        i0.f91916a.getClass();
        boolean z16 = r4.H("download_app").getBoolean("show_red_dot", false);
        if (z16) {
            if (System.currentTimeMillis() - r4.H("download_app").getLong("red_dot_create_time", 0L) > 86400) {
                r4.H("download_app").putBoolean("show_red_dot", false);
                r4.H("download_app").putLong("red_dot_create_time", 0L);
                return false;
            }
        }
        return z16;
    }

    public void sa(Context context, Intent intent, ts1.c cVar) {
        if (context == null) {
            if (cVar != null) {
                cVar.a();
                return;
            }
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        intent.getExtras();
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.setClass(context, DownloadMainUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/downloader_app/DownloaderAppDelegateImpl", "startDownloadManager", "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/plugin/downloader_app/api/DownloadAppCallback$StartDownloadManagerCallBack;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/downloader_app/DownloaderAppDelegateImpl", "startDownloadManager", "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/plugin/downloader_app/api/DownloadAppCallback$StartDownloadManagerCallBack;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (cVar != null) {
            cVar.a();
        }
    }
}
