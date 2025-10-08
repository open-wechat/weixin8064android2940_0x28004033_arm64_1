package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.y9;

/* loaded from: classes9.dex */
public final class y0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public boolean f142726d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f142727e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f142728f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f142729g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f142730h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142729g = oh5.h.a(u0.f142656d);
        this.f142730h = oh5.h.a(v0.f142668d);
    }

    public final void B3() {
        if (this.f142728f) {
            return;
        }
        y50.g0 g0VarC3 = C3();
        if (g0VarC3 != null) {
            ((da3.e1) g0VarC3).E1();
        }
        this.f142728f = true;
    }

    public final y50.g0 C3() {
        return (y50.g0) ((oh5.n) this.f142730h).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        if (this.f142727e) {
            return true;
        }
        y50.g0 g0VarC3 = C3();
        if (g0VarC3 != null) {
            da3.e1 e1Var = (da3.e1) g0VarC3;
            e1Var.f209447v = false;
            com.tencent.mm.plugin.ball.service.d dVar = (com.tencent.mm.plugin.ball.service.d) g0VarC3;
            if (dVar.B1()) {
                dVar.Z1(false);
            } else {
                e1Var.g2(iv0.m.b());
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicMvFloatBallAnimationUIC", "onBackPressed hideAllFloatBall: %s, needExitAnimation: %s", Boolean.FALSE, Boolean.TRUE);
        wt.h0 h0Var = (wt.h0) ((oh5.n) this.f142729g).getValue();
        Boolean boolValueOf = null;
        if (h0Var != null) {
            AppCompatActivity activity = getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            y9 controller = ((MMActivity) activity).getController();
            boolValueOf = Boolean.valueOf(((xh1.k) h0Var).e(null, controller != null ? controller.w() : null, null, null, new w0(this)));
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        y50.g0 g0VarC3 = C3();
        if (g0VarC3 != null) {
            da3.e1 e1Var = (da3.e1) g0VarC3;
            e1Var.f209447v = true;
            e1Var.f209449x = true;
        }
        if (getActivity() instanceof MMActivity) {
            this.f142726d = true;
            wt.h0 h0Var = (wt.h0) ((oh5.n) this.f142729g).getValue();
            if (h0Var != null) {
                Intent intent = getActivity().getIntent();
                AppCompatActivity activity = getActivity();
                kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                y9 controller = ((MMActivity) activity).getController();
                ((xh1.k) h0Var).c(intent, controller != null ? controller.w() : null, null, new x0(this));
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        y50.g0 g0VarC3 = C3();
        if (g0VarC3 != null) {
            ((da3.e1) g0VarC3).F1();
        }
        this.f142728f = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (!this.f142726d) {
            B3();
        }
        xh1.m.a(getActivity(), false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        zh1.x xVarDa;
        super.onStart();
        C3();
        Intent intent = getActivity().getIntent();
        if ((intent != null ? intent.getBooleanExtra("key_enter_from_float_ball", false) : false) || (xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da()) == null) {
            return;
        }
        xVarDa.e0();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        y50.g0 g0VarC3 = C3();
        if (g0VarC3 != null) {
            ((da3.e1) g0VarC3).w2();
        }
        zh1.x xVarDa = ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da();
        if (xVarDa != null) {
            xVarDa.m0();
        }
    }
}
