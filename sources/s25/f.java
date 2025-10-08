package s25;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import hl.j1;
import oh5.n;

/* loaded from: classes.dex */
public final class f implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ j1 f351522d;

    /* renamed from: e */
    public final /* synthetic */ g f351523e;

    public f(j1 j1Var, g gVar) {
        this.f351522d = j1Var;
        this.f351523e = gVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        ViewGroup.LayoutParams layoutParams;
        j1 j1Var = this.f351522d;
        j1Var.f().getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int width = j1Var.f().getWidth();
        ViewGroup.LayoutParams layoutParams2 = j1Var.h().getLayoutParams();
        if (layoutParams2 != null) {
            int width2 = layoutParams2.width;
            if (width2 <= 0) {
                width2 = j1Var.h().getWidth();
            }
            g gVar = this.f351523e;
            int iIntValue = (width - width2) - ((Number) ((n) gVar.f351525f).getValue()).intValue();
            oh5.g gVar2 = gVar.f351524e;
            if (iIntValue >= ((Number) ((n) gVar2).getValue()).intValue() || (layoutParams = j1Var.h().getLayoutParams()) == null) {
                return;
            }
            layoutParams.width = width2 - ((Number) ((n) gVar2).getValue()).intValue();
            j1Var.h().setLayoutParams(layoutParams);
            j1Var.h().postInvalidate();
        }
    }
}
