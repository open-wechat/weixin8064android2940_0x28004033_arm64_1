package gt0;

import a1.f1;
import a1.q0;
import j1.d5;
import j1.r4;
import j1.u2;
import j1.w1;
import java.util.List;
import java.util.ListIterator;
import kotlin.coroutines.Continuation;
import w0.k2;
import x0.f3;

/* loaded from: classes12.dex */
public final class d0 implements f3 {

    /* renamed from: g */
    public static final s1.x f255657g = s1.b.a(z.f255717d, a0.f255640d);

    /* renamed from: a */
    public final f1 f255658a;

    /* renamed from: b */
    public final u2 f255659b;

    /* renamed from: c */
    public final d5 f255660c = r4.a(new c0(this));

    /* renamed from: d */
    public final d5 f255661d = r4.a(new b0(this));

    /* renamed from: e */
    public final u2 f255662e = r4.c(null, null, 2, null);

    /* renamed from: f */
    public final u2 f255663f = r4.c(null, null, 2, null);

    public d0(int i16) {
        this.f255658a = new f1(i16, 0);
        this.f255659b = r4.c(Integer.valueOf(i16), null, 2, null);
    }

    @Override // x0.f3
    public Object a(k2 k2Var, di5.p pVar, Continuation continuation) {
        Object objA = this.f255658a.a(k2Var, pVar, continuation);
        return objA == uh5.a.f373049d ? objA : oh5.f0.f319900a;
    }

    @Override // x0.f3
    public boolean b() {
        return this.f255658a.b();
    }

    @Override // x0.f3
    public float c(float f16) {
        return this.f255658a.c(f16);
    }

    public final a1.n d() {
        Object objPrevious;
        List listB = this.f255658a.f().b();
        ListIterator listIterator = listB.listIterator(listB.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            if (((q0) ((a1.n) objPrevious)).f295a <= 0) {
                break;
            }
        }
        return (a1.n) objPrevious;
    }

    public final int e() {
        return ((Number) this.f255659b.getValue()).intValue();
    }

    public String toString() {
        return "PagerState(pageCount=" + ((Number) ((w1) this.f255660c).getValue()).intValue() + ", currentPage=" + e() + ", currentPageOffset=" + ((Number) ((w1) this.f255661d).getValue()).floatValue() + ')';
    }
}
