package ij3;

import com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioFinderTabFragment;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import s65.o3;
import s65.q3;

/* loaded from: classes9.dex */
public final class d extends o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditorAudioFinderTabFragment f270506a;

    public d(EditorAudioFinderTabFragment editorAudioFinderTabFragment) {
        this.f270506a = editorAudioFinderTabFragment;
    }

    @Override // s65.o3
    public void b(int i16) {
        this.f270506a.c();
    }

    @Override // s65.o3
    public void c(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        if (reason.f352593f) {
            return;
        }
        RefreshLoadMoreLayout loadMoreLayout = this.f270506a.getLoadMoreLayout();
        kotlin.jvm.internal.o.f(loadMoreLayout, "access$getLoadMoreLayout(...)");
        RefreshLoadMoreLayout.I(loadMoreLayout, null, 1, null);
    }
}
