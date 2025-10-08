package hg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import java.io.IOException;

/* loaded from: classes14.dex */
public class i0 {

    /* renamed from: a, reason: collision with root package name */
    public int f261364a = 0;

    /* renamed from: b, reason: collision with root package name */
    public long f261365b = 0;

    /* renamed from: c, reason: collision with root package name */
    public long f261366c = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f261367d = false;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f261368e = null;

    public void a() {
        long j16 = this.f261366c;
        this.f261366c = j16 == Database.DictDefaultMatchValue ? 0L : j16 + 1;
        qg1.h hVar = new qg1.h();
        long j17 = this.f261366c;
        hVar.f336774d = j17;
        try {
            m2.j("MicroMsg.BackupHeartBeatHandler", "sendBackupHeartBeatRequest send heartbeat req, ack:%d", Long.valueOf(j17));
            i.W(hVar.toByteArray(), 9);
        } catch (IOException e16) {
            m2.n("MicroMsg.BackupHeartBeatHandler", e16, "buf to BackupHeartBeatRequest err.", new Object[0]);
        }
    }

    public void b(boolean z16) {
        if (z16) {
            nh5.a.g("New BackupHeartBeatHandler EveryTime !", this.f261368e == null);
        }
        m2.j("MicroMsg.BackupHeartBeatHandler", "start backup heart beat handler.", null);
        c();
        this.f261368e = Boolean.FALSE;
        ((rd5.t0) rd5.t0.f344539d).p(new h0(this));
        a();
    }

    public void c() {
        boolean z16 = x8.f182599a;
        this.f261365b = System.currentTimeMillis();
        this.f261367d = false;
        if (this.f261364a != 0) {
            this.f261364a = 0;
            b(false);
        }
    }
}
