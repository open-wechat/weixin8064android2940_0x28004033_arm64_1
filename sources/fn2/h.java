package fn2;

import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f232104a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f232105b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f232106c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f232107d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f232108e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f232109f;

    public h(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, ArrayList playItemList) {
        kotlin.jvm.internal.o.g(playItemList, "playItemList");
        this.f232104a = z16;
        this.f232105b = z17;
        this.f232106c = z18;
        this.f232107d = z19;
        this.f232108e = z26;
        this.f232109f = playItemList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f232104a == hVar.f232104a && this.f232105b == hVar.f232105b && this.f232106c == hVar.f232106c && this.f232107d == hVar.f232107d && this.f232108e == hVar.f232108e && kotlin.jvm.internal.o.b(this.f232109f, hVar.f232109f);
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.f232104a) * 31) + Boolean.hashCode(this.f232105b)) * 31) + Boolean.hashCode(this.f232106c)) * 31) + Boolean.hashCode(this.f232107d)) * 31) + Boolean.hashCode(this.f232108e)) * 31) + this.f232109f.hashCode();
    }

    public String toString() {
        return "PlaySession(hitPrepare=" + this.f232104a + ", hitStart=" + this.f232105b + ", hitStop=" + this.f232106c + ", allFileDownloadComplete=" + this.f232107d + ", onlyPreRender=" + this.f232108e + ", playItemList=" + this.f232109f + ')';
    }
}
