package hj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioSearchView;

/* loaded from: classes3.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioSearchView f262236d;

    public t(EditorAudioSearchView editorAudioSearchView) {
        this.f262236d = editorAudioSearchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f262236d.setVisibility(8);
    }
}
