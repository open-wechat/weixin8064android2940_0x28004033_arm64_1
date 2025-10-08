package com.tencent.mm.plugin.fts.ui.widget;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class e implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f129906d;

    public e(n nVar) {
        this.f129906d = nVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        ConstraintLayout constraintLayout;
        int i36 = i19 - i17;
        if (i36 != i29 - i27) {
            n nVar = this.f129906d;
            if (nVar.f129963z || (constraintLayout = (ConstraintLayout) nVar.findViewById(R.id.mdd)) == null) {
                return;
            }
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.c(constraintLayout);
            cVar.e(nVar.f196740e.getId(), 3, 0, 3, (constraintLayout.getHeight() - i36) / 2);
            cVar.a(constraintLayout);
            constraintLayout.setConstraintSet(null);
        }
    }
}
