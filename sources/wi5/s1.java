package wi5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kk5.v2;
import ti5.l2;
import ti5.x1;

/* loaded from: classes14.dex */
public class s1 extends t1 implements l2 {

    /* renamed from: i */
    public final int f392417i;

    /* renamed from: m */
    public final boolean f392418m;

    /* renamed from: n */
    public final boolean f392419n;

    /* renamed from: o */
    public final boolean f392420o;

    /* renamed from: p */
    public final kk5.o0 f392421p;

    /* renamed from: q */
    public final l2 f392422q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(ti5.b containingDeclaration, l2 l2Var, int i16, ui5.k annotations, sj5.g name, kk5.o0 outType, boolean z16, boolean z17, boolean z18, kk5.o0 o0Var, x1 source) {
        super(containingDeclaration, annotations, name, outType, source);
        kotlin.jvm.internal.o.g(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.o.g(annotations, "annotations");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(outType, "outType");
        kotlin.jvm.internal.o.g(source, "source");
        this.f392417i = i16;
        this.f392418m = z16;
        this.f392419n = z17;
        this.f392420o = z18;
        this.f392421p = o0Var;
        this.f392422q = l2Var == null ? this : l2Var;
    }

    @Override // ti5.m
    public Object D(ti5.o visitor, Object obj) {
        kotlin.jvm.internal.o.g(visitor, "visitor");
        return visitor.l(this, obj);
    }

    public l2 Q(ti5.b newOwner, sj5.g newName, int i16) {
        kotlin.jvm.internal.o.g(newOwner, "newOwner");
        kotlin.jvm.internal.o.g(newName, "newName");
        ui5.k annotations = getAnnotations();
        kotlin.jvm.internal.o.f(annotations, "<get-annotations>(...)");
        kk5.o0 type = getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        return new s1(newOwner, null, i16, annotations, newName, type, s0(), this.f392419n, this.f392420o, this.f392421p, x1.f364928a);
    }

    @Override // ti5.a2
    public ti5.n d(v2 substitutor) {
        kotlin.jvm.internal.o.g(substitutor, "substitutor");
        if (substitutor.h()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // ti5.q, ti5.r0
    public ti5.g0 getVisibility() {
        ti5.g0 LOCAL = ti5.f0.f364870f;
        kotlin.jvm.internal.o.f(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // ti5.b
    public Collection i() {
        Collection collectionI = e().i();
        kotlin.jvm.internal.o.f(collectionI, "getOverriddenDescriptors(...)");
        Collection collection = collectionI;
        ArrayList arrayList = new ArrayList(ph5.d0.q(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((l2) ((ti5.b) it.next()).V().get(this.f392417i));
        }
        return arrayList;
    }

    @Override // ti5.m2
    public /* bridge */ /* synthetic */ yj5.g n0() {
        return null;
    }

    public boolean s0() {
        if (!this.f392418m) {
            return false;
        }
        ti5.c cVarJ = ((ti5.d) e()).j();
        cVarJ.getClass();
        return cVarJ != ti5.c.FAKE_OVERRIDE;
    }

    @Override // wi5.w, ti5.m
    /* renamed from: u0 */
    public ti5.b e() {
        ti5.m mVarE = super.e();
        kotlin.jvm.internal.o.e(mVarE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (ti5.b) mVarE;
    }

    @Override // wi5.w
    /* renamed from: v0 */
    public l2 a() {
        l2 l2Var = this.f392422q;
        return l2Var == this ? this : ((s1) l2Var).a();
    }

    @Override // ti5.m2
    public boolean x() {
        return false;
    }
}
