package hg1;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes14.dex */
public class q0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f261415d;

    public q0(s0 s0Var) {
        this.f261415d = s0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        long jLongValue;
        s0 s0Var = this.f261415d;
        long j16 = s0Var.f261427f;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        if (jCurrentTimeMillis != 0) {
            long j17 = (s0Var.f261424c / jCurrentTimeMillis) * 1000;
            s0Var.f261423b = j17;
            ((LinkedList) s0Var.f261432k).offer(Long.valueOf(j17));
            try {
                jLongValue = ((Long) ((LinkedList) s0Var.f261432k).poll()).longValue();
            } catch (Exception unused) {
                jLongValue = 0;
            }
            long j18 = (((s0Var.f261422a * 10) - jLongValue) + s0Var.f261423b) / 10;
            s0Var.f261423b = j18;
            if (j18 <= 0) {
                j18 = 0;
            }
            s0Var.f261423b = j18;
            s0Var.f261422a = j18;
            s0Var.f261424c = 0L;
            s0Var.f261427f = System.currentTimeMillis();
            s0Var.f261433l.a();
            long j19 = s0Var.f261423b;
            if (j19 >= 102400) {
                if (s0Var.f261429h != 0) {
                    s0Var.f261429h = 0;
                    s0Var.f261428g = 0L;
                    s0Var.f261433l.b(0);
                    m2.j("MicroMsg.BackupSpeedCalculator", "backupGetSpeedTimeHandler is not low speed now.", null);
                }
            } else if (j19 < 2) {
                int i16 = s0Var.f261429h;
                if (i16 == 0) {
                    s0Var.f261429h = 1;
                    s0Var.f261433l.b(1);
                    s0Var.f261428g = System.currentTimeMillis();
                    m2.e("MicroMsg.BackupSpeedCalculator", "backupGetSpeedTimeHandler is too low speed! backupLowSpeedStartTime[%d]", Long.valueOf(s0Var.f261428g));
                } else if (i16 == 1) {
                    long j26 = s0Var.f261428g;
                    if (j26 <= 0) {
                        s0Var.f261428g = System.currentTimeMillis();
                        m2.e("MicroMsg.BackupSpeedCalculator", "backupGetSpeedTimeHandler is too low speed! backupLowSpeedStartTime[%d]", Long.valueOf(s0Var.f261428g));
                    } else if (System.currentTimeMillis() - j26 > 600000) {
                        m2.e("MicroMsg.BackupSpeedCalculator", "backupGetSpeedTimeHandler low speed overtime, overtime[%d]", Long.valueOf(System.currentTimeMillis() - s0Var.f261428g));
                        s0Var.f261429h = 2;
                        s0Var.f261433l.c();
                        s0Var.f261428g = 0L;
                        return false;
                    }
                }
            } else if (s0Var.f261429h != 1) {
                s0Var.f261429h = 1;
                s0Var.f261433l.b(1);
                m2.e("MicroMsg.BackupSpeedCalculator", "backupGetSpeedTimeHandler is weak now.", null);
            }
        }
        return true;
    }
}
