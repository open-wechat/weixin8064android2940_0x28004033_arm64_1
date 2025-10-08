package ij3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioFinderTabFragment;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes9.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioFinderTabFragment f270509d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(EditorAudioFinderTabFragment editorAudioFinderTabFragment) {
        super(0);
        this.f270509d = editorAudioFinderTabFragment;
    }

    @Override // di5.a
    public Object invoke() {
        return (RefreshLoadMoreLayout) this.f270509d.findViewById(R.id.ilk);
    }
}
