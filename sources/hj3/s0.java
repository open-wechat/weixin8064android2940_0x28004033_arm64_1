package hj3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView;

/* loaded from: classes12.dex */
public final class s0 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorInputView f262235d;

    public s0(EditorInputView editorInputView) {
        this.f262235d = editorInputView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        this.f262235d.setImeVisibility(z16);
    }
}
