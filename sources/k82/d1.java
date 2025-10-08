package k82;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class d1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f287129d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f287130e;

    public d1(e1 e1Var, ViewGroup viewGroup) {
        this.f287129d = e1Var;
        this.f287130e = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        e1 e1Var = this.f287129d;
        e1Var.f287138e.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ViewGroup viewGroup = this.f287130e;
        if (viewGroup != null) {
            e1.a(e1Var, viewGroup);
        }
    }
}
