package fg1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes14.dex */
public class b0 implements zf1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f228948a;

    public b0(c0 c0Var) {
        this.f228948a = c0Var;
    }

    @Override // zf1.c
    public void D(int i16) {
        c0 c0Var = this.f228948a;
        HashSet hashSet = new HashSet(c0Var.f228963d);
        boolean z16 = x8.f182599a;
        x3.h(new z(this, hashSet, i16));
        if (c0Var.f228961b != null) {
            x3.h(new a0(this, i16));
        }
    }

    @Override // zf1.c
    public void E(boolean z16) {
        m2.j("MicroMsg.BackupPcServer", "onBackupPackAndSendCallback onCancel, isSelf[%b]", Boolean.valueOf(z16));
        this.f228948a.e(z16);
        g0.INSTANCE.idkeyStat(400L, 120L, 1L, false);
    }

    @Override // zf1.c
    public void F() {
        m2.j("MicroMsg.BackupPcServer", "onBackupFinish", null);
        dg1.e.a();
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(400L, 11L, 1L, false);
        c0 c0Var = this.f228948a;
        ag1.s sVar = c0Var.f228962c;
        g0Var.idkeyStat(400L, 12L, sVar == null ? 0L : (System.currentTimeMillis() - sVar.f3071m) / 1000, false);
        ag1.s sVar2 = c0Var.f228962c;
        g0Var.idkeyStat(400L, 13L, sVar2 == null ? 0L : sVar2.f3070l / 1024, false);
        c0Var.d(13737, 0);
        hg1.i.c0(11);
        if (c0Var.f228964e) {
            return;
        }
        c0Var.d(13737, 21);
    }
}
