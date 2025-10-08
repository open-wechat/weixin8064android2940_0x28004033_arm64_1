package pg2;

import com.tencent.mm.modelbase.n1;
import oh5.f0;
import wq4.al2;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g f327025d;

    /* renamed from: e */
    public final /* synthetic */ al2 f327026e;

    /* renamed from: f */
    public final /* synthetic */ boolean f327027f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, al2 al2Var, boolean z16) {
        super(1);
        this.f327025d = gVar;
        this.f327026e = al2Var;
        this.f327027f = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f0 f0Var;
        qp2.x xVar = (qp2.x) obj;
        f0 f0Var2 = f0.f319900a;
        g gVar = this.f327025d;
        if (xVar != null) {
            n1 n1Var = (n1) xVar.f338777d;
            gVar.onSceneEnd(xVar.f338775b, xVar.f338774a, xVar.f338776c, n1Var);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            gVar.b(this.f327026e, this.f327027f, 1);
        }
        return f0Var2;
    }
}
