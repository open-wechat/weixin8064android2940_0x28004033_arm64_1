package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f263103e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f263104f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f263105g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f263106h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AccProcLifeStats accProcLifeStats, String str, long j16, long j17, long j18) {
        super(0);
        this.f263102d = accProcLifeStats;
        this.f263103e = str;
        this.f263104f = j16;
        this.f263105g = j17;
        this.f263106h = j18;
    }

    @Override // di5.a
    public Object invoke() {
        AccProcLifeStats accProcLifeStats = this.f263102d;
        Map mapAsMutable = accProcLifeStats.asMutable(accProcLifeStats.getAccExitGroup());
        Map<String, Long> accExitGroup = accProcLifeStats.getAccExitGroup();
        String str = this.f263103e;
        Long l16 = accExitGroup.get(str);
        long jLongValue = 0;
        if (l16 == null) {
            l16 = 0L;
        }
        long jLongValue2 = l16.longValue();
        long j16 = this.f263104f;
        mapAsMutable.put(str, Long.valueOf(jLongValue2 + j16));
        StringBuilder sb6 = new StringBuilder("proc exit ago: ");
        long j17 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        sb6.append(j16 / j17);
        sb6.append(", acc=");
        sb6.append(accProcLifeStats.getAccExitDuringMs() / j17);
        sb6.append(", type=");
        sb6.append(str);
        m2.j("MicroMsg.proc.AccProcLifeStats", sb6.toString(), null);
        if (j16 > 0) {
            List listAsMutable = accProcLifeStats.asMutable(accProcLifeStats.getAccProcSate());
            long j18 = this.f263105g;
            Long lValueOf = Long.valueOf(j18);
            long j19 = this.f263106h;
            listAsMutable.add(new oh5.l(lValueOf, Long.valueOf(j19)));
            StringBuilder sb7 = new StringBuilder("push recover: last=");
            sb7.append(j18);
            sb7.append(", curr=");
            sb7.append(j19);
            sb7.append(", gapMin=");
            sb7.append((j19 - j18) / j17);
            sb7.append(", totalGapMin=");
            for (oh5.l lVar : accProcLifeStats.getAccProcSate()) {
                jLongValue += (((Number) lVar.f319908e).longValue() - ((Number) lVar.f319907d).longValue()) / j17;
            }
            sb7.append(jLongValue);
            m2.j("MicroMsg.proc.AccProcLifeStats", sb7.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
