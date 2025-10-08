package u32;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.tools.j4;

/* loaded from: classes3.dex */
public final class j1 implements j4 {

    /* renamed from: a */
    public final /* synthetic */ FinderCommentImageGalleryView f369368a;

    public j1(FinderCommentImageGalleryView finderCommentImageGalleryView) {
        this.f369368a = finderCommentImageGalleryView;
    }

    @Override // com.tencent.mm.ui.tools.j4
    public void a() {
        FinderCommentImageGalleryView finderCommentImageGalleryView = this.f369368a;
        Context context = finderCommentImageGalleryView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        BaseMvvmActivity baseMvvmActivityA = lb3.a.a(context);
        if (baseMvvmActivityA == null) {
            return;
        }
        String localImagePath = finderCommentImageGalleryView.getLocalImagePath();
        if (localImagePath == null || wk5.n0.K(localImagePath)) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderCommentImageGalleryView", "localImagePath is empty, cannot show the image menu!!!", null);
            return;
        }
        b1 b1Var = finderCommentImageGalleryView.f97556x0;
        Bitmap bitmap = b1Var != null ? b1Var.f369297f : null;
        h52.n menuData = finderCommentImageGalleryView.getMenuData();
        if (finderCommentImageGalleryView.getSelectedView() != null && bitmap != null && menuData != null) {
            try {
                new h52.i(baseMvvmActivityA, localImagePath, this.f369368a, (h52.x) ((oh5.n) menuData.f259147j).getValue(), new h1(menuData, localImagePath), i1.f369359d).a();
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderCommentImageGalleryView", "show image menu failed. " + e16.getMessage(), null);
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("Cannot show the image menu, bitmap==null:");
        sb6.append(bitmap == null);
        sb6.append(" selectedView:");
        sb6.append(finderCommentImageGalleryView.getSelectedView());
        sb6.append(" currentMenuData:");
        sb6.append(menuData);
        com.tencent.mm.sdk.platformtools.m2.e("FinderCommentImageGalleryView", sb6.toString(), null);
    }
}
