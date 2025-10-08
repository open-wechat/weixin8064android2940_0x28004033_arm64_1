package com.tencent.mm.plugin.fts.ui.widget;

import android.transition.AutoTransition;
import android.transition.TransitionManager;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f129903d;

    public d(n nVar) {
        this.f129903d = nVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        n nVar = this.f129903d;
        Integer numValueOf = Integer.valueOf(nVar.f196740e.getLineCount());
        if (!(nVar.f129963z && numValueOf.intValue() != nVar.B)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            nVar.B = numValueOf.intValue();
            ConstraintLayout constraintLayout = (ConstraintLayout) nVar.findViewById(R.id.mdd);
            if (constraintLayout != null) {
                AutoTransition autoTransition = new AutoTransition();
                autoTransition.setDuration(200L);
                autoTransition.setOrdering(0);
                TransitionManager.beginDelayedTransition(constraintLayout, autoTransition);
                constraintLayout.getLayoutParams().height = nVar.o();
                androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
                cVar.c(constraintLayout);
                cVar.a(constraintLayout);
                constraintLayout.setConstraintSet(null);
            }
        }
    }
}
