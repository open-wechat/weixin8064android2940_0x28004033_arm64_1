package u32;

import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;
import com.tencent.mm.ui.tools.m4;

/* loaded from: classes3.dex */
public final class c1 implements m4 {

    /* renamed from: a */
    public final /* synthetic */ FinderCommentImageGalleryView f369308a;

    public c1(FinderCommentImageGalleryView finderCommentImageGalleryView) {
        this.f369308a = finderCommentImageGalleryView;
    }

    @Override // com.tencent.mm.ui.tools.m4
    public void a() {
        FinderCommentImageGalleryView finderCommentImageGalleryView = this.f369308a;
        if (finderCommentImageGalleryView.f97553u1) {
            m4 m4Var = finderCommentImageGalleryView.f97548p1;
            if (m4Var != null) {
                m4Var.a();
            }
            finderCommentImageGalleryView.f97553u1 = false;
        }
    }
}
