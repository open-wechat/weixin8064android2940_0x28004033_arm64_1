package com.tencent.mm.plugin.webview.ui.tools.liteappapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.plugin.lite.ui.WxaLiteAppApiProxyUI;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import i40.g0;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import pp4.u;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/liteappapi/e;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "a", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class e extends p {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/liteappapi/e$a;", "Lcom/tencent/mm/ipcinvoker/i;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
    @ve0.a
    public static final class a implements com.tencent.mm.ipcinvoker.i<Bundle, IPCString> {
        /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0086 A[Catch: Exception -> 0x00c1, TryCatch #0 {Exception -> 0x00c1, blocks: (B:12:0x003d, B:37:0x0076, B:39:0x0086, B:40:0x009c, B:42:0x00ad, B:43:0x00b1, B:30:0x0067, B:25:0x005b, B:17:0x0049), top: B:50:0x003d }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x009c A[Catch: Exception -> 0x00c1, TryCatch #0 {Exception -> 0x00c1, blocks: (B:12:0x003d, B:37:0x0076, B:39:0x0086, B:40:0x009c, B:42:0x00ad, B:43:0x00b1, B:30:0x0067, B:25:0x005b, B:17:0x0049), top: B:50:0x003d }] */
        @Override // com.tencent.mm.ipcinvoker.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void invoke(java.lang.Object r10, com.tencent.mm.ipcinvoker.r r11) {
            /*
                Method dump skipped, instructions count: 226
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.ui.tools.liteappapi.e.a.invoke(java.lang.Object, com.tencent.mm.ipcinvoker.r):void");
        }
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        m2.j("MicroMsg.LiteAppJsApiOpenCameraForImageSearch", "[openCameraForImageSearch] app = " + str + ", data = " + jSONObject, null);
        Context contextC = c();
        o.f(contextC, "getContext(...)");
        ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
        if (u.a((Activity) contextC, "android.permission.CAMERA", 18, "", "")) {
            VideoTransPara videoTransPara = new VideoTransPara();
            videoTransPara.f66757h = 10000;
            RecordConfigProvider recordConfigProviderF = RecordConfigProvider.f("", "", videoTransPara, 10000000, 16);
            Boolean bool = Boolean.TRUE;
            recordConfigProviderF.f146467s = bool;
            recordConfigProviderF.f146468t = Boolean.FALSE;
            recordConfigProviderF.f146470v = bool;
            recordConfigProviderF.f146463o.f61696o = is4.a.r(contextC, R.string.hku);
            Bundle bundle = new Bundle();
            bundle.putParcelable("media_provider", recordConfigProviderF);
            ((com.tencent.mm.feature.lite.i) ((g0) n0.c(g0.class))).getClass();
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.setClass(a3.f181960a, WxaLiteAppApiProxyUI.class);
            intent.putExtra("proxyui_action_code_key", 14);
            intent.putExtra("record_provider", (Parcelable) bundle.get("media_provider"));
            intent.putExtra("request_code", 4300);
            int i16 = vz2.j.f387536y + 1;
            vz2.j.f387536y = i16;
            vz2.j.f387537z.put(Integer.valueOf(i16), this);
            intent.putExtra("callback_id", vz2.j.f387536y);
            Context context = a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/lite/LiteAppFeatureService", "startWxaLiteProxyUI", "(Lcom/tencent/mm/plugin/lite/api/LiteAppJsApi;Landroid/os/Bundle;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/feature/lite/LiteAppFeatureService", "startWxaLiteProxyUI", "(Lcom/tencent/mm/plugin/lite/api/LiteAppJsApi;Landroid/os/Bundle;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public void i(String path, int i16) {
        o.g(path, "path");
        Bundle bundle = new Bundle();
        bundle.putString("key_image_path", path);
        bundle.putInt("key_img_source", i16);
        l.a(z9.f182649a, bundle, a.class, null);
    }
}
