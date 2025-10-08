package k82;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class c1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f287125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f287126e;

    public c1(e1 e1Var, ViewGroup viewGroup) {
        this.f287125d = e1Var;
        this.f287126e = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        e1 e1Var = this.f287125d;
        e1Var.f287138e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        e1.a(e1Var, this.f287126e);
    }
}
