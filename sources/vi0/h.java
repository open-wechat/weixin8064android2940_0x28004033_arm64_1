package vi0;

import java.util.List;

/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f381990a;

    /* renamed from: b, reason: collision with root package name */
    public final String f381991b;

    /* renamed from: c, reason: collision with root package name */
    public final int f381992c;

    /* renamed from: d, reason: collision with root package name */
    public final int f381993d;

    /* renamed from: e, reason: collision with root package name */
    public final String f381994e;

    /* renamed from: f, reason: collision with root package name */
    public final List f381995f;

    /* renamed from: g, reason: collision with root package name */
    public final List f381996g;

    /* renamed from: h, reason: collision with root package name */
    public final List f381997h;

    public h(String id6, String displayName, int i16, int i17, String resourcePath, List optionGroups, List options, List exclusiveGroups) {
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(displayName, "displayName");
        kotlin.jvm.internal.o.g(resourcePath, "resourcePath");
        kotlin.jvm.internal.o.g(optionGroups, "optionGroups");
        kotlin.jvm.internal.o.g(options, "options");
        kotlin.jvm.internal.o.g(exclusiveGroups, "exclusiveGroups");
        this.f381990a = id6;
        this.f381991b = displayName;
        this.f381992c = i16;
        this.f381993d = i17;
        this.f381994e = resourcePath;
        this.f381995f = optionGroups;
        this.f381996g = options;
        this.f381997h = exclusiveGroups;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f381990a, hVar.f381990a) && kotlin.jvm.internal.o.b(this.f381991b, hVar.f381991b) && this.f381992c == hVar.f381992c && this.f381993d == hVar.f381993d && kotlin.jvm.internal.o.b(this.f381994e, hVar.f381994e) && kotlin.jvm.internal.o.b(this.f381995f, hVar.f381995f) && kotlin.jvm.internal.o.b(this.f381996g, hVar.f381996g) && kotlin.jvm.internal.o.b(this.f381997h, hVar.f381997h);
    }

    public int hashCode() {
        return (((((((((((((this.f381990a.hashCode() * 31) + this.f381991b.hashCode()) * 31) + Integer.hashCode(this.f381992c)) * 31) + Integer.hashCode(this.f381993d)) * 31) + this.f381994e.hashCode()) * 31) + this.f381995f.hashCode()) * 31) + this.f381996g.hashCode()) * 31) + this.f381997h.hashCode();
    }

    public String toString() {
        return "BeautyLevelInfo(id=" + this.f381990a + ", displayName=" + this.f381991b + ", uiBackgroundColor=" + this.f381992c + ", order=" + this.f381993d + ", resourcePath=" + this.f381994e + ", optionGroups=" + this.f381995f + ", options=" + this.f381996g + ", exclusiveGroups=" + this.f381997h + ')';
    }
}
