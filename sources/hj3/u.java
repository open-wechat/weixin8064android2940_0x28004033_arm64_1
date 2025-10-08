package hj3;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioSearchView;

/* loaded from: classes3.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioSearchView f262238d;

    public u(EditorAudioSearchView editorAudioSearchView) {
        this.f262238d = editorAudioSearchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EditorAudioSearchView editorAudioSearchView = this.f262238d;
        InputMethodManager inputMethodManager = (InputMethodManager) editorAudioSearchView.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editorAudioSearchView.f146712n, 0);
        }
    }
}
