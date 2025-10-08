package q13;

import android.view.inputmethod.InputMethodManager;

/* loaded from: classes6.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f332268d;

    public j(k kVar) {
        this.f332268d = kVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f332268d;
        kVar.f332272g.hideTenpayKB();
        ((InputMethodManager) kVar.f332272g.getContext().getSystemService("input_method")).showSoftInput(kVar.f332271f, 0);
    }
}
