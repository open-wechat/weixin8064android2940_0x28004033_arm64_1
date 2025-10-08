package ia4;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes7.dex */
public final class i0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f268958d;

    /* renamed from: e */
    public final /* synthetic */ l0 f268959e;

    public i0(Context context, l0 l0Var) {
        this.f268958d = context;
        this.f268959e = l0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InputMethodManager inputMethodManager = (InputMethodManager) this.f268958d.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.f268959e.f268972n, 0);
        }
    }
}
