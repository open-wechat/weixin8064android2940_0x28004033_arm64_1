package np3;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.setting.ui.setting.PreviewHdHeadImg;
import nt0.l8;
import nt0.w1;
import rg0.j1;
import rt.a0;
import rt.c0;

/* loaded from: classes9.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f313285d;

    public e(Bitmap bitmap) {
        this.f313285d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1.a();
        w1.s();
        if (j1.a()) {
            Bitmap bitmap = this.f313285d;
            if (bitmap != null) {
                ((w) ((a0) n0.c(a0.class))).getClass();
                PreviewHdHeadImg.K6(bitmap, b1.da().f(w1.s() + ".last", true, false));
            }
            c0 c0Var = (c0) n0.c(c0.class);
            String strS = w1.s();
            ((w) c0Var).getClass();
            l8.f314322c.b(com.tencent.mm.modelavatar.g.c(strS, false, true));
            ((fr2.e) ((b10.c0) n0.c(b10.c0.class))).aa();
        }
    }
}
