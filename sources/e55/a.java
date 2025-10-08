package e55;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;

/* loaded from: classes12.dex */
public class a implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CustomTextView f218698d;

    public a(CustomTextView customTextView) {
        this.f218698d = customTextView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        CustomTextView customTextView = this.f218698d;
        ((Editable) customTextView.getText()).insert(customTextView.getSelectionStart(), editable.toString());
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
