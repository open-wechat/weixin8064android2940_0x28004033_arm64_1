package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import v80.z1;
import w80.c2;
import w80.g2;
import w80.x1;

/* loaded from: classes6.dex */
public class j1 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f128678d;

    /* renamed from: e, reason: collision with root package name */
    public final String f128679e;

    public j1(WeakReference weakReference, String str) {
        this.f128678d = weakReference;
        this.f128679e = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        WebViewLongClickHelper$ImageQBarData webViewLongClickHelper$ImageQBarData = (WebViewLongClickHelper$ImageQBarData) obj;
        n1 n1Var = (n1) this.f128678d.get();
        if (n1Var == null) {
            m2.e("MicroMsg.WebViewLongClickHelper", "RecogQBarIPCCallBack helper == null", null);
            return;
        }
        boolean zK0 = x8.K0(webViewLongClickHelper$ImageQBarData.f128612e);
        String str = this.f128679e;
        String str2 = webViewLongClickHelper$ImageQBarData.f128612e;
        if (zK0 || !str2.equals(str)) {
            m2.e("MicroMsg.WebViewLongClickHelper", "RecogQBarIPCCallBack   path error, data.mImagePath:" + str2 + "   path: " + str, null);
            return;
        }
        HashMap map = n1Var.f128707j;
        if (map.containsKey(str2)) {
            map.remove(str2);
            m2.j("MicroMsg.WebViewLongClickHelper", "RecogQBarIPCCallBack  remove filePath:".concat(str2), null);
        }
        if (!webViewLongClickHelper$ImageQBarData.f128613f) {
            m2.e("MicroMsg.WebViewLongClickHelper", "RecogQBarIPCCallBack  recog is fail:" + str, null);
            return;
        }
        n1Var.f128708k = Long.valueOf(System.currentTimeMillis());
        n1Var.f128709l = Long.valueOf(System.currentTimeMillis() - n1Var.f128710m.longValue());
        ArrayList arrayList = n1Var.f128698a;
        arrayList.clear();
        ArrayList arrayList2 = webViewLongClickHelper$ImageQBarData.f128611d;
        if (arrayList2 != null && arrayList2.size() > 0) {
            arrayList.add((ImageQBarDataBean) arrayList2.get(0));
        }
        m2.j("MicroMsg.WebViewLongClickHelper", "RecogQBarIPCCallBack  :" + arrayList.size(), null);
        x3.h(new z0(n1Var));
        if (x8.L0(arrayList)) {
            m2.s("MicroMsg.WebViewLongClickHelper", "processGetWXACodeNickName mImageQBarDataList nil", null);
            return;
        }
        if (arrayList.size() != 1) {
            return;
        }
        ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) arrayList.get(0);
        c2 c2Var = (c2) bv4.n0.c(c2.class);
        int i16 = imageQBarDataBean.f149282e;
        String str3 = imageQBarDataBean.f149281d;
        ((z1) c2Var).getClass();
        if (com.tencent.mm.plugin.scanner.y0.e(i16, str3)) {
            m2.j("MicroMsg.WebViewLongClickHelper", "processGetWXACodeNickName", null);
            g2 g2Var = n1Var.f128704g;
            int i17 = imageQBarDataBean.f149282e;
            String str4 = imageQBarDataBean.f149281d;
            String str5 = n1Var.f128706i;
            x1 x1Var = new x1(str4);
            x1Var.f389784b = 4;
            x1Var.f389785c = str5;
            ((ScanCodeSheetItemLogic) g2Var).i(i17, x1Var);
        }
    }
}
