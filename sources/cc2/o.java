package cc2;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class o extends dc2.g {

    /* renamed from: h */
    public final int f22472h;

    /* renamed from: i */
    public final String f22473i;

    /* renamed from: j */
    public final oh5.g f22474j;

    /* renamed from: k */
    public final int f22475k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p8 helper, int i16, int i17, int i18) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22472h = i18;
        this.f22473i = "";
        this.f22474j = oh5.h.a(new n(helper));
        this.f22475k = i17;
    }

    @Override // dc2.e
    public String g() {
        return this.f22473i;
    }

    @Override // dc2.e
    public boolean l() {
        Object next;
        e72.r rVar = (e72.r) ((oh5.n) this.f22474j).getValue();
        if (rVar == null) {
            return false;
        }
        Iterator it = rVar.f219547q.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((e72.h) next).type() == this.f22472h) {
                break;
            }
        }
        return next != null;
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) {
        Object next;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        e72.r rVar = (e72.r) ((oh5.n) this.f22474j).getValue();
        if (rVar != null) {
            Iterator it = rVar.f219547q.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((e72.h) next).type() == this.f22472h) {
                        break;
                    }
                }
            }
            e72.j jVar = next instanceof e72.j ? (e72.j) next : null;
            oh5.l lVarD = jVar != null ? jVar.d() : null;
            if (lVarD != null) {
                o(menu, this.f22475k, ((Number) lVarD.f319908e).intValue(), ((Number) lVarD.f319907d).intValue());
            }
        }
    }

    @Override // dc2.g
    public int u() {
        return this.f22475k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object] */
    @Override // dc2.g
    public void x(p8 p8Var) {
        e72.j next;
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        e72.r rVar = (e72.r) ((oh5.n) this.f22474j).getValue();
        if (rVar != null) {
            Iterator it = rVar.f219547q.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = 0;
                    break;
                } else {
                    next = it.next();
                    if (((e72.h) next).type() == this.f22472h) {
                        break;
                    }
                }
            }
            e72.j jVar = next instanceof e72.j ? next : null;
            if (jVar != null) {
                jVar.f(0);
            }
        }
    }
}
