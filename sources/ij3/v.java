package ij3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioFinderLikeFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioSelectFinderVideoView;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioSelectFinderVideoView f270523d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(EditorAudioSelectFinderVideoView editorAudioSelectFinderVideoView) {
        super(0);
        this.f270523d = editorAudioSelectFinderVideoView;
    }

    @Override // di5.a
    public Object invoke() {
        return (EditorAudioFinderLikeFragment) this.f270523d.findViewById(R.id.nmt);
    }
}
