package op1;

import android.view.ViewTreeObserver;
import rg0.j1;

/* loaded from: classes13.dex */
public class p implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f321322d;

    public p(s sVar) {
        this.f321322d = sVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        j1.e().j(new o(this));
    }
}
