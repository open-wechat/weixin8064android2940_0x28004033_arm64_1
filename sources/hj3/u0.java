package hj3;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;

/* loaded from: classes12.dex */
public final class u0 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorInputView f262239d;

    public u0(EditorInputView editorInputView) {
        this.f262239d = editorInputView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        EditorInputView editorInputView = this.f262239d;
        if (editable == null) {
            editorInputView.f146764x.setVisibility(8);
            return;
        }
        int length = editorInputView.f146751h - editable.length();
        editorInputView.getConfirm().setEnabled(length >= 0 && editorInputView.f146763w.getLineCount() <= editorInputView.f146752i);
        if (length >= 0) {
            editorInputView.f146764x.setVisibility(8);
        } else {
            editorInputView.f146764x.setVisibility(0);
            editorInputView.f146764x.setText(String.valueOf(length));
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
