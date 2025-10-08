package j24;

import android.content.Context;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class h extends o35.y {

    /* renamed from: a, reason: collision with root package name */
    public StoryGalleryView f276315a;

    /* renamed from: b, reason: collision with root package name */
    public float f276316b;

    /* renamed from: c, reason: collision with root package name */
    public int f276317c;

    /* renamed from: d, reason: collision with root package name */
    public int f276318d;

    @Override // o35.y
    public boolean a(MotionEvent event, boolean z16, int i16) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationY;
        StoryGalleryView storyGalleryView;
        kotlin.jvm.internal.o.g(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                if (this.f276317c > 0 && this.f276318d == 1) {
                    StoryGalleryView storyGalleryView2 = this.f276315a;
                    if (storyGalleryView2 != null && (viewPropertyAnimatorAnimate = storyGalleryView2.animate()) != null && (viewPropertyAnimatorTranslationY = viewPropertyAnimatorAnimate.translationY(0.0f)) != null) {
                        viewPropertyAnimatorTranslationY.start();
                    }
                    this.f276318d = 0;
                    Context context = a3.f181960a;
                    Object systemService = context.getSystemService("vibrator");
                    Vibrator vibrator = systemService instanceof Vibrator ? (Vibrator) systemService : null;
                    if (vibrator != null) {
                        vibrator.vibrate(10L);
                    }
                    tw4.e1.S(context, context.getString(R.string.jlz));
                }
                this.f276317c = 0;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m2.j("MicroMsg.GalleryOverScrollConsumer", "LogStory: touch cancel", null);
                    this.f276318d = 0;
                    StoryGalleryView storyGalleryView3 = this.f276315a;
                    if (storyGalleryView3 != null) {
                        storyGalleryView3.setTranslationY(0.0f);
                    }
                    this.f276317c = 0;
                }
            } else if (z16) {
                this.f276318d = i16;
                z = i16 == 1;
                float y16 = event.getY() - this.f276316b;
                if (y16 <= 0.0f && (storyGalleryView = this.f276315a) != null) {
                    this.f276317c = -((int) y16);
                    storyGalleryView.animate().cancel();
                    storyGalleryView.setTranslationY(y16 / 2);
                }
            }
        } else {
            event.getX();
            this.f276316b = event.getY();
        }
        return z;
    }

    @Override // o35.y
    public int b() {
        return 1;
    }
}
