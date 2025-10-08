package hg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class h0 implements de5.h {

    /* renamed from: d */
    public final /* synthetic */ i0 f261349d;

    public h0(i0 i0Var) {
        this.f261349d = i0Var;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "BackupSendBackupHeartBeat";
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        while (true) {
            i0 i0Var = this.f261349d;
            if (i0Var.f261368e.booleanValue()) {
                return;
            }
            try {
                Thread.sleep(1000L);
            } catch (Exception unused) {
            }
            if (i0Var.f261368e.booleanValue()) {
                m2.e("MicroMsg.BackupHeartBeatHandler", "start BackupSendBackupHeartBeat thread stopped.", null);
                return;
            }
            long j16 = i0Var.f261365b;
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() - j16;
            if (i0Var.f261367d) {
                if (jCurrentTimeMillis >= 5000) {
                    if (i0Var.f261364a != 1) {
                        m2.e("MicroMsg.BackupHeartBeatHandler", "start weak connect Timeout Now! heartBeatTimeStamp[%d], timeDiff[%d]", Long.valueOf(i0Var.f261365b), Long.valueOf(jCurrentTimeMillis));
                        i0Var.f261364a = 1;
                        return;
                    }
                    return;
                }
            } else if (jCurrentTimeMillis < 10000) {
                i0Var.f261364a = 0;
            } else {
                m2.e("MicroMsg.BackupHeartBeatHandler", "start send heartbeat req, heartBeatTimeStamp[%d], timeDiff[%d]", Long.valueOf(i0Var.f261365b), Long.valueOf(jCurrentTimeMillis));
                i0Var.a();
                i0Var.c();
                i0Var.f261367d = true;
            }
        }
    }
}
