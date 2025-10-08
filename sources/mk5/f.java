package mk5;

import java.util.Collection;
import java.util.List;
import ph5.p0;
import ti5.k1;
import ti5.o;
import ti5.u0;
import ti5.v0;

/* loaded from: classes14.dex */
public final class f implements v0 {

    /* renamed from: d, reason: collision with root package name */
    public static final f f305700d = new f();

    /* renamed from: e, reason: collision with root package name */
    public static final sj5.g f305701e;

    /* renamed from: f, reason: collision with root package name */
    public static final List f305702f;

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f305703g;

    static {
        b[] bVarArr = b.f305697d;
        f305701e = sj5.g.m("<Error module>");
        f305702f = p0.f327427d;
        f305703g = oh5.h.a(e.f305699d);
    }

    @Override // ti5.m
    public Object D(o visitor, Object obj) {
        kotlin.jvm.internal.o.g(visitor, "visitor");
        return null;
    }

    @Override // ti5.v0
    public List J() {
        return f305702f;
    }

    @Override // ti5.v0
    public k1 T(sj5.c fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        throw new IllegalStateException("Should not be called!");
    }

    @Override // ti5.m
    public ti5.m a() {
        return this;
    }

    @Override // ti5.v0
    public boolean c0(v0 targetModule) {
        kotlin.jvm.internal.o.g(targetModule, "targetModule");
        return false;
    }

    @Override // ti5.m
    public ti5.m e() {
        return null;
    }

    @Override // ui5.a
    public ui5.k getAnnotations() {
        int i16 = ui5.k.Z0;
        return ui5.i.f373303a;
    }

    @Override // ti5.x0
    public sj5.g getName() {
        return f305701e;
    }

    @Override // ti5.v0
    public qi5.o h() {
        return (qi5.o) ((oh5.n) f305703g).getValue();
    }

    @Override // ti5.v0
    public Collection m(sj5.c fqName, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        return p0.f327427d;
    }

    @Override // ti5.v0
    public Object o(u0 capability) {
        kotlin.jvm.internal.o.g(capability, "capability");
        return null;
    }
}
