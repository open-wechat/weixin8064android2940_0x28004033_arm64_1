package hj3;

import android.view.View;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioSearchView;

/* loaded from: classes12.dex */
public final class n implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioSearchView f262213d;

    public n(EditorAudioSearchView editorAudioSearchView) {
        this.f262213d = editorAudioSearchView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        this.f262213d.setImeVisibility(z16);
    }
}
