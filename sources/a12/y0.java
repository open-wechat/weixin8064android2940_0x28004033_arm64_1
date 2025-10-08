package a12;

import android.widget.ProgressBar;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.ui.widget.MMPinProgressBtn;

/* loaded from: classes3.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavVideoView f548d;

    public y0(FavVideoView favVideoView) {
        this.f548d = favVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavVideoView favVideoView = this.f548d;
        ProgressBar progressBar = favVideoView.f95900z;
        if (progressBar != null && progressBar.getVisibility() != 0) {
            favVideoView.f95900z.setVisibility(0);
        }
        MMPinProgressBtn mMPinProgressBtn = favVideoView.A;
        if (mMPinProgressBtn == null || mMPinProgressBtn.getVisibility() == 8) {
            return;
        }
        favVideoView.A.setVisibility(8);
    }
}
