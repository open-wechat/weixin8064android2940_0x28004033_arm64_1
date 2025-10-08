package e2;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class o1 extends q1 implements Iterable, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f217913d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217914e;

    /* renamed from: f, reason: collision with root package name */
    public final float f217915f;

    /* renamed from: g, reason: collision with root package name */
    public final float f217916g;

    /* renamed from: h, reason: collision with root package name */
    public final float f217917h;

    /* renamed from: i, reason: collision with root package name */
    public final float f217918i;

    /* renamed from: m, reason: collision with root package name */
    public final float f217919m;

    /* renamed from: n, reason: collision with root package name */
    public final float f217920n;

    /* renamed from: o, reason: collision with root package name */
    public final List f217921o;

    /* renamed from: p, reason: collision with root package name */
    public final List f217922p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(String name, float f16, float f17, float f18, float f19, float f26, float f27, float f28, List clipPathData, List children) {
        super(null);
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(clipPathData, "clipPathData");
        kotlin.jvm.internal.o.g(children, "children");
        this.f217913d = name;
        this.f217914e = f16;
        this.f217915f = f17;
        this.f217916g = f18;
        this.f217917h = f19;
        this.f217918i = f26;
        this.f217919m = f27;
        this.f217920n = f28;
        this.f217921o = clipPathData;
        this.f217922p = children;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        if (!kotlin.jvm.internal.o.b(this.f217913d, o1Var.f217913d)) {
            return false;
        }
        if (!(this.f217914e == o1Var.f217914e)) {
            return false;
        }
        if (!(this.f217915f == o1Var.f217915f)) {
            return false;
        }
        if (!(this.f217916g == o1Var.f217916g)) {
            return false;
        }
        if (!(this.f217917h == o1Var.f217917h)) {
            return false;
        }
        if (!(this.f217918i == o1Var.f217918i)) {
            return false;
        }
        if (this.f217919m == o1Var.f217919m) {
            return ((this.f217920n > o1Var.f217920n ? 1 : (this.f217920n == o1Var.f217920n ? 0 : -1)) == 0) && kotlin.jvm.internal.o.b(this.f217921o, o1Var.f217921o) && kotlin.jvm.internal.o.b(this.f217922p, o1Var.f217922p);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((((((((this.f217913d.hashCode() * 31) + Float.hashCode(this.f217914e)) * 31) + Float.hashCode(this.f217915f)) * 31) + Float.hashCode(this.f217916g)) * 31) + Float.hashCode(this.f217917h)) * 31) + Float.hashCode(this.f217918i)) * 31) + Float.hashCode(this.f217919m)) * 31) + Float.hashCode(this.f217920n)) * 31) + this.f217921o.hashCode()) * 31) + this.f217922p.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new n1(this);
    }
}
