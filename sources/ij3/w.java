package ij3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioSelectFinderVideoView;

/* loaded from: classes12.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSelectFinderVideoView f270524d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(EditorAudioSelectFinderVideoView editorAudioSelectFinderVideoView) {
        super(0);
        this.f270524d = editorAudioSelectFinderVideoView;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f270524d.findViewById(R.id.nms);
    }
}
