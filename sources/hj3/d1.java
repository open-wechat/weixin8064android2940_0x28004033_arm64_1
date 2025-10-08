package hj3;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;

/* loaded from: classes12.dex */
public final class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorInputView f262159d;

    public d1(EditorInputView editorInputView) {
        this.f262159d = editorInputView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorInputView editorInputView = this.f262159d;
        InputMethodManager inputMethodManager = (InputMethodManager) editorInputView.getContext().getSystemService("input_method");
        if (editorInputView.getMode() == 0 || editorInputView.getMode() == 2) {
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(editorInputView.f146755o, 0);
            }
        } else if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editorInputView.f146763w, 0);
        }
    }
}
