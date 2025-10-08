package com.tencent.mm.plugin.appbrand.ipc;

import android.webkit.ValueCallback;
import com.tencent.mm.miniutil.MiniReaderConstants$MiniQbFloatBallMenuActionBrandEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class c0 implements i0 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandTaskProxyUI f73985a;

    public c0(AppBrandTaskProxyUI appBrandTaskProxyUI) {
        this.f73985a = appBrandTaskProxyUI;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.i0
    public void a(Object obj) {
        if (obj instanceof MiniReaderConstants$MiniQbFloatBallMenuActionBrandEvent) {
            MiniReaderConstants$MiniQbFloatBallMenuActionBrandEvent miniReaderConstants$MiniQbFloatBallMenuActionBrandEvent = (MiniReaderConstants$MiniQbFloatBallMenuActionBrandEvent) obj;
            if (miniReaderConstants$MiniQbFloatBallMenuActionBrandEvent != null) {
                AppBrandTaskProxyUI appBrandTaskProxyUI = this.f73985a;
                if (appBrandTaskProxyUI.f73956r != null) {
                    String str = appBrandTaskProxyUI.f73958t;
                    String str2 = miniReaderConstants$MiniQbFloatBallMenuActionBrandEvent.f65097e;
                    if (!x8.D0(str2, str)) {
                        m2.e("MicroMsg.AppBrandTaskProxyUI", "MiniQbFloatBallMenuActionEvent event.filePath:%s filePath:%s", str2, appBrandTaskProxyUI.f73958t);
                        return;
                    }
                    int i16 = miniReaderConstants$MiniQbFloatBallMenuActionBrandEvent.f65096d;
                    m2.j("MicroMsg.AppBrandTaskProxyUI", "MiniQbFloatBallMenuActionEvent event.action:%s", Integer.valueOf(i16));
                    if (i16 != 1) {
                        if (i16 == 2) {
                            appBrandTaskProxyUI.f73956r.B(false);
                            if (!appBrandTaskProxyUI.f73964z) {
                                appBrandTaskProxyUI.f73963y = false;
                                oc0.r rVar = (oc0.r) bv4.n0.c(oc0.r.class);
                                String str3 = appBrandTaskProxyUI.f73960v;
                                String str4 = appBrandTaskProxyUI.f73958t;
                                ((nc0.u) rVar).getClass();
                                com.tencent.mm.xwebutil.i.a(appBrandTaskProxyUI, str3, str4);
                                oc0.s sVar = (oc0.s) bv4.n0.c(oc0.s.class);
                                AppBrandTaskProxyUI appBrandTaskProxyUI2 = this.f73985a;
                                ((nc0.w) sVar).da(false, false, false, false, appBrandTaskProxyUI2, appBrandTaskProxyUI2.f73958t, appBrandTaskProxyUI2.f73961w, appBrandTaskProxyUI2.f73959u, appBrandTaskProxyUI2.f73960v, 10, appBrandTaskProxyUI2.B, appBrandTaskProxyUI2.A, true, appBrandTaskProxyUI2.f73957s, appBrandTaskProxyUI2.f73962x);
                                return;
                            }
                            oc0.s sVar2 = (oc0.s) bv4.n0.c(oc0.s.class);
                            AppBrandTaskProxyUI appBrandTaskProxyUI3 = this.f73985a;
                            String str5 = appBrandTaskProxyUI3.f73958t;
                            String str6 = appBrandTaskProxyUI3.f73961w;
                            String str7 = appBrandTaskProxyUI3.f73959u;
                            String str8 = appBrandTaskProxyUI3.f73960v;
                            ValueCallback valueCallback = appBrandTaskProxyUI3.B;
                            ValueCallback valueCallback2 = appBrandTaskProxyUI3.C;
                            String str9 = appBrandTaskProxyUI3.f73957s;
                            ((nc0.w) sVar2).getClass();
                            xn0.c.g(false, false, false, appBrandTaskProxyUI3, str5, str6, str7, str8, 10, valueCallback, valueCallback2, true, str9, false);
                            return;
                        }
                        if (i16 == 4) {
                            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).da(appBrandTaskProxyUI, appBrandTaskProxyUI.f73958t, new b0(this));
                            return;
                        } else if (i16 != 8) {
                            return;
                        }
                    }
                    appBrandTaskProxyUI.f73956r.B(true);
                    return;
                }
            }
            m2.e("MicroMsg.AppBrandTaskProxyUI", "MiniQbFloatBallMenuActionEvent fail", null);
        }
    }
}
