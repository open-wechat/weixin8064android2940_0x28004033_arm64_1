package com.tencent.mm.plugin.card.ui;

import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes13.dex */
public class n0 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89704a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f89705b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f89706c;

    public n0(b0 b0Var, int i16, String str) {
        this.f89706c = b0Var;
        this.f89704a = i16;
        this.f89705b = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) throws Throwable {
        if (z16) {
            b0 b0Var = this.f89706c;
            b0Var.f89556J = str;
            int i17 = this.f89704a;
            if (i17 == 0) {
                s0 s0Var = b0Var.T;
                if (s0Var != null) {
                    ((q) s0Var).b(this.f89705b);
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11582, "OperGift", 1, Integer.valueOf(b0Var.E.x0().f397566i), b0Var.E.f(), b0Var.E.g(), b0Var.I);
                MMActivity mMActivity = b0Var.f89558e;
                tw4.e1.S(mMActivity, mMActivity.getResources().getString(R.string.asp));
                return;
            }
            if (i17 == 1) {
                b0Var.E.Z().f409245d = b0Var.g(R.string.avh) + b0Var.H.d();
                um1.a0.G(b0Var.E, b0Var.I, b0Var.U.f89730f, 2, true, false);
                um1.a0.H(b0Var.f89556J, b0Var.I);
                MMActivity mMActivity2 = b0Var.f89558e;
                tw4.e1.S(mMActivity2, mMActivity2.getResources().getString(R.string.asp));
                return;
            }
            if (i17 == 4) {
                if (TextUtils.isEmpty(b0Var.E.a())) {
                    b0Var.E.t0(nt0.w1.s());
                }
                b0Var.E.Z().f409245d = b0Var.g(R.string.aum) + b0Var.H.d();
                um1.a0.G(b0Var.E, b0Var.I, b0Var.U.f89730f, 23, true, false);
                um1.a0.H(b0Var.f89556J, b0Var.I);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11582, "OpeRecommendCard", Integer.valueOf(b0Var.U.f89725a), Integer.valueOf(b0Var.E.x0().f397566i), b0Var.E.f(), b0Var.E.g(), b0Var.I);
                MMActivity mMActivity3 = b0Var.f89558e;
                tw4.e1.S(mMActivity3, mMActivity3.getResources().getString(R.string.asp));
            }
        }
    }
}
