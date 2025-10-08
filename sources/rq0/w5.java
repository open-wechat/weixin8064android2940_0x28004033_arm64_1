package rq0;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* loaded from: classes6.dex */
public final class w5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a6 f348452d;

    public w5(a6 a6Var) {
        this.f348452d = a6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f348452d.f347771z;
        kotlin.jvm.internal.o.f(view, "access$getMusicTipView$p(...)");
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }
}
