package b23;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes10.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f11305d;

    public n(o oVar) {
        this.f11305d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f11305d;
        oVar.f11309g.hideTenpayKB();
        ((InputMethodManager) oVar.f11309g.getContext().getSystemService("input_method")).showSoftInput(oVar.f11308f, 0);
    }
}
