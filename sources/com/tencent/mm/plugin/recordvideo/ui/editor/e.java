package com.tencent.mm.plugin.recordvideo.ui.editor;

import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import ij3.q;

/* loaded from: classes12.dex */
public final class e implements q {

    /* renamed from: a */
    public final /* synthetic */ EditorAudioView f146879a;

    public e(EditorAudioView editorAudioView) {
        this.f146879a = editorAudioView;
    }

    public void a() {
        EditorAudioView editorAudioView = this.f146879a;
        editorAudioView.setShowAudioPanel(true);
        EditorAudioView.f(editorAudioView, false);
        if (editorAudioView.getWithMusic()) {
            editorAudioView.g(editorAudioView.f146726J, true);
        } else {
            editorAudioView.I.x(null);
            EditorAudioView.a callback = editorAudioView.getCallback();
            if (callback != null) {
                callback.j(null);
            }
        }
        EditorAudioView.a callback2 = editorAudioView.getCallback();
        if (callback2 != null) {
            callback2.e();
        }
    }
}
