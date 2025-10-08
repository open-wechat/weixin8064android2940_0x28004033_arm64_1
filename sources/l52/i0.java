package l52;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final BaseFinderFeed f295908a;

    /* renamed from: b, reason: collision with root package name */
    public long f295909b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f295910c;

    public i0(BaseFinderFeed feed, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        this.f295908a = feed;
        this.f295909b = j16;
        this.f295910c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return kotlin.jvm.internal.o.b(this.f295908a, i0Var.f295908a) && this.f295909b == i0Var.f295909b && this.f295910c == i0Var.f295910c;
    }

    public int hashCode() {
        return (((this.f295908a.hashCode() * 31) + Long.hashCode(this.f295909b)) * 31) + Boolean.hashCode(this.f295910c);
    }

    public String toString() {
        return "CurFeedInfo(feed=" + this.f295908a + ", progress=" + this.f295909b + ", hasUpdateRecoverData=" + this.f295910c + ')';
    }
}
