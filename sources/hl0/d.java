package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.List;

/* loaded from: classes11.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f263094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263095e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(boolean z16, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263094d = z16;
        this.f263095e = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("#collectAppExpStat: ");
        boolean z16 = this.f263094d;
        sb6.append(z16);
        m2.j("MicroMsg.proc.AccProcLifeStats", sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AccProcLifeStats accProcLifeStats = this.f263095e;
        oh5.l lastAppExpFgState = accProcLifeStats.getLastAppExpFgState();
        if (z16 && lastAppExpFgState != null && !((Boolean) lastAppExpFgState.f319907d).booleanValue()) {
            List listAsMutable = accProcLifeStats.asMutable(accProcLifeStats.getAccAppExpFgStat());
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            Object obj = lastAppExpFgState.f319908e;
            listAsMutable.add(new oh5.l(obj, lValueOf));
            StringBuilder sb7 = new StringBuilder("appExpFg: last=");
            Number number = (Number) obj;
            sb7.append(number.longValue());
            sb7.append(", curr=");
            sb7.append(jCurrentTimeMillis);
            sb7.append(", gapMin=");
            long jLongValue = jCurrentTimeMillis - number.longValue();
            long j16 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            sb7.append(jLongValue / j16);
            sb7.append(", totalGapMin=");
            long jLongValue2 = 0;
            for (oh5.l lVar : accProcLifeStats.getAccAppExpFgStat()) {
                jLongValue2 += (((Number) lVar.f319908e).longValue() - ((Number) lVar.f319907d).longValue()) / j16;
            }
            sb7.append(jLongValue2);
            m2.j("MicroMsg.proc.AccProcLifeStats", sb7.toString(), null);
            accProcLifeStats.setLastAppExpFgState(null);
        }
        if (!z16 && (lastAppExpFgState == null || ((Boolean) lastAppExpFgState.f319907d).booleanValue())) {
            m2.j("MicroMsg.proc.AccProcLifeStats", "appExpBg: " + jCurrentTimeMillis, null);
            accProcLifeStats.setLastAppExpFgState(new oh5.l(Boolean.FALSE, Long.valueOf(jCurrentTimeMillis)));
        }
        return oh5.f0.f319900a;
    }
}
