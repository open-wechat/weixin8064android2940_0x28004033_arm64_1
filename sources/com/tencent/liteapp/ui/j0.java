package com.tencent.liteapp.ui;

import android.content.Context;
import android.graphics.Point;
import android.os.Handler;
import com.tencent.mm.plugin.lite.LiteAppCenter;

/* loaded from: classes12.dex */
public class j0 implements tc.g {

    /* renamed from: a */
    public int f27705a = 0;

    /* renamed from: b */
    public boolean f27706b = false;

    /* renamed from: c */
    public int f27707c = 0;

    /* renamed from: d */
    public final Handler f27708d = new Handler();

    /* renamed from: e */
    public final /* synthetic */ WxaLiteAppTransparentUI f27709e;

    public j0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI) {
        this.f27709e = wxaLiteAppTransparentUI;
    }

    @Override // tc.g
    public void a(boolean z16, int i16) {
        int[] iArr = new int[2];
        WxaLiteAppTransparentUI wxaLiteAppTransparentUI = this.f27709e;
        wxaLiteAppTransparentUI.f27608p.getLocationInWindow(iArr);
        this.f27705a = i16 + iArr[1];
        this.f27706b = z16;
        rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "keyboardStateChange shown=%b h=%d", Boolean.valueOf(z16), Integer.valueOf(this.f27705a));
        wxaLiteAppTransparentUI.getClass();
        boolean zC = tc.n.c(wxaLiteAppTransparentUI);
        wxaLiteAppTransparentUI.getClass();
        int iB = tc.n.b(wxaLiteAppTransparentUI, wxaLiteAppTransparentUI.B);
        if (zC != wxaLiteAppTransparentUI.I || this.f27707c != iB) {
            wxaLiteAppTransparentUI.I = zC;
            wxaLiteAppTransparentUI.E = iB;
            Context context = gc.c.f237189b;
            if (context == null) {
                kotlin.jvm.internal.o.o("appContext");
                throw null;
            }
            float f16 = context.getResources().getDisplayMetrics().density;
            float f17 = iB / f16;
            LiteAppCenter.setSystemBarHeight(wxaLiteAppTransparentUI.f27607o, -1.0f, f17, false);
            wxaLiteAppTransparentUI.getClass();
            Point pointC = yq.u.c(wxaLiteAppTransparentUI);
            if (!wxaLiteAppTransparentUI.H || pointC.x <= pointC.y * 1.2d) {
                int i17 = wxaLiteAppTransparentUI.f27609q;
                if (i17 != -1) {
                    LiteAppCenter.setSafeAreaInsets(wxaLiteAppTransparentUI.f27607o, 0.0f, i17 != 0 ? wxaLiteAppTransparentUI.F / f16 : 0.0f, 0.0f, (i17 == 3 || i17 == 7) ? f17 : 0.0f, true);
                }
            } else {
                LiteAppCenter.setSafeAreaInsets(wxaLiteAppTransparentUI.f27607o, wxaLiteAppTransparentUI.F / f16, 0.0f, f17, 0.0f, true);
            }
            rc.c.c("WxaLiteApp.WxaLiteAppTransparentUI", "onKeyboardStateChanged mShown=%b isShowNavigationBar=%b navigationBarHeight=%d", Boolean.valueOf(this.f27706b), Boolean.valueOf(wxaLiteAppTransparentUI.I), Integer.valueOf(iB));
        }
        this.f27707c = iB;
        this.f27708d.postDelayed(new b0(this), 35L);
    }
}
