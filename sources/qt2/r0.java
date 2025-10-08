package qt2;

import android.view.animation.Animation;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;

/* loaded from: classes10.dex */
public class r0 implements Animation.AnimationListener {

    /* renamed from: a */
    public final Runnable f339994a = new q0(this);

    /* renamed from: b */
    public final /* synthetic */ AlbumPreviewUI f339995b;

    public r0(AlbumPreviewUI albumPreviewUI) {
        this.f339995b = albumPreviewUI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        AlbumPreviewUI albumPreviewUI = this.f339995b;
        albumPreviewUI.f130135q.setVisibility(0);
        albumPreviewUI.f130135q.postDelayed(this.f339994a, 4000L);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
