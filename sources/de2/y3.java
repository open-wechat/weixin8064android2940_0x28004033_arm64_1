package de2;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.nr;
import com.tencent.mm.plugin.finder.live.plugin.vf;

/* loaded from: classes3.dex */
public final class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f210572d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f210573e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vf f210574f;

    public y3(Bundle bundle, k4 k4Var, vf vfVar) {
        this.f210572d = bundle;
        this.f210573e = k4Var;
        this.f210574f = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = false;
        Bundle bundle = this.f210572d;
        if (bundle != null && bundle.getBoolean("PARAM_IS_ENTERING_COMMENT")) {
            z16 = true;
        }
        k4 k4Var = this.f210573e;
        vf vfVar = this.f210574f;
        if (!z16) {
            nr nrVar = k4Var.f210460z;
            if (nrVar != null) {
                nrVar.Q = null;
            }
            ViewGroup.LayoutParams layoutParams = vfVar.f3734d.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.removeRule(12);
            layoutParams2.addRule(2, R.id.fae);
            ViewGroup.LayoutParams layoutParams3 = vfVar.f3734d.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = k4Var.f210439j0;
            vfVar.f3734d.requestLayout();
            return;
        }
        nr nrVar2 = k4Var.f210460z;
        if ((nrVar2 != null ? nrVar2.Q : null) == null) {
            ViewGroup.LayoutParams layoutParams4 = vfVar.f3734d.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            k4Var.f210439j0 = ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
        }
        nr nrVar3 = k4Var.f210460z;
        if (nrVar3 != null) {
            nrVar3.Q = k4Var.f210446n;
        }
        ViewGroup.LayoutParams layoutParams5 = vfVar.f3734d.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.addRule(12);
        layoutParams6.removeRule(2);
    }
}
