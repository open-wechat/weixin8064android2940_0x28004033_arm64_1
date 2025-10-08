package g24;

import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryItemView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryPostTip;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w6;

/* loaded from: classes4.dex */
public final class y extends h3 {

    /* renamed from: d */
    public final StoryGalleryItemView f235300d;

    /* renamed from: e */
    public final StoryCommentView f235301e;

    /* renamed from: f */
    public final StoryMsgView f235302f;

    /* renamed from: g */
    public final ImageView f235303g;

    /* renamed from: h */
    public final StoryGalleryPostTip f235304h;

    /* renamed from: i */
    public z14.f f235305i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(StoryGalleryItemView itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f235300d = itemView;
        this.f235301e = itemView.getCommentView();
        this.f235302f = itemView.getMsgView();
        this.f235303g = itemView.getThumbView();
        this.f235304h = itemView.getPostTipView();
    }

    public final void h() {
        z14.f fVar = this.f235305i;
        if (fVar == null) {
            return;
        }
        w6 w6Var = new w6("storysight");
        z14.h hVar = fVar.f441069e;
        w6Var.f183871b = hVar.f441077c;
        boolean zA = hVar.a();
        ImageView imageView = this.f235303g;
        if (zA) {
            m2.j("MicroMsg.StoryGalleryAdapter", "reBindBitmap FakeVideo", null);
            ((gj0.b) fj0.e.f229622b.h("")).c(imageView);
            return;
        }
        y14.e eVar = new y14.e(hVar.f441080f, fVar.f441071g, w6Var);
        m2.j("MicroMsg.StoryGalleryAdapter", "reBindBitmap NormalVideo " + eVar.m(), null);
        v14.w.f377876t.m().a(eVar).c(imageView);
    }
}
