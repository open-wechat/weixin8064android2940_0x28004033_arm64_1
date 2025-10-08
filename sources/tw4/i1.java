package tw4;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.ui.base.MMAutoCompleteTextView;

/* loaded from: classes.dex */
public class i1 implements TextWatcher {

    /* renamed from: d */
    public final String f367679d;

    /* renamed from: e */
    public final /* synthetic */ MMAutoCompleteTextView f367680e;

    public i1(MMAutoCompleteTextView mMAutoCompleteTextView, String str) {
        this.f367680e = mMAutoCompleteTextView;
        this.f367679d = str;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable.toString().endsWith(this.f367679d)) {
            this.f367680e.showDropDown();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
