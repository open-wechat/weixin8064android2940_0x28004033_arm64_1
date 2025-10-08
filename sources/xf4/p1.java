package xf4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes10.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f423117d;

    public p1(r1 r1Var) {
        this.f423117d = r1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r1 r1Var = this.f423117d;
        int width = r1Var.getWidth();
        int height = r1Var.getHeight();
        r1Var.f423134d.getPixels(r1Var.f423145r, 0, width, 0, 0, width, height);
        float f16 = width * height;
        float f17 = 0.0f;
        float f18 = 0.0f;
        for (int i16 = 0; i16 < f16; i16++) {
            if (r1Var.f423145r[i16] == 0) {
                f18 += 1.0f;
            }
        }
        if (f18 >= 0.0f && f16 > 0.0f) {
            f17 = f18 / f16;
        }
        m2.j("MicroMsg.WalletScratchShakeView", "erasePercent: %s", Float.valueOf(f17));
        m2.j("MicroMsg.WalletScratchShakeView", "", null);
        if (f17 >= r1Var.B) {
            r1Var.A = true;
            if (r1Var.f423147t) {
                return;
            }
            x3.h(new q1(r1Var));
            r1Var.f423147t = true;
        }
    }
}
