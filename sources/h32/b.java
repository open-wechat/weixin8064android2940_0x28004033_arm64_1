package h32;

import java.util.List;
import ph5.n0;

/* loaded from: classes9.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f258695d;

    /* renamed from: e */
    public final /* synthetic */ String f258696e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f258697f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p pVar, String str, di5.l lVar) {
        super(1);
        this.f258695d = pVar;
        this.f258696e = str;
        this.f258697f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List resultList = (List) obj;
        kotlin.jvm.internal.o.g(resultList, "resultList");
        this.f258695d.f258812a.remove(this.f258696e);
        this.f258697f.invoke(n0.V(resultList));
        return oh5.f0.f319900a;
    }
}
