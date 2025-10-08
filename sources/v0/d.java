package v0;

import j1.r4;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a */
    public final v2 f377401a;

    /* renamed from: b */
    public final Object f377402b;

    /* renamed from: c */
    public final q f377403c;

    /* renamed from: d */
    public final j1.u2 f377404d;

    /* renamed from: e */
    public final j1.u2 f377405e;

    /* renamed from: f */
    public final h1 f377406f;

    /* renamed from: g */
    public final o1 f377407g;

    /* renamed from: h */
    public final v f377408h;

    /* renamed from: i */
    public final v f377409i;

    /* renamed from: j */
    public final v f377410j;

    /* renamed from: k */
    public final v f377411k;

    public d(Object obj, v2 typeConverter, Object obj2) {
        kotlin.jvm.internal.o.g(typeConverter, "typeConverter");
        this.f377401a = typeConverter;
        this.f377402b = obj2;
        this.f377403c = new q(typeConverter, obj, null, 0L, 0L, false, 60, null);
        this.f377404d = r4.c(Boolean.FALSE, null, 2, null);
        this.f377405e = r4.c(obj, null, 2, null);
        this.f377406f = new h1();
        this.f377407g = new o1(0.0f, 0.0f, obj2, 3, null);
        v vVar = (v) ((w2) typeConverter).f377644a.invoke(obj);
        int iB = vVar.b();
        for (int i16 = 0; i16 < iB; i16++) {
            vVar.e(i16, Float.NEGATIVE_INFINITY);
        }
        this.f377408h = vVar;
        v vVar2 = (v) ((w2) this.f377401a).f377644a.invoke(obj);
        int iB2 = vVar2.b();
        for (int i17 = 0; i17 < iB2; i17++) {
            vVar2.e(i17, Float.POSITIVE_INFINITY);
        }
        this.f377409i = vVar2;
        this.f377410j = vVar;
        this.f377411k = vVar2;
    }

    public static final Object a(d dVar, Object obj) {
        v vVar = dVar.f377408h;
        v vVar2 = dVar.f377410j;
        boolean zB = kotlin.jvm.internal.o.b(vVar2, vVar);
        v vVar3 = dVar.f377411k;
        if (zB && kotlin.jvm.internal.o.b(vVar3, dVar.f377409i)) {
            return obj;
        }
        w2 w2Var = (w2) dVar.f377401a;
        v vVar4 = (v) w2Var.f377644a.invoke(obj);
        int iB = vVar4.b();
        boolean z16 = false;
        for (int i16 = 0; i16 < iB; i16++) {
            if (vVar4.a(i16) < vVar2.a(i16) || vVar4.a(i16) > vVar3.a(i16)) {
                vVar4.e(i16, ji5.p.e(vVar4.a(i16), vVar2.a(i16), vVar3.a(i16)));
                z16 = true;
            }
        }
        return z16 ? w2Var.f377645b.invoke(vVar4) : obj;
    }

    public static Object b(d dVar, Object obj, o oVar, Object obj2, di5.l lVar, Continuation continuation, int i16, Object obj3) {
        o animationSpec = (i16 & 2) != 0 ? dVar.f377407g : oVar;
        Object objInvoke = (i16 & 4) != 0 ? ((w2) dVar.f377401a).f377645b.invoke(dVar.f377403c.f377583f) : obj2;
        di5.l lVar2 = (i16 & 8) != 0 ? null : lVar;
        Object objC = dVar.c();
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        v2 typeConverter = dVar.f377401a;
        kotlin.jvm.internal.o.g(typeConverter, "typeConverter");
        b bVar = new b(dVar, objInvoke, new z1(animationSpec, typeConverter, objC, obj, (v) ((w2) typeConverter).f377644a.invoke(objInvoke)), dVar.f377403c.f377584g, lVar2, null);
        e1 e1Var = e1.Default;
        h1 h1Var = dVar.f377406f;
        h1Var.getClass();
        return kotlinx.coroutines.y0.f(new g1(e1Var, h1Var, bVar, null), continuation);
    }

    public final Object c() {
        return this.f377403c.getValue();
    }

    public final Object d(Object obj, Continuation continuation) {
        c cVar = new c(this, obj, null);
        e1 e1Var = e1.Default;
        h1 h1Var = this.f377406f;
        h1Var.getClass();
        Object objF = kotlinx.coroutines.y0.f(new g1(e1Var, h1Var, cVar, null), continuation);
        return objF == uh5.a.f373049d ? objF : oh5.f0.f319900a;
    }

    public /* synthetic */ d(Object obj, v2 v2Var, Object obj2, int i16, kotlin.jvm.internal.i iVar) {
        this(obj, v2Var, (i16 & 4) != 0 ? null : obj2);
    }
}
