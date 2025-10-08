package xh3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f423903d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f0 f0Var) {
        super(1);
        this.f423903d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f0 f0Var;
        long jLongValue = ((Number) obj).longValue();
        m2.j("MicroMsg.Media.VideoMixer", "get bitmap " + jLongValue, null);
        while (true) {
            long j16 = jLongValue / 1000;
            f0Var = this.f423903d;
            if (j16 <= f0Var.f423834c) {
                break;
            }
            gk3.g gVar = f0Var.f423836e;
            if (gVar == null) {
                kotlin.jvm.internal.o.o("frameRetriever");
                throw null;
            }
            gk3.a aVarA = gVar.a();
            StringBuilder sb6 = new StringBuilder("get frame ");
            sb6.append(aVarA != null ? Long.valueOf(aVarA.f247902b) : null);
            sb6.append(" blendBitmapProvider: ");
            sb6.append(jLongValue);
            m2.j("MicroMsg.Media.VideoMixer", sb6.toString(), null);
            if (aVarA == null) {
                break;
            }
            long j17 = aVarA.f247902b;
            if (j17 <= 0) {
                break;
            }
            f0Var.f423834c += j17;
            f0Var.f423835d = aVarA;
        }
        gk3.a aVar = f0Var.f423835d;
        if (aVar != null) {
            return aVar.f247901a;
        }
        return null;
    }
}
