package hj3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.EditorAudioView;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioSelectFinderVideoView;

/* loaded from: classes12.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioView f262197d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(EditorAudioView editorAudioView) {
        super(0);
        this.f262197d = editorAudioView;
    }

    @Override // di5.a
    public Object invoke() {
        return (EditorAudioSelectFinderVideoView) this.f262197d.findViewById(R.id.nn_);
    }
}
