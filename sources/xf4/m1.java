package xf4;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class m1 extends wp4.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f423091d;

    public m1(r1 r1Var) {
        this.f423091d = r1Var;
    }

    @Override // wp4.c
    public void onRelease() {
    }

    @Override // wp4.c
    public void onShake(boolean z16) {
        r1 r1Var = this.f423091d;
        long j16 = r1Var.f423152y;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
        if (r1Var.f423153z) {
            if (jElapsedRealtime < 80) {
                return;
            }
        } else if (jElapsedRealtime < 1200) {
            return;
        }
        r1Var.f423152y = SystemClock.elapsedRealtime();
        r1Var.f423153z = true;
        if (r1Var.A) {
            m2.j("MicroMsg.WalletScratchShakeView", "onStartShakeOrClick, already finish clear mask", null);
            return;
        }
        if (r1Var.b()) {
            return;
        }
        if (r1Var.f423151x) {
            r1Var.f423150w += r1Var.getHeight() / 6;
            r1Var.c();
        } else {
            r1Var.f423149v += r1Var.getHeight() / 6;
            r1Var.c();
        }
        r1Var.f423151x = !r1Var.f423151x;
        if (!r1Var.f423146s) {
            x3.i(new n1(r1Var), 50L);
            r1Var.f423146s = true;
        }
        r1Var.b();
    }
}
