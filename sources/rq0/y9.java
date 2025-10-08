package rq0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes6.dex */
public final class y9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ la f348525d;

    public y9(la laVar) {
        this.f348525d = laVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        la laVar = this.f348525d;
        View view = laVar.C;
        kotlin.jvm.internal.o.f(view, "access$getSubtitleTipView$p(...)");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        laVar.X3(n9.f348193h);
    }
}
