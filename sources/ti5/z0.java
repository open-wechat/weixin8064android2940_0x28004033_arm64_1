package ti5;

import androidx.exifinterface.media.ExifInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kk5.d3;

/* loaded from: classes14.dex */
public final class z0 extends wi5.s {

    /* renamed from: n, reason: collision with root package name */
    public final boolean f364934n;

    /* renamed from: o, reason: collision with root package name */
    public final List f364935o;

    /* renamed from: p, reason: collision with root package name */
    public final kk5.q f364936p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(jk5.c0 storageManager, m container, sj5.g name, boolean z16, int i16) {
        super(storageManager, container, name, x1.f364928a, false);
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(name, "name");
        this.f364934n = z16;
        ji5.k kVarL = ji5.p.l(0, i16);
        ArrayList arrayList = new ArrayList(ph5.d0.q(kVarL, 10));
        Iterator it = kVarL.iterator();
        while (it.hasNext()) {
            int iB = ((ph5.x0) it).b();
            int i17 = ui5.k.Z0;
            arrayList.add(wi5.p1.x0(this, ui5.i.f373303a, false, d3.f291134f, sj5.g.k(ExifInterface.GPS_DIRECTION_TRUE + iB), iB, storageManager));
        }
        this.f364935o = arrayList;
        this.f364936p = new kk5.q(this, i2.b(this), ph5.o1.a(ak5.f.j(this).h().f()), storageManager);
    }

    @Override // wi5.s0
    public dk5.s N(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return dk5.r.f212256b;
    }

    @Override // ti5.g
    public Collection P() {
        return ph5.r0.f327433d;
    }

    @Override // ti5.g
    public Collection R() {
        return ph5.p0.f327427d;
    }

    @Override // ti5.g
    public j2 b0() {
        return null;
    }

    @Override // ti5.r0
    public boolean d0() {
        return false;
    }

    @Override // ti5.g, ti5.r0
    public t0 f() {
        return t0.f364909e;
    }

    @Override // ti5.g
    public boolean f0() {
        return false;
    }

    @Override // ti5.j
    public kk5.c2 g() {
        return this.f364936p;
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

    @Override // ti5.g, ti5.q, ti5.r0
    public g0 getVisibility() {
        g0 PUBLIC = f0.f364869e;
        kotlin.jvm.internal.o.f(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // wi5.s, ti5.r0
    public boolean isExternal() {
        return false;
    }

    @Override // ti5.g
    public boolean isInline() {
        return false;
    }

    @Override // ti5.g
    public h j() {
        return h.f364884d;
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
        return this.f364935o;
    }

    @Override // ti5.g
    public /* bridge */ /* synthetic */ dk5.s m0() {
        return dk5.r.f212256b;
    }

    @Override // ti5.k
    public boolean q() {
        return this.f364934n;
    }

    @Override // ti5.g
    public f t() {
        return null;
    }

    @Override // ti5.g
    public boolean t0() {
        return false;
    }

    public String toString() {
        return "class " + getName() + " (not found)";
    }
}
