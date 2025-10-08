package j24;

import android.content.DialogInterface;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class b1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryGalleryView f276250d;

    public b1(StoryGalleryView storyGalleryView) {
        this.f276250d = storyGalleryView;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        int i16 = StoryGalleryView.f162191l1;
        StringBuilder sb6 = new StringBuilder("delete click and click cancel it ");
        StoryGalleryView storyGalleryView = this.f276250d;
        sb6.append(storyGalleryView.f162208u);
        sb6.append(' ');
        sb6.append(storyGalleryView.f162209v);
        m2.j("MicroMsg.StoryGalleryView", sb6.toString(), null);
        c24.l lVar = storyGalleryView.A;
        if (lVar != null) {
            lVar.a(storyGalleryView.f162208u, storyGalleryView.f162209v);
        }
    }
}
