package ij3;

import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioFinderTabFragment;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioSelectFinderVideoView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import oh5.f0;

/* loaded from: classes12.dex */
public final class m extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorAudioSelectFinderVideoView f270515d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(EditorAudioSelectFinderVideoView editorAudioSelectFinderVideoView) {
        super(3);
        this.f270515d = editorAudioSelectFinderVideoView;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj2).intValue();
        FinderObject finderObj = (FinderObject) obj3;
        kotlin.jvm.internal.o.g((EditorAudioFinderTabFragment) obj, "<anonymous parameter 0>");
        kotlin.jvm.internal.o.g(finderObj, "finderObj");
        EditorAudioSelectFinderVideoView editorAudioSelectFinderVideoView = this.f270515d;
        editorAudioSelectFinderVideoView.getFinishBtn().setEnabled(true);
        editorAudioSelectFinderVideoView.getFinderLikeFragment().b();
        EditorAudioSelectFinderVideoView.d(editorAudioSelectFinderVideoView, finderObj, 6);
        return f0.f319900a;
    }
}
