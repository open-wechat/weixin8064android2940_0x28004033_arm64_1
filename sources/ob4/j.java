package ob4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f317711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar) {
        super(1);
        this.f317711d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l lVar;
        long jLongValue = ((Number) obj).longValue();
        m2.j("MicroMsg.VLogDecoder", "get bitmap " + jLongValue, null);
        while (true) {
            lVar = this.f317711d;
            if (jLongValue <= lVar.f317720g) {
                break;
            }
            gk3.g gVar = lVar.f317721h;
            if (gVar == null) {
                kotlin.jvm.internal.o.o("frameRetriever");
                throw null;
            }
            gk3.a aVarA = gVar.a();
            StringBuilder sb6 = new StringBuilder("get frame ");
            sb6.append(aVarA != null ? Long.valueOf(aVarA.f247902b) : null);
            sb6.append(" blendBitmapProvider: ");
            sb6.append(jLongValue);
            m2.j("MicroMsg.VLogDecoder", sb6.toString(), null);
            if (aVarA == null) {
                break;
            }
            long j16 = aVarA.f247902b;
            if (j16 <= 0) {
                break;
            }
            lVar.f317720g += j16;
            lVar.f317719f = aVarA;
        }
        gk3.a aVar = lVar.f317719f;
        if (aVar != null) {
            return aVar.f247901a;
        }
        return null;
    }
}
