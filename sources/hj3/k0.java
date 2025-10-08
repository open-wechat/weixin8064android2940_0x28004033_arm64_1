package hj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;

/* loaded from: classes3.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262204d;

    public k0(EditorAudioView editorAudioView) {
        this.f262204d = editorAudioView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f262204d.setVisibility(8);
    }
}
