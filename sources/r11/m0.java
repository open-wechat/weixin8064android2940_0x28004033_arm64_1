package r11;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n0 f341426d;

    public m0(n0 n0Var) {
        this.f341426d = n0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n0 n0Var = this.f341426d;
        n0Var.getClass();
        m2.j("MicroMsg.SDK.SyncTask", "task run manualFinish = false", null);
        n0Var.getClass();
        n0Var.c(n0Var.b());
        long j16 = n0Var.f341431d;
        boolean z16 = x8.f182599a;
        n0Var.f341432e = SystemClock.elapsedRealtime() - j16;
    }
}
