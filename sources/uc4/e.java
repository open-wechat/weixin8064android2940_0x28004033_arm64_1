package uc4;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.vlog.ui.widget.PagInputView;

/* loaded from: classes4.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PagInputView f372122d;

    public e(PagInputView pagInputView) {
        this.f372122d = pagInputView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PagInputView pagInputView = this.f372122d;
        InputMethodManager inputMethodManager = (InputMethodManager) pagInputView.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(pagInputView.f166067o, 0);
        }
    }
}
