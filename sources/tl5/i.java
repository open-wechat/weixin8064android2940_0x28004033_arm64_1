package tl5;

import java.util.List;
import pl5.a1;
import pl5.f0;
import pl5.l0;
import pl5.m0;
import pl5.n;
import pl5.w0;

/* loaded from: classes14.dex */
public final class i implements l0 {

    /* renamed from: a */
    public final List f365731a;

    /* renamed from: b */
    public final sl5.j f365732b;

    /* renamed from: c */
    public final d f365733c;

    /* renamed from: d */
    public final sl5.d f365734d;

    /* renamed from: e */
    public final int f365735e;

    /* renamed from: f */
    public final w0 f365736f;

    /* renamed from: g */
    public final n f365737g;

    /* renamed from: h */
    public final f0 f365738h;

    /* renamed from: i */
    public final int f365739i;

    /* renamed from: j */
    public final int f365740j;

    /* renamed from: k */
    public final int f365741k;

    /* renamed from: l */
    public int f365742l;

    public i(List list, sl5.j jVar, d dVar, sl5.d dVar2, int i16, w0 w0Var, n nVar, f0 f0Var, int i17, int i18, int i19) {
        this.f365731a = list;
        this.f365734d = dVar2;
        this.f365732b = jVar;
        this.f365733c = dVar;
        this.f365735e = i16;
        this.f365736f = w0Var;
        this.f365737g = nVar;
        this.f365738h = f0Var;
        this.f365739i = i17;
        this.f365740j = i18;
        this.f365741k = i19;
    }

    public a1 a(w0 w0Var, sl5.j jVar, d dVar, sl5.d dVar2) {
        List list = this.f365731a;
        int size = list.size();
        int i16 = this.f365735e;
        if (i16 >= size) {
            throw new AssertionError();
        }
        this.f365742l++;
        d dVar3 = this.f365733c;
        if (dVar3 != null) {
            if (!this.f365734d.j(w0Var.f328656a)) {
                throw new IllegalStateException("network interceptor " + list.get(i16 - 1) + " must retain the same host and port");
            }
        }
        if (dVar3 != null && this.f365742l > 1) {
            throw new IllegalStateException("network interceptor " + list.get(i16 - 1) + " must call proceed() exactly once");
        }
        List list2 = this.f365731a;
        i iVar = new i(list2, jVar, dVar, dVar2, i16 + 1, w0Var, this.f365737g, this.f365738h, this.f365739i, this.f365740j, this.f365741k);
        m0 m0Var = (m0) list2.get(i16);
        a1 a1VarA = m0Var.a(iVar);
        if (dVar != null && i16 + 1 < list.size() && iVar.f365742l != 1) {
            throw new IllegalStateException("network interceptor " + m0Var + " must call proceed() exactly once");
        }
        if (a1VarA == null) {
            throw new NullPointerException("interceptor " + m0Var + " returned null");
        }
        if (a1VarA.f328436m != null) {
            return a1VarA;
        }
        throw new IllegalStateException("interceptor " + m0Var + " returned a response with no body");
    }
}
