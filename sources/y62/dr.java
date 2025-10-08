package y62;

import android.widget.FrameLayout;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;

/* loaded from: classes9.dex */
public final class dr implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ er f430483d;

    public dr(er erVar) {
        this.f430483d = erVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        er erVar = this.f430483d;
        RoundCornerConstraintLayout roundCornerConstraintLayout = erVar.G;
        if (roundCornerConstraintLayout != null) {
            roundCornerConstraintLayout.setVisibility(8);
        }
        RoundedCornerFrameLayout roundedCornerFrameLayout = erVar.H;
        if (roundedCornerFrameLayout != null) {
            roundedCornerFrameLayout.setVisibility(0);
        }
        FrameLayout frameLayout = erVar.F;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(0);
    }
}
