package f24;

import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.story.ui.StoryBrowseUI;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import j24.r0;

/* loaded from: classes4.dex */
public final class c implements r0 {

    /* renamed from: a */
    public final /* synthetic */ StoryBrowseUI f225736a;

    public c(StoryBrowseUI storyBrowseUI) {
        this.f225736a = storyBrowseUI;
    }

    public void a() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        StoryBrowseUI storyBrowseUI = this.f225736a;
        StoryGalleryView storyGalleryView = storyBrowseUI.f161977g;
        if (storyGalleryView != null) {
            storyGalleryView.setEnabled(false);
            long height = (long) (((storyGalleryView.getHeight() - storyGalleryView.getTranslationY()) / storyGalleryView.getHeight()) * 300);
            if (height < 0) {
                height = 0;
            }
            ImageView imageView = storyBrowseUI.f161978h;
            if (imageView != null && (viewPropertyAnimatorAnimate = imageView.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(height)) != null) {
                duration.start();
            }
            storyGalleryView.animate().translationY(storyGalleryView.getHeight()).setDuration(height).withEndAction(new b(storyBrowseUI)).start();
        }
    }
}
