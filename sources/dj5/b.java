package dj5;

import gk5.c0;
import java.util.Collection;
import java.util.Set;
import wj5.x;

/* loaded from: classes14.dex */
public final class b extends wj5.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f212040a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Set f212041b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f212042c;

    public b(c0 c0Var, Set set, boolean z16) {
        this.f212040a = c0Var;
        this.f212041b = set;
        this.f212042c = z16;
    }

    public static /* synthetic */ void d(int i16) {
        Object[] objArr = new Object[3];
        if (i16 == 1) {
            objArr[0] = "fromSuper";
        } else if (i16 == 2) {
            objArr[0] = "fromCurrent";
        } else if (i16 == 3) {
            objArr[0] = "member";
        } else if (i16 != 4) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "overridden";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        if (i16 == 1 || i16 == 2) {
            objArr[2] = "conflict";
        } else if (i16 == 3 || i16 == 4) {
            objArr[2] = "setOverriddenDescriptors";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // wj5.p
    public void a(ti5.d dVar) {
        if (dVar == null) {
            d(0);
            throw null;
        }
        x.r(dVar, new a(this));
        this.f212041b.add(dVar);
    }

    @Override // wj5.p
    public void b(ti5.d dVar, Collection collection) {
        if (dVar == null) {
            d(3);
            throw null;
        }
        if (collection == null) {
            d(4);
            throw null;
        }
        if (!this.f212042c || dVar.j() == ti5.c.FAKE_OVERRIDE) {
            super.b(dVar, collection);
        }
    }

    @Override // wj5.o
    public void c(ti5.d dVar, ti5.d dVar2) {
        if (dVar == null) {
            d(1);
            throw null;
        }
        if (dVar2 != null) {
            return;
        }
        d(2);
        throw null;
    }
}
