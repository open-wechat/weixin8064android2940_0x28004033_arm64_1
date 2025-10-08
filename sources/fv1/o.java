package fv1;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.emojicapture.ui.editor.EditorChangeTextView;

/* loaded from: classes10.dex */
public final class o implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ EditorChangeTextView f233825d;

    public o(EditorChangeTextView editorChangeTextView) {
        this.f233825d = editorChangeTextView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        EditorChangeTextView editorChangeTextView = this.f233825d;
        if (editable != null) {
            if (editable.length() > 0) {
                editorChangeTextView.f93174p.setVisibility(0);
                return;
            }
        }
        editorChangeTextView.f93174p.setVisibility(8);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f233825d.setTextChanged(true);
    }
}
