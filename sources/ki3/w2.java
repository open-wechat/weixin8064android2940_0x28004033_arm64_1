package ki3;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class w2 implements com.tencent.mm.plugin.mmsight.ui.r {

    /* renamed from: a */
    public final /* synthetic */ z2 f290304a;

    public w2(z2 z2Var) {
        this.f290304a = z2Var;
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveRecordButtonPlugin", "onLongPressFinish", null);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        z2 z2Var = this.f290304a;
        z2Var.f290342o = jElapsedRealtime;
        z2Var.k(false);
        lp1.g.f299044a.j("SnsPublishProcess", "endSessionShot", 1, jp1.u.f281697e);
    }
}
