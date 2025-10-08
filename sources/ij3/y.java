package ij3;

import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioSelectFinderVideoView;

/* loaded from: classes12.dex */
public final class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSelectFinderVideoView f270526d;

    public y(EditorAudioSelectFinderVideoView editorAudioSelectFinderVideoView) {
        this.f270526d = editorAudioSelectFinderVideoView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f270526d.setVisibility(8);
    }
}
