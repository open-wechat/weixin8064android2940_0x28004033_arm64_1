package ob4;

import android.graphics.Bitmap;
import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ l f317709d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar) {
        super(2);
        this.f317709d = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        ((Number) obj2).longValue();
        di5.p pVar = this.f317709d.f317715b;
        if (pVar != null) {
            Long lValueOf = Long.valueOf(jLongValue);
            l lVar = this.f317709d;
            int i16 = lVar.f317718e;
            lVar.f317718e = i16 + 1;
            pVar.invoke(lValueOf, Integer.valueOf(i16));
        }
        l lVar2 = this.f317709d;
        nb4.i.a(lVar2.f317717d, (Bitmap) ((j) lVar2.f317723j).invoke(Long.valueOf(jLongValue)), this.f317709d.f317722i, null, 4, null);
        return f0.f319900a;
    }
}
