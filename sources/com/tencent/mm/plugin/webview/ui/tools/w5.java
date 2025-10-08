package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class w5 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f176844d;

    /* renamed from: e, reason: collision with root package name */
    public final String f176845e;

    public w5(WeakReference weakReference, String str) {
        this.f176844d = weakReference;
        this.f176845e = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        WebViewLongClickHelper$ImageQBarData webViewLongClickHelper$ImageQBarData = (WebViewLongClickHelper$ImageQBarData) obj;
        z4 z4Var = (z4) this.f176844d.get();
        if (z4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "RecogQBarIPCCallBack helper == null", null);
            return;
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(webViewLongClickHelper$ImageQBarData.f173726e);
        String str = this.f176845e;
        String str2 = webViewLongClickHelper$ImageQBarData.f173726e;
        if (zK0 || !str2.equals(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "RecogQBarIPCCallBack   path error, data.mImagePath:" + str2 + "   path: " + str, null);
            return;
        }
        HashMap map = z4Var.f177522j;
        if (map.containsKey(str2)) {
            map.remove(str2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "RecogQBarIPCCallBack  remove filePath:".concat(str2), null);
        }
        if (!webViewLongClickHelper$ImageQBarData.f173727f) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "RecogQBarIPCCallBack  recog is fail:" + str, null);
            return;
        }
        z4Var.f177523k = Long.valueOf(System.currentTimeMillis());
        z4Var.f177524l = Long.valueOf(System.currentTimeMillis() - z4Var.f177525m.longValue());
        ArrayList arrayList = z4Var.f177513a;
        arrayList.clear();
        ArrayList arrayList2 = webViewLongClickHelper$ImageQBarData.f173725d;
        if (arrayList2 != null && arrayList2.size() > 0) {
            arrayList.add((ImageQBarDataBean) arrayList2.get(0));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "RecogQBarIPCCallBack  :" + arrayList.size(), null);
        com.tencent.mm.sdk.platformtools.x3.h(new j5(z4Var));
        z4Var.v();
    }
}
