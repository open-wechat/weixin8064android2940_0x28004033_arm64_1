package ij3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioFinderTabFragment;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ EditorAudioFinderTabFragment f270508d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(EditorAudioFinderTabFragment editorAudioFinderTabFragment) {
        super(0);
        this.f270508d = editorAudioFinderTabFragment;
    }

    @Override // di5.a
    public Object invoke() {
        return (WxRecyclerView) this.f270508d.findViewById(R.id.g18);
    }
}
