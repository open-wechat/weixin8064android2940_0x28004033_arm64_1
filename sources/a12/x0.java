package a12;

import android.widget.ProgressBar;
import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMPinProgressBtn;

/* loaded from: classes3.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f546e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FavVideoView f547f;

    public x0(FavVideoView favVideoView, int i16, int i17) {
        this.f547f = favVideoView;
        this.f545d = i16;
        this.f546e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavVideoView favVideoView = this.f547f;
        ProgressBar progressBar = favVideoView.f95900z;
        if (progressBar != null && progressBar.getVisibility() != 8) {
            favVideoView.f95900z.setVisibility(8);
        }
        MMPinProgressBtn mMPinProgressBtn = favVideoView.A;
        if (mMPinProgressBtn != null) {
            if (mMPinProgressBtn.getVisibility() != 0) {
                favVideoView.A.setVisibility(0);
            }
            String str = favVideoView.f95881d;
            int i16 = this.f545d;
            Integer numValueOf = Integer.valueOf(i16);
            int i17 = this.f546e;
            m2.j(str, "download video update progress offset:%d  total: %d", numValueOf, Integer.valueOf(i17));
            if (favVideoView.A.getMax() != i17 && i17 > 0) {
                favVideoView.A.setMax(i17);
            }
            favVideoView.A.setProgress(i16);
        }
    }
}
