package hj3;

import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;

/* loaded from: classes12.dex */
public final class v0 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorInputView f262241d;

    public v0(EditorInputView editorInputView) {
        this.f262241d = editorInputView;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (this.f262241d.getPanelActionCallback() != null) {
            yi3.h.c(yi3.h.f437076a, "KEY_CLICK_NEW_LINE_COUNT", 0, 2, null);
        }
        return false;
    }
}
