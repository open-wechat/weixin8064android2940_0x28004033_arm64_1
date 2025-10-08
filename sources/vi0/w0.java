package vi0;

import java.util.List;

/* loaded from: classes3.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f382101a;

    /* renamed from: b, reason: collision with root package name */
    public final String f382102b;

    /* renamed from: c, reason: collision with root package name */
    public final int f382103c;

    /* renamed from: d, reason: collision with root package name */
    public final int f382104d;

    /* renamed from: e, reason: collision with root package name */
    public final String f382105e;

    /* renamed from: f, reason: collision with root package name */
    public final String f382106f;

    /* renamed from: g, reason: collision with root package name */
    public final String f382107g;

    /* renamed from: h, reason: collision with root package name */
    public final int f382108h;

    /* renamed from: i, reason: collision with root package name */
    public final int f382109i;

    /* renamed from: j, reason: collision with root package name */
    public final List f382110j;

    public w0(String makeupId, String title, int i16, int i17, String badgeId, String makeupPath, String filterPath, int i18, int i19, List subs) {
        kotlin.jvm.internal.o.g(makeupId, "makeupId");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(badgeId, "badgeId");
        kotlin.jvm.internal.o.g(makeupPath, "makeupPath");
        kotlin.jvm.internal.o.g(filterPath, "filterPath");
        kotlin.jvm.internal.o.g(subs, "subs");
        this.f382101a = makeupId;
        this.f382102b = title;
        this.f382103c = i16;
        this.f382104d = i17;
        this.f382105e = badgeId;
        this.f382106f = makeupPath;
        this.f382107g = filterPath;
        this.f382108h = i18;
        this.f382109i = i19;
        this.f382110j = subs;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return kotlin.jvm.internal.o.b(this.f382101a, w0Var.f382101a) && kotlin.jvm.internal.o.b(this.f382102b, w0Var.f382102b) && this.f382103c == w0Var.f382103c && this.f382104d == w0Var.f382104d && kotlin.jvm.internal.o.b(this.f382105e, w0Var.f382105e) && kotlin.jvm.internal.o.b(this.f382106f, w0Var.f382106f) && kotlin.jvm.internal.o.b(this.f382107g, w0Var.f382107g) && this.f382108h == w0Var.f382108h && this.f382109i == w0Var.f382109i && kotlin.jvm.internal.o.b(this.f382110j, w0Var.f382110j);
    }

    public int hashCode() {
        return (((((((((((((((((this.f382101a.hashCode() * 31) + this.f382102b.hashCode()) * 31) + Integer.hashCode(this.f382103c)) * 31) + Integer.hashCode(this.f382104d)) * 31) + this.f382105e.hashCode()) * 31) + this.f382106f.hashCode()) * 31) + this.f382107g.hashCode()) * 31) + Integer.hashCode(this.f382108h)) * 31) + Integer.hashCode(this.f382109i)) * 31) + this.f382110j.hashCode();
    }

    public String toString() {
        return "MakeupInfo(makeupId=" + this.f382101a + ", title=" + this.f382102b + ", bgRes=" + this.f382103c + ", order=" + this.f382104d + ", badgeId=" + this.f382105e + ", makeupPath=" + this.f382106f + ", filterPath=" + this.f382107g + ", defaultMakeupValue=" + this.f382108h + ", defaultFilterValue=" + this.f382109i + ", subs=" + this.f382110j + ')';
    }
}
