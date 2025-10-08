package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class a implements com.google.android.material.appbar.g {

    /* renamed from: a */
    public final /* synthetic */ i0 f116583a;

    public a(i0 i0Var) {
        this.f116583a = i0Var;
    }

    @Override // com.google.android.material.appbar.e
    public void a(AppBarLayout view, int i16) {
        float f16;
        com.tencent.mm.ui.y9 controller;
        kotlin.jvm.internal.o.g(view, "view");
        i0 i0Var = this.f116583a;
        i0Var.getClass();
        float fMin = Math.min(1.0f, (Math.abs(i16) * 1.0f) / i0Var.M);
        if (fMin == i0Var.F) {
            return;
        }
        i0Var.F = fMin;
        oh5.g gVar = i0Var.f116897u;
        oh5.g gVar2 = i0Var.f116902z;
        if (fMin < 0.5f) {
            f16 = (0.5f - fMin) / 0.5f;
            i0Var.J3().setBackgroundColor(i0Var.getResources().getColor(R.color.a9e));
            if (!i0Var.getFragmentMode()) {
                AppCompatActivity activity = i0Var.getActivity();
                MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
                if (mMActivity != null && (controller = mMActivity.getController()) != null) {
                    controller.O0(com.tencent.mm.ui.oj.C());
                }
            }
            ((FrameLayout) ((oh5.n) gVar).getValue()).setAlpha(0.0f);
            ((FrameLayout) ((oh5.n) gVar2).getValue()).setVisibility(8);
            i0Var.J3().setAlpha(1.0f);
            i0.B3(i0Var, fMin, f16);
            Activity context = i0Var.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((lb) zVar.a((AppCompatActivity) context).a(lb.class)).z4();
        } else {
            float f17 = (fMin - 0.5f) / 0.5f;
            oh5.l lVar = i0Var.I;
            int i17 = i0Var.f116883J;
            int i18 = i0Var.D;
            if (lVar == null || !((Boolean) lVar.f319907d).booleanValue()) {
                i0Var.H = i18;
                i0Var.K = i17;
                ((FrameLayout) ((oh5.n) gVar2).getValue()).setVisibility(8);
            } else {
                Number number = (Number) lVar.f319908e;
                i0Var.H = number.intValue();
                i0Var.K = number.intValue();
                oh5.n nVar = (oh5.n) gVar2;
                ((FrameLayout) nVar.getValue()).setVisibility(0);
                ((FrameLayout) nVar.getValue()).setAlpha(0.4f * f17);
            }
            Object objEvaluate = i0Var.G.evaluate(f17, Integer.valueOf(i0Var.H), Integer.valueOf(i0Var.K));
            kotlin.jvm.internal.o.e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            i0Var.J3().setBackgroundColor(((Integer) objEvaluate).intValue());
            if (!i0Var.getFragmentMode()) {
                AppCompatActivity activity2 = i0Var.getActivity();
                kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((MMActivity) activity2).getController().O0(com.tencent.mm.ui.oj.C());
            }
            ((FrameLayout) ((oh5.n) gVar).getValue()).setAlpha(f17);
            i0Var.J3().setAlpha(f17);
            i0.B3(i0Var, fMin, f17);
            Activity context2 = i0Var.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar2 = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((lb) zVar2.a((AppCompatActivity) context2).a(lb.class)).V3().setVisibility(8);
            f16 = f17;
        }
        ((WeImageView) ((oh5.n) i0Var.f116891o).getValue()).setAlpha(f16);
        i0Var.L3().setAlpha(f16);
    }
}
