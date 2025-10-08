package j61;

import android.util.Pair;

/* loaded from: classes8.dex */
public class o1 extends qe1.w {

    /* renamed from: a */
    public final /* synthetic */ qe1.t f277558a;

    /* renamed from: b */
    public final /* synthetic */ q1 f277559b;

    public o1(q1 q1Var, qe1.t tVar) {
        this.f277559b = q1Var;
        this.f277558a = tVar;
    }

    @Override // qe1.w
    public void a(String str, qe1.y yVar) {
        super.a(str, yVar);
        q1 q1Var = this.f277559b;
        int i16 = q1Var.f277570g;
        String str2 = q1Var.f277571h;
        qe1.t tVar = this.f277558a;
        tVar.h(i16, str2, (qe1.y) ((Pair) tVar.f336060m.get(i16)).first, null, true);
    }
}
