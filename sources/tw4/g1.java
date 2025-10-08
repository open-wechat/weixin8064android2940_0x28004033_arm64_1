package tw4;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.ui.base.MMAutoCompleteTextView;

/* loaded from: classes.dex */
public class g1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ MMAutoCompleteTextView f367630d;

    public g1(MMAutoCompleteTextView mMAutoCompleteTextView) {
        this.f367630d = mMAutoCompleteTextView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        int i19 = MMAutoCompleteTextView.f185707e;
        this.f367630d.a();
    }
}
