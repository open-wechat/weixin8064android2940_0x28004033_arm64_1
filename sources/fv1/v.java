package fv1;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.emojicapture.ui.editor.EditorChangeTextView;

/* loaded from: classes6.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorChangeTextView f233831d;

    public v(EditorChangeTextView editorChangeTextView) {
        this.f233831d = editorChangeTextView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorChangeTextView editorChangeTextView = this.f233831d;
        InputMethodManager inputMethodManager = (InputMethodManager) editorChangeTextView.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editorChangeTextView.f93173o, 0);
        }
    }
}
