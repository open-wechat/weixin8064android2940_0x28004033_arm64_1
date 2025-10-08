package e55;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes3.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c1 f218915d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(c1 c1Var) {
        super(0);
        this.f218915d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f218915d.f218719a.getSystemService("input_method");
        if (systemService instanceof InputMethodManager) {
            return (InputMethodManager) systemService;
        }
        return null;
    }
}
