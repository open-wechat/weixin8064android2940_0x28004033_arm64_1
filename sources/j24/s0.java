package j24;

import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryItemView;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276409d;

    public s0(StoryGalleryView storyGalleryView) {
        this.f276409d = storyGalleryView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iE;
        StoryGalleryView storyGalleryView = this.f276409d;
        StoryGalleryItemView storyGalleryItemView = storyGalleryView.f162200n;
        if (storyGalleryItemView == null || storyGalleryItemView.getVideoItem() == null) {
            return;
        }
        e24.l lVarI = v14.w.f377876t.i();
        StoryGalleryItemView storyGalleryItemView2 = storyGalleryView.f162200n;
        kotlin.jvm.internal.o.d(storyGalleryItemView2);
        z14.h videoItem = storyGalleryItemView2.getVideoItem();
        kotlin.jvm.internal.o.d(videoItem);
        e24.k kVar = e24.l.f218051m;
        long j16 = videoItem.f441076b;
        e24.j jVarR0 = j16 >= 0 ? lVarI.R0((int) j16) : lVarI.S0(j16);
        if (jVarR0 != null) {
            jVarR0.field_readCount++;
            iE = lVarI.f218065h.e("MMStoryInfo", jVarR0.convertTo(), "storyID=?", new String[]{"" + j16});
        } else {
            iE = -1;
        }
        int i16 = StoryGalleryView.f162191l1;
        StringBuilder sb6 = new StringBuilder("storyId :");
        StoryGalleryItemView storyGalleryItemView3 = storyGalleryView.f162200n;
        kotlin.jvm.internal.o.d(storyGalleryItemView3);
        z14.h videoItem2 = storyGalleryItemView3.getVideoItem();
        kotlin.jvm.internal.o.d(videoItem2);
        sb6.append(videoItem2.f441076b);
        sb6.append(" read times + 1  ,result:");
        sb6.append(iE);
        m2.j("MicroMsg.StoryGalleryView", sb6.toString(), null);
    }
}
