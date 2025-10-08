package ki3;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class f3 implements com.tencent.mm.plugin.mmsight.ui.j0 {

    /* renamed from: a */
    public final /* synthetic */ r3 f290045a;

    public f3(r3 r3Var) {
        this.f290045a = r3Var;
    }

    @Override // com.tencent.mm.plugin.mmsight.ui.j0
    public final void a() {
        r3 r3Var = this.f290045a;
        long j16 = r3Var.f290234r;
        if (j16 != -1) {
            boolean z16 = x8.f182599a;
            if (SystemClock.elapsedRealtime() - j16 <= r3Var.f290233q) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMRecordUI", "onSimpleTap too often! %s", com.tencent.mm.sdk.platformtools.c4.b(true));
                return;
            }
        }
        boolean z17 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMRecordUI", "onSimpleTap %s", com.tencent.mm.sdk.platformtools.c4.b(true));
        ui3.z.p(r3Var.f290224e, ui3.y.f373241s, null, 2, null);
        r3Var.f290234r = SystemClock.elapsedRealtime();
    }
}
