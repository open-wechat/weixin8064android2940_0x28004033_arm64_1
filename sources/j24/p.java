package j24;

import android.view.View;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryRecyclerView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.y2;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final StoryGalleryView f276380a;

    /* renamed from: b, reason: collision with root package name */
    public final GalleryRecyclerView f276381b;

    /* renamed from: c, reason: collision with root package name */
    public final w f276382c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f276383d;

    /* renamed from: e, reason: collision with root package name */
    public final o f276384e;

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f276385f;

    /* renamed from: g, reason: collision with root package name */
    public View f276386g;

    public p(StoryGalleryView gallery, GalleryRecyclerView recyclerView, w pageScrollHelper) {
        kotlin.jvm.internal.o.g(gallery, "gallery");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(pageScrollHelper, "pageScrollHelper");
        this.f276380a = gallery;
        this.f276381b = recyclerView;
        this.f276382c = pageScrollHelper;
        o oVar = new o(this);
        this.f276384e = oVar;
        if (rg0.j1.u().d().o(y2.USERINFO_STORY_GALLERY_FIRST_BOOLEAN_SYNC, false)) {
            this.f276385f = l.f276356d;
            pageScrollHelper.b(recyclerView);
        } else {
            m mVar = new m(this);
            this.f276385f = mVar;
            x3.i(mVar, 5000L);
            recyclerView.f(oVar);
        }
    }
}
