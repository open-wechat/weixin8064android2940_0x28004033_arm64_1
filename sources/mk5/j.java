package mk5;

import dk5.s;
import java.util.Arrays;
import java.util.List;
import kk5.c2;
import kk5.c3;
import kk5.o0;
import kk5.r1;
import kk5.z0;
import kotlin.jvm.internal.o;

/* loaded from: classes14.dex */
public final class j extends z0 {

    /* renamed from: e, reason: collision with root package name */
    public final c2 f305713e;

    /* renamed from: f, reason: collision with root package name */
    public final s f305714f;

    /* renamed from: g, reason: collision with root package name */
    public final l f305715g;

    /* renamed from: h, reason: collision with root package name */
    public final List f305716h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f305717i;

    /* renamed from: m, reason: collision with root package name */
    public final String[] f305718m;

    /* renamed from: n, reason: collision with root package name */
    public final String f305719n;

    public j(c2 constructor, s memberScope, l kind, List arguments, boolean z16, String... formatParams) {
        o.g(constructor, "constructor");
        o.g(memberScope, "memberScope");
        o.g(kind, "kind");
        o.g(arguments, "arguments");
        o.g(formatParams, "formatParams");
        this.f305713e = constructor;
        this.f305714f = memberScope;
        this.f305715g = kind;
        this.f305716h = arguments;
        this.f305717i = z16;
        this.f305718m = formatParams;
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(kind.f305742d, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        o.f(str, "format(...)");
        this.f305719n = str;
    }

    @Override // kk5.c3
    /* renamed from: B0 */
    public c3 y0(lk5.l kotlinTypeRefiner) {
        o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // kk5.z0, kk5.c3
    public c3 C0(r1 newAttributes) {
        o.g(newAttributes, "newAttributes");
        return this;
    }

    @Override // kk5.z0
    /* renamed from: D0 */
    public z0 A0(boolean z16) {
        c2 c2Var = this.f305713e;
        s sVar = this.f305714f;
        l lVar = this.f305715g;
        List list = this.f305716h;
        String[] strArr = this.f305718m;
        return new j(c2Var, sVar, lVar, list, z16, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // kk5.z0
    /* renamed from: E0 */
    public z0 C0(r1 newAttributes) {
        o.g(newAttributes, "newAttributes");
        return this;
    }

    @Override // kk5.o0
    public s U() {
        return this.f305714f;
    }

    @Override // kk5.o0
    public List u0() {
        return this.f305716h;
    }

    @Override // kk5.o0
    public r1 v0() {
        r1.f291205e.getClass();
        return r1.f291206f;
    }

    @Override // kk5.o0
    public c2 w0() {
        return this.f305713e;
    }

    @Override // kk5.o0
    public boolean x0() {
        return this.f305717i;
    }

    @Override // kk5.o0
    public o0 y0(lk5.l kotlinTypeRefiner) {
        o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }
}
