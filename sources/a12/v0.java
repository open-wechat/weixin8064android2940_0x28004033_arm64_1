package a12;

import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;

/* loaded from: classes3.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavVideoView f541d;

    public v0(FavVideoView favVideoView) {
        this.f541d = favVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavVideoView favVideoView = this.f541d;
        if (favVideoView.f95884g != null) {
            favVideoView.g(favVideoView.f95891q);
        }
    }
}
