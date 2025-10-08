package hj3;

import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;

/* loaded from: classes12.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262201d;

    public j0(EditorAudioView editorAudioView) {
        this.f262201d = editorAudioView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ii3.e eVar;
        EditorAudioView editorAudioView = this.f262201d;
        if (editorAudioView.L || (eVar = editorAudioView.K) == null) {
            return;
        }
        eVar.f270338v.obtainMessage(eVar.f270319c).sendToTarget();
    }
}
