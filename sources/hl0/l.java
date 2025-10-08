package hl0;

import com.tencent.mm.matrix.battery.accumulate.acc.AccProcLifeStats;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.List;

/* loaded from: classes11.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f263113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccProcLifeStats f263114e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f263115f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f263116g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(long j16, AccProcLifeStats accProcLifeStats, long j17, long j18) {
        super(0);
        this.f263113d = j16;
        this.f263114e = accProcLifeStats;
        this.f263115f = j17;
        this.f263116g = j18;
    }

    @Override // di5.a
    public Object invoke() {
        long jLongValue = 0;
        if (this.f263113d > 0) {
            AccProcLifeStats accProcLifeStats = this.f263114e;
            List listAsMutable = accProcLifeStats.asMutable(accProcLifeStats.getAccProcSate());
            long j16 = this.f263115f;
            Long lValueOf = Long.valueOf(j16);
            long j17 = this.f263116g;
            listAsMutable.add(new oh5.l(lValueOf, Long.valueOf(j17)));
            StringBuilder sb6 = new StringBuilder("push recover: last=");
            sb6.append(j16);
            sb6.append(", curr=");
            sb6.append(j17);
            sb6.append(", gapMin=");
            long j18 = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            sb6.append((j17 - j16) / j18);
            sb6.append(", totalGapMin=");
            for (oh5.l lVar : accProcLifeStats.getAccProcSate()) {
                jLongValue += (((Number) lVar.f319908e).longValue() - ((Number) lVar.f319907d).longValue()) / j18;
            }
            sb6.append(jLongValue);
            m2.j("MicroMsg.proc.AccProcLifeStats", sb6.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
