package hg1;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class j0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ Long f261373d;

    /* renamed from: e */
    public final /* synthetic */ int f261374e;

    /* renamed from: f */
    public final /* synthetic */ Long f261375f;

    /* renamed from: g */
    public final /* synthetic */ k0 f261376g;

    public j0(k0 k0Var, Long l16, int i16, Long l17) {
        this.f261376g = k0Var;
        this.f261373d = l16;
        this.f261374e = i16;
        this.f261375f = l17;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        k0 k0Var;
        boolean z16 = x8.f182599a;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Long l16 = this.f261373d;
        long jLongValue = l16.longValue();
        long jLongValue2 = lValueOf.longValue();
        long jA = 0;
        while (true) {
            long j16 = jLongValue2 + 86400000;
            k0Var = this.f261376g;
            if (jLongValue > j16) {
                break;
            }
            jA += k0Var.a(jLongValue);
            jLongValue += 86400000;
        }
        k0Var.getClass();
        Long lValueOf2 = Long.valueOf(jA);
        Integer numValueOf = Integer.valueOf(this.f261374e);
        Long l17 = this.f261375f;
        m2.j("MicroMsg.BackupLogManager", "backupAfterLogTimeHandler, backupMode[%d], endAfterLogTime[%d], startAfterLogTime[%d], endAfterLogSize[%d], startAfterLogSize[%d]", numValueOf, lValueOf, l16, lValueOf2, l17);
        if (lValueOf2.longValue() == 0 || lValueOf2.longValue() <= l17.longValue()) {
            return false;
        }
        this.f261376g.b(this.f261374e, lValueOf.longValue() - l16.longValue(), lValueOf2.longValue() - l17.longValue(), true);
        return false;
    }
}
