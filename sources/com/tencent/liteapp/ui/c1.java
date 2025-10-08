package com.tencent.liteapp.ui;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import com.tencent.mm.plugin.lite.LiteAppCenter;

/* loaded from: classes12.dex */
public class c1 implements tc.g {

    /* renamed from: a */
    public int f27658a = 0;

    /* renamed from: b */
    public boolean f27659b = false;

    /* renamed from: c */
    public int f27660c = 0;

    /* renamed from: d */
    public final Handler f27661d = new Handler();

    /* renamed from: e */
    public final /* synthetic */ WxaLiteAppUI f27662e;

    public c1(WxaLiteAppUI wxaLiteAppUI) {
        this.f27662e = wxaLiteAppUI;
    }

    @Override // tc.g
    public void a(boolean z16, int i16) {
        int[] iArr = new int[2];
        WxaLiteAppUI wxaLiteAppUI = this.f27662e;
        wxaLiteAppUI.f27626r.getLocationInWindow(iArr);
        this.f27658a = i16 + iArr[1];
        this.f27659b = z16;
        rc.c.c("WxaLiteApp.WxaLiteAppUI", "keyboardStateChange shown=%b h=%d", Boolean.valueOf(z16), Integer.valueOf(this.f27658a));
        wxaLiteAppUI.getClass();
        boolean zC = tc.n.c(wxaLiteAppUI);
        wxaLiteAppUI.getClass();
        int iB = tc.n.b(wxaLiteAppUI, wxaLiteAppUI.D);
        if (zC != wxaLiteAppUI.Q || this.f27660c != iB) {
            wxaLiteAppUI.Q = zC;
            wxaLiteAppUI.G = iB;
            Context context = gc.c.f237189b;
            if (context == null) {
                kotlin.jvm.internal.o.o("appContext");
                throw null;
            }
            float f16 = context.getResources().getDisplayMetrics().density;
            float f17 = iB / f16;
            LiteAppCenter.setSystemBarHeight(wxaLiteAppUI.f27624q, -1.0f, f17, false);
            wxaLiteAppUI.getClass();
            Point pointC = yq.u.c(wxaLiteAppUI);
            if (!wxaLiteAppUI.P || pointC.x <= pointC.y * 1.2d) {
                int i17 = wxaLiteAppUI.f27628s;
                if (i17 != -1) {
                    LiteAppCenter.setSafeAreaInsets(wxaLiteAppUI.f27624q, 0.0f, i17 != 0 ? wxaLiteAppUI.H / f16 : 0.0f, 0.0f, (i17 == 3 || i17 == 7) ? f17 : 0.0f, true);
                }
            } else {
                LiteAppCenter.setSafeAreaInsets(wxaLiteAppUI.f27624q, wxaLiteAppUI.H / f16, 0.0f, f17, 0.0f, true);
            }
            rc.c.c("WxaLiteApp.WxaLiteAppUI", "onKeyboardStateChanged mShown=%b isShowNavigationBar=%b navigationBarHeight=%d", Boolean.valueOf(this.f27659b), Boolean.valueOf(wxaLiteAppUI.Q), Integer.valueOf(iB));
        }
        this.f27660c = iB;
        this.f27661d.postDelayed(new s0(this), 35L);
    }
}
