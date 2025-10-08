package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;

/* loaded from: classes11.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263117d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263118e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(long j16, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263117d = j16;
        this.f263118e = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = this.f263117d;
        long j17 = jCurrentTimeMillis - j16;
        m2.j("MicroMsg.proc.AccProcLifeStats", "#collectHibernateTime: " + j16, null);
        AccProcLifeStats accProcLifeStats = this.f263118e;
        accProcLifeStats.asMutable(accProcLifeStats.getAccHibernateList()).add(new oh5.l(Long.valueOf(j17), Long.valueOf(jCurrentTimeMillis)));
        StringBuilder sb6 = new StringBuilder("mars recover: last=");
        sb6.append(j17);
        sb6.append(", curr=");
        sb6.append(jCurrentTimeMillis);
        sb6.append(", gapMin=");
        long j18 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        sb6.append(j16 / j18);
        sb6.append(", totalGapMin=");
        long jLongValue = 0;
        for (oh5.l lVar : accProcLifeStats.getAccHibernateList()) {
            jLongValue += (((Number) lVar.f319908e).longValue() - ((Number) lVar.f319907d).longValue()) / j18;
        }
        sb6.append(jLongValue);
        m2.j("MicroMsg.proc.AccProcLifeStats", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
