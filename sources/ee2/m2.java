package ee2;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.finder.live.plugin.nr;
import com.tencent.mm.plugin.finder.live.plugin.vf;

/* loaded from: classes3.dex */
public final class m2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f220657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r2 f220658e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vf f220659f;

    public m2(Bundle bundle, r2 r2Var, vf vfVar) {
        this.f220657d = bundle;
        this.f220658e = r2Var;
        this.f220659f = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = false;
        Bundle bundle = this.f220657d;
        if (bundle != null && bundle.getBoolean("PARAM_IS_ENTERING_COMMENT")) {
            z16 = true;
        }
        vf vfVar = this.f220659f;
        r2 r2Var = this.f220658e;
        if (!z16) {
            nr nrVar = r2Var.f220719z;
            if (nrVar != null) {
                nrVar.Q = null;
            }
            ViewGroup.LayoutParams layoutParams = vfVar.f3734d.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.removeRule(12);
            layoutParams2.addRule(2, r2Var.f220707o0);
            ViewGroup.LayoutParams layoutParams3 = vfVar.f3734d.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = r2Var.f220688e0;
            vfVar.f3734d.requestLayout();
            return;
        }
        nr nrVar2 = r2Var.f220719z;
        if ((nrVar2 != null ? nrVar2.Q : null) == null) {
            ViewGroup.LayoutParams layoutParams4 = vfVar.f3734d.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            r2Var.f220688e0 = ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
        }
        nr nrVar3 = r2Var.f220719z;
        if (nrVar3 != null) {
            nrVar3.Q = r2Var.f220706o;
        }
        ViewGroup.LayoutParams layoutParams5 = vfVar.f3734d.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
        layoutParams6.addRule(12);
        layoutParams6.removeRule(2);
    }
}
