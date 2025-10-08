package a12;

import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;

/* loaded from: classes3.dex */
public class z0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f549d;

    public z0(a1 a1Var) {
        this.f549d = a1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavVideoView favVideoView = this.f549d.f436d;
        if (favVideoView.f95884g != null) {
            favVideoView.g(favVideoView.f95891q);
        }
    }
}
