package fe2;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.finder.live.plugin.ci;
import com.tencent.mm.plugin.finder.live.plugin.nr;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import com.tencent.mm.plugin.finder.live.widget.qi;

/* loaded from: classes3.dex */
public final class z4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f228398d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228399e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vf f228400f;

    public z4(Bundle bundle, l5 l5Var, vf vfVar) {
        this.f228398d = bundle;
        this.f228399e = l5Var;
        this.f228400f = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RelativeLayout.LayoutParams layoutParams;
        qi qiVar;
        ViewGroup viewGroup;
        boolean z16 = false;
        Bundle bundle = this.f228398d;
        if (bundle != null && bundle.getBoolean("PARAM_IS_ENTERING_COMMENT")) {
            z16 = true;
        }
        vf vfVar = this.f228400f;
        l5 l5Var = this.f228399e;
        if (z16) {
            nr nrVar = l5Var.f228209w;
            if ((nrVar != null ? nrVar.Q : null) == null) {
                ViewGroup.LayoutParams layoutParams2 = vfVar.f3734d.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                l5Var.Z0 = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "lxltest2 22 originCommentBottomMargin:" + l5Var.Z0, null);
            }
            nr nrVar2 = l5Var.f228209w;
            if (nrVar2 != null) {
                nrVar2.Q = l5Var.f228196r;
            }
            ViewGroup.LayoutParams layoutParams3 = vfVar.f3734d.getLayoutParams();
            layoutParams = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams != null) {
                layoutParams.addRule(12);
            }
            if (layoutParams != null) {
                layoutParams.removeRule(2);
            }
            nr nrVar3 = l5Var.f228209w;
            if (nrVar3 == null || (viewGroup = nrVar3.f3734d) == null) {
                return;
            }
            viewGroup.post(new y4(l5Var));
            return;
        }
        ci ciVar = l5Var.f228203t0;
        if (ciVar != null) {
            Boolean boolValueOf = (ciVar == null || (qiVar = ciVar.f106240p) == null) ? null : Boolean.valueOf(qiVar.b());
            kotlin.jvm.internal.o.e(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
            if (boolValueOf.booleanValue()) {
                nr nrVar4 = l5Var.f228209w;
                if (nrVar4 != null) {
                    nrVar4.Q = null;
                }
                ViewGroup.LayoutParams layoutParams4 = vfVar.f3734d.getLayoutParams();
                layoutParams = layoutParams4 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams4 : null;
                if (layoutParams != null) {
                    layoutParams.removeRule(12);
                }
                if (layoutParams != null) {
                    layoutParams.addRule(2, l5Var.f228199s);
                }
                ViewGroup.LayoutParams layoutParams5 = vfVar.f3734d.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = l5Var.Z0;
                return;
            }
        }
        nr nrVar5 = l5Var.f228209w;
        if (nrVar5 != null) {
            nrVar5.Q = null;
        }
        ViewGroup.LayoutParams layoutParams6 = vfVar.f3734d.getLayoutParams();
        layoutParams = layoutParams6 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams6 : null;
        if (layoutParams != null) {
            layoutParams.removeRule(12);
        }
        if (layoutParams != null) {
            layoutParams.addRule(2, l5Var.f228199s);
        }
        ViewGroup.LayoutParams layoutParams7 = vfVar.f3734d.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams7, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams7).bottomMargin = l5Var.Z0;
        vfVar.f3734d.requestLayout();
    }
}
