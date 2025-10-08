package qt2;

import android.view.animation.Animation;
import com.tencent.mm.plugin.gallery.ui.ImageFolderMgrView;

/* loaded from: classes10.dex */
public class u2 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageFolderMgrView f340049a;

    public u2(ImageFolderMgrView imageFolderMgrView) {
        this.f340049a = imageFolderMgrView;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        ImageFolderMgrView imageFolderMgrView = this.f340049a;
        imageFolderMgrView.f130162e.setVisibility(8);
        imageFolderMgrView.f130167m = false;
        imageFolderMgrView.f130168n = false;
        d3 d3Var = imageFolderMgrView.f130172r;
        if (d3Var != null) {
            ((e0) d3Var).a(false);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
