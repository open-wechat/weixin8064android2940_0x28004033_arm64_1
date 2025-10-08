package y62;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.finder.view.FakeEditText;

/* loaded from: classes3.dex */
public final class bi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ti f430306d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FakeEditText f430307e;

    public bi(ti tiVar, FakeEditText fakeEditText) {
        this.f430306d = tiVar;
        this.f430307e = fakeEditText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ti tiVar = this.f430306d;
        FakeEditText fakeEditText = tiVar.f431818z;
        if (fakeEditText != null) {
            fakeEditText.requestFocus();
        }
        InputMethodManager inputMethodManager = (InputMethodManager) this.f430307e.getContext().getSystemService("input_method");
        if (tiVar.G || inputMethodManager == null) {
            return;
        }
        inputMethodManager.showSoftInput(tiVar.f431818z, 0);
    }
}
