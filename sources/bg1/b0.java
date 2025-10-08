package bg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import hg1.r0;

/* loaded from: classes14.dex */
public class b0 implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f15387a;

    public b0(d0 d0Var) {
        this.f15387a = d0Var;
    }

    @Override // hg1.r0
    public void a() {
        zf1.g gVarE = d.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        this.f15387a.h(gVarE.f444539a);
    }

    @Override // hg1.r0
    public void b(int i16) {
        zf1.g gVarE = d.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        int i17 = gVarE.f444539a;
        d0 d0Var = this.f15387a;
        if (i16 == 1) {
            if (i17 == 14) {
                m2.j("MicroMsg.BackupMoveServer", "speedCallback is weak connect now.", null);
                d.i().e().f444539a = 4;
                d0Var.h(4);
                return;
            }
            return;
        }
        if (i16 == 0 && i17 == 4) {
            m2.j("MicroMsg.BackupMoveServer", "speedCallback is normal speed now.", null);
            d.i().e().f444539a = 14;
            d0Var.h(14);
        }
    }

    @Override // hg1.r0
    public void c() {
        zf1.g gVarE = d.i().e();
        gVarE.getClass();
        boolean z16 = x8.f182599a;
        int i16 = gVarE.f444539a;
        m2.e("MicroMsg.BackupMoveServer", "speedOverTime callback, backupState[%d]", Integer.valueOf(i16));
        if (i16 == 14 || i16 == 4) {
            d0 d0Var = this.f15387a;
            d0Var.e(true);
            d.i().h().e();
            d.i().e().f444539a = -4;
            d0Var.h(-4);
        }
    }
}
