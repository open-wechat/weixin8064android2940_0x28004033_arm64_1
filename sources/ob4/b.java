package ob4;

import com.tencent.mm.plugin.vlog.model.p0;
import com.tencent.mm.plugin.vlog.model.p1;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ g f317684d;

    /* renamed from: e */
    public final /* synthetic */ int f317685e;

    /* renamed from: f */
    public final /* synthetic */ p0 f317686f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, int i16, p0 p0Var) {
        super(2);
        this.f317684d = gVar;
        this.f317685e = i16;
        this.f317686f = p0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        long jLongValue = ((Number) obj2).longValue();
        p1 p1Var = (p1) this.f317686f;
        g gVar = this.f317684d;
        gVar.getClass();
        StringBuilder sb6 = new StringBuilder("onFrameDecode: ");
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        sb6.append(", pts:");
        sb6.append(jLongValue);
        sb6.append(", index:");
        sb6.append(this.f317685e);
        sb6.append(", materialStart:");
        sb6.append(p1Var.f165636a);
        sb6.append(", materialEnd:");
        sb6.append(p1Var.f165637b);
        m2.j("MicroMsg.VLogAudioBackgroundDecoder", sb6.toString(), null);
        long j16 = gVar.E;
        if (j16 > 0) {
            long j17 = jLongValue - j16;
            if (j17 > 0) {
                long j18 = j17 / 1000;
                gVar.D = j18;
                if (j18 <= 0) {
                    gVar.D = 23L;
                }
            }
        }
        m2.j("MicroMsg.VLogAudioBackgroundDecoder", "onFrameDecode, currentAudioFrameInterval:" + gVar.D, null);
        gVar.f317707y.post(new f(jLongValue, p1Var, gVar, bArr));
        gVar.E = jLongValue;
        return f0.f319900a;
    }
}
