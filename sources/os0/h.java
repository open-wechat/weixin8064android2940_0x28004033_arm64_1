package os0;

import java.util.List;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f321880a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f321881b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f321882c;

    /* renamed from: d, reason: collision with root package name */
    public final int f321883d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f321884e;

    /* renamed from: f, reason: collision with root package name */
    public final List f321885f;

    /* renamed from: g, reason: collision with root package name */
    public final int f321886g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f321887h;

    /* renamed from: i, reason: collision with root package name */
    public final List f321888i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f321889j;

    public h(String scene, boolean z16, boolean z17, int i16, boolean z18, List defaultTemplateIDs, int i17, boolean z19, List list, boolean z26) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(defaultTemplateIDs, "defaultTemplateIDs");
        this.f321880a = scene;
        this.f321881b = z16;
        this.f321882c = z17;
        this.f321883d = i16;
        this.f321884e = z18;
        this.f321885f = defaultTemplateIDs;
        this.f321886g = i17;
        this.f321887h = z19;
        this.f321888i = list;
        this.f321889j = z26;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f321880a, hVar.f321880a) && this.f321881b == hVar.f321881b && this.f321882c == hVar.f321882c && this.f321883d == hVar.f321883d && this.f321884e == hVar.f321884e && kotlin.jvm.internal.o.b(this.f321885f, hVar.f321885f) && this.f321886g == hVar.f321886g && this.f321887h == hVar.f321887h && kotlin.jvm.internal.o.b(this.f321888i, hVar.f321888i) && this.f321889j == hVar.f321889j;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.f321880a.hashCode() * 31) + Boolean.hashCode(this.f321881b)) * 31) + Boolean.hashCode(this.f321882c)) * 31) + Integer.hashCode(this.f321883d)) * 31) + Boolean.hashCode(this.f321884e)) * 31) + this.f321885f.hashCode()) * 31) + Integer.hashCode(this.f321886g)) * 31) + Boolean.hashCode(this.f321887h)) * 31;
        List list = this.f321888i;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Boolean.hashCode(this.f321889j);
    }

    public String toString() {
        return "MaasMovieSessionInitialParams(scene=" + this.f321880a + ", musicMuted=" + this.f321881b + ", originMuted=" + this.f321882c + ", maxDurationInSeconds=" + this.f321883d + ", shouldRetainOriginalMediaDuration=" + this.f321884e + ", defaultTemplateIDs=" + this.f321885f + ", retainOriginalMediaDurationThresholdInSeconds=" + this.f321886g + ", shouldAutoRecommendBGM=" + this.f321887h + ", initialTmplList=" + this.f321888i + ", shouldAutoRecommendBGMForAutoRecommendTemplate=" + this.f321889j + ')';
    }
}
