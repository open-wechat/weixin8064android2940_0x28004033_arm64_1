package tw4;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.ui.base.MMClearEditText;

/* loaded from: classes12.dex */
public class r1 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ MMClearEditText f367775d;

    public r1(MMClearEditText mMClearEditText) {
        this.f367775d = mMClearEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        int i19 = MMClearEditText.f185722i;
        this.f367775d.b();
    }
}
