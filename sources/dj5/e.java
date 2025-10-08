package dj5;

import java.util.Map;
import jk5.b0;
import jk5.x;
import ki5.v;
import kk5.o0;
import kk5.z0;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.i0;
import ph5.n0;
import ph5.q0;
import ti5.x1;

/* loaded from: classes14.dex */
public class e implements ui5.c, ej5.j {

    /* renamed from: e */
    public static final /* synthetic */ v[] f212045e = {i0.e(new a0(i0.a(e.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"))};

    /* renamed from: a */
    public final sj5.c f212046a;

    /* renamed from: b */
    public final x1 f212047b;

    /* renamed from: c */
    public final x f212048c;

    /* renamed from: d */
    public final jj5.b f212049d;

    public e(fj5.l c16, jj5.a aVar, sj5.c fqName) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(fqName, "fqName");
        this.f212046a = fqName;
        fj5.d dVar = c16.f229900a;
        this.f212047b = aVar != null ? ((yi5.m) dVar.f229875j).a(aVar) : x1.f364928a;
        this.f212048c = ((jk5.u) dVar.f229866a).b(new d(c16, this));
        this.f212049d = aVar != null ? (jj5.b) n0.W(((zi5.j) aVar).c()) : null;
    }

    @Override // ui5.c
    public sj5.c a() {
        return this.f212046a;
    }

    @Override // ej5.j
    public boolean b() {
        return false;
    }

    @Override // ui5.c
    public Map c() {
        return q0.f327432d;
    }

    @Override // ui5.c
    public x1 getSource() {
        return this.f212047b;
    }

    @Override // ui5.c
    public o0 getType() {
        return (z0) b0.a(this.f212048c, this, f212045e[0]);
    }
}
