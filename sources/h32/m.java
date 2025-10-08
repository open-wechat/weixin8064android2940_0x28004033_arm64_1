package h32;

import b32.s1;
import java.util.List;
import ph5.n0;
import pp2.ua;

/* loaded from: classes9.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p f258805d;

    /* renamed from: e */
    public final /* synthetic */ String f258806e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f258807f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, String str, di5.l lVar) {
        super(1);
        this.f258805d = pVar;
        this.f258806e = str;
        this.f258807f = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        List resultList = (List) obj;
        kotlin.jvm.internal.o.g(resultList, "resultList");
        this.f258805d.f258812a.remove(this.f258806e);
        Object s1Var = (ua) n0.X(resultList);
        if (s1Var == null) {
            s1Var = new s1();
        }
        this.f258807f.invoke(s1Var);
        return oh5.f0.f319900a;
    }
}
