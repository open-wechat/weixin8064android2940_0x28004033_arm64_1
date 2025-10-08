package tz2;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.label.ui.widget.InputClearablePreference;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ InputClearablePreference f368270d;

    public g(InputClearablePreference inputClearablePreference) {
        this.f368270d = inputClearablePreference;
    }

    @Override // java.lang.Runnable
    public void run() {
        InputClearablePreference inputClearablePreference = this.f368270d;
        MMEditText mMEditText = inputClearablePreference.R;
        if (mMEditText != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) mMEditText.getContext().getSystemService("input_method");
            inputClearablePreference.R.requestFocus();
            inputMethodManager.showSoftInput(inputClearablePreference.R, 0);
            inputClearablePreference.R.setCursorVisible(false);
            inputClearablePreference.R.setCursorVisible(true);
        }
    }
}
