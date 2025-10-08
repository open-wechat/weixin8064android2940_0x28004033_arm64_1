package com.tencent.mm.plugin.recordvideo.ui.editor.audio;

import android.content.Context;
import android.util.AttributeSet;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.protobuf.g;
import ii3.v0;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rg0.j1;
import wq4.s11;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u00a2\u0006\u0004\b\u0006\u0010\n\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioFinderLikeFragment;", "Lcom/tencent/mm/plugin/recordvideo/ui/editor/audio/EditorAudioFinderTabFragment;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class EditorAudioFinderLikeFragment extends EditorAudioFinderTabFragment {

    /* renamed from: p */
    public v0 f146854p;

    /* renamed from: q */
    public g f146855q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorAudioFinderLikeFragment(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        j1.d().a(3965, this);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioFinderTabFragment
    public void c() {
        this.f146854p = new v0(this.f146855q);
        j1.d().g(this.f146854p);
    }

    @Override // com.tencent.mm.plugin.recordvideo.ui.editor.audio.EditorAudioFinderTabFragment
    public void e() {
        super.e();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var == null || !o.b(this.f146854p, n1Var)) {
            return;
        }
        this.f146854p = null;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.modelbase.o oVar = ((v0) n1Var).f270424d;
            f fVar = oVar.f66621b.f66604a;
            o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
            this.f146855q = ((s11) fVar).getByteString(2);
            f fVar2 = oVar.f66621b.f66604a;
            o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
            LinkedList list = ((s11) fVar2).getList(1);
            o.f(list, "getLiked_list(...)");
            f fVar3 = oVar.f66621b.f66604a;
            o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetLikedListResponse");
            d(list, ((s11) fVar3).getInteger(3) != 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorAudioFinderLikeFragment(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        j1.d().a(3965, this);
    }
}
