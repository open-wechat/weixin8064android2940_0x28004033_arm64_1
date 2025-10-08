package ap0;

import com.tencent.maas.moviecomposing.segments.Segment;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Segment f8446a;

    /* renamed from: b, reason: collision with root package name */
    public final a f8447b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8448c;

    /* renamed from: d, reason: collision with root package name */
    public final j f8449d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f8450e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8451f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f8452g;

    public h(Segment segment, a timbrePanelCallback, String panelTitle, j panelType, boolean z16, boolean z17, boolean z18) {
        kotlin.jvm.internal.o.g(segment, "segment");
        kotlin.jvm.internal.o.g(timbrePanelCallback, "timbrePanelCallback");
        kotlin.jvm.internal.o.g(panelTitle, "panelTitle");
        kotlin.jvm.internal.o.g(panelType, "panelType");
        this.f8446a = segment;
        this.f8447b = timbrePanelCallback;
        this.f8448c = panelTitle;
        this.f8449d = panelType;
        this.f8450e = z16;
        this.f8451f = z17;
        this.f8452g = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f8446a, hVar.f8446a) && kotlin.jvm.internal.o.b(this.f8447b, hVar.f8447b) && kotlin.jvm.internal.o.b(this.f8448c, hVar.f8448c) && this.f8449d == hVar.f8449d && this.f8450e == hVar.f8450e && this.f8451f == hVar.f8451f && this.f8452g == hVar.f8452g;
    }

    public int hashCode() {
        return (((((((((((this.f8446a.hashCode() * 31) + this.f8447b.hashCode()) * 31) + this.f8448c.hashCode()) * 31) + this.f8449d.hashCode()) * 31) + Boolean.hashCode(this.f8450e)) * 31) + Boolean.hashCode(this.f8451f)) * 31) + Boolean.hashCode(this.f8452g);
    }

    public String toString() {
        return "Args(segment=" + this.f8446a + ", timbrePanelCallback=" + this.f8447b + ", panelTitle=" + this.f8448c + ", panelType=" + this.f8449d + ", isAutoApply=" + this.f8450e + ", isAllowApplyInLoading=" + this.f8451f + ", isAllowClose=" + this.f8452g + ')';
    }
}
