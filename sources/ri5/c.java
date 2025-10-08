package ri5;

import dk5.r;
import dk5.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jk5.c0;
import kk5.c2;
import kk5.d3;
import oh5.f0;
import ph5.d0;
import ph5.n0;
import ph5.p0;
import ph5.x0;
import qi5.x;
import ti5.d1;
import ti5.g0;
import ti5.j2;
import ti5.t0;
import ti5.x1;
import wi5.p1;

/* loaded from: classes14.dex */
public final class c extends wi5.e {

    /* renamed from: r, reason: collision with root package name */
    public static final sj5.b f346416r = new sj5.b(x.f337566k, sj5.g.k("Function"));

    /* renamed from: s, reason: collision with root package name */
    public static final sj5.b f346417s = new sj5.b(x.f337564i, sj5.g.k("KFunction"));

    /* renamed from: h, reason: collision with root package name */
    public final c0 f346418h;

    /* renamed from: i, reason: collision with root package name */
    public final d1 f346419i;

    /* renamed from: m, reason: collision with root package name */
    public final m f346420m;

    /* renamed from: n, reason: collision with root package name */
    public final int f346421n;

    /* renamed from: o, reason: collision with root package name */
    public final b f346422o;

    /* renamed from: p, reason: collision with root package name */
    public final f f346423p;

    /* renamed from: q, reason: collision with root package name */
    public final List f346424q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(c0 storageManager, d1 containingDeclaration, m functionTypeKind, int i16) {
        ui5.k kVar;
        super(storageManager, functionTypeKind.a(i16));
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.o.g(functionTypeKind, "functionTypeKind");
        this.f346418h = storageManager;
        this.f346419i = containingDeclaration;
        this.f346420m = functionTypeKind;
        this.f346421n = i16;
        this.f346422o = new b(this);
        this.f346423p = new f(storageManager, this);
        ArrayList arrayList = new ArrayList();
        ji5.k kVar2 = new ji5.k(1, i16);
        ArrayList arrayList2 = new ArrayList(d0.q(kVar2, 10));
        x0 it = kVar2.iterator();
        while (true) {
            boolean z16 = ((ji5.j) it).f280347f;
            kVar = ui5.i.f373303a;
            if (!z16) {
                break;
            }
            int iB = it.b();
            arrayList.add(p1.x0(this, kVar, false, d3.f291135g, sj5.g.k("P" + iB), arrayList.size(), this.f346418h));
            arrayList2.add(f0.f319900a);
        }
        arrayList.add(p1.x0(this, kVar, false, d3.f291136h, sj5.g.k("R"), arrayList.size(), this.f346418h));
        this.f346424q = n0.Q0(arrayList);
        d dVar = e.f346425d;
        m functionTypeKind2 = this.f346420m;
        dVar.getClass();
        kotlin.jvm.internal.o.g(functionTypeKind2, "functionTypeKind");
        if (kotlin.jvm.internal.o.b(functionTypeKind2, i.f346427c) || kotlin.jvm.internal.o.b(functionTypeKind2, l.f346430c) || kotlin.jvm.internal.o.b(functionTypeKind2, j.f346428c)) {
            return;
        }
        kotlin.jvm.internal.o.b(functionTypeKind2, k.f346429c);
    }

    @Override // wi5.s0
    public s N(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f346423p;
    }

    @Override // ti5.g
    public /* bridge */ /* synthetic */ Collection P() {
        return p0.f327427d;
    }

    @Override // ti5.g
    public /* bridge */ /* synthetic */ Collection R() {
        return p0.f327427d;
    }

    @Override // ti5.g
    public j2 b0() {
        return null;
    }

    @Override // ti5.r0
    public boolean d0() {
        return false;
    }

    @Override // ti5.m
    public ti5.m e() {
        return this.f346419i;
    }

    @Override // ti5.g, ti5.r0
    public t0 f() {
        return t0.f364912h;
    }

    @Override // ti5.g
    public boolean f0() {
        return false;
    }

    @Override // ti5.j
    public c2 g() {
        return this.f346422o;
    }

    @Override // ti5.g
    public boolean g0() {
        return false;
    }

    @Override // ui5.a
    public ui5.k getAnnotations() {
        int i16 = ui5.k.Z0;
        return ui5.i.f373303a;
    }

    @Override // ti5.p
    public x1 getSource() {
        return x1.f364928a;
    }

    @Override // ti5.g, ti5.q, ti5.r0
    public g0 getVisibility() {
        g0 PUBLIC = ti5.f0.f364869e;
        kotlin.jvm.internal.o.f(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // ti5.r0
    public boolean isExternal() {
        return false;
    }

    @Override // ti5.g
    public boolean isInline() {
        return false;
    }

    @Override // ti5.g
    public ti5.h j() {
        return ti5.h.f364885e;
    }

    @Override // ti5.g
    public boolean j0() {
        return false;
    }

    @Override // ti5.r0
    public boolean k0() {
        return false;
    }

    @Override // ti5.g, ti5.k
    public List l() {
        return this.f346424q;
    }

    @Override // ti5.g
    public /* bridge */ /* synthetic */ s m0() {
        return r.f212256b;
    }

    @Override // ti5.k
    public boolean q() {
        return false;
    }

    @Override // ti5.g
    public /* bridge */ /* synthetic */ ti5.f t() {
        return null;
    }

    @Override // ti5.g
    public boolean t0() {
        return false;
    }

    public String toString() {
        String strH = getName().h();
        kotlin.jvm.internal.o.f(strH, "asString(...)");
        return strH;
    }
}
