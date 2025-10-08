package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.List;

/* loaded from: classes11.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f263128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263129e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(boolean z16, AccProcLifeStats accProcLifeStats) {
        super(0);
        this.f263128d = z16;
        this.f263129e = accProcLifeStats;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("#collectNetworkStatus: ");
        boolean z16 = this.f263128d;
        sb6.append(z16);
        m2.j("MicroMsg.proc.AccProcLifeStats", sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AccProcLifeStats accProcLifeStats = this.f263129e;
        oh5.l lastNetworkState = accProcLifeStats.getLastNetworkState();
        if (z16 && lastNetworkState != null && !((Boolean) lastNetworkState.f319907d).booleanValue()) {
            List listAsMutable = accProcLifeStats.asMutable(accProcLifeStats.getAccNetworkState());
            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
            Object obj = lastNetworkState.f319908e;
            listAsMutable.add(new oh5.l(obj, lValueOf));
            StringBuilder sb7 = new StringBuilder("network recover: last=");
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
            for (oh5.l lVar : accProcLifeStats.getAccNetworkState()) {
                jLongValue2 += (((Number) lVar.f319908e).longValue() - ((Number) lVar.f319907d).longValue()) / j16;
            }
            sb7.append(jLongValue2);
            m2.j("MicroMsg.proc.AccProcLifeStats", sb7.toString(), null);
            accProcLifeStats.setLastNetworkState(null);
        }
        if (!z16 && (lastNetworkState == null || ((Boolean) lastNetworkState.f319907d).booleanValue())) {
            m2.j("MicroMsg.proc.AccProcLifeStats", "network lost: " + jCurrentTimeMillis, null);
            accProcLifeStats.setLastNetworkState(new oh5.l(Boolean.FALSE, Long.valueOf(jCurrentTimeMillis)));
        }
        return oh5.f0.f319900a;
    }
}
