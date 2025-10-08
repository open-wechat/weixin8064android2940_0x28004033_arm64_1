package y42;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final int f429705a;

    /* renamed from: b, reason: collision with root package name */
    public final long f429706b;

    /* renamed from: c, reason: collision with root package name */
    public final int f429707c;

    /* renamed from: d, reason: collision with root package name */
    public final List f429708d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f429709e;

    /* renamed from: f, reason: collision with root package name */
    public final String f429710f;

    /* renamed from: g, reason: collision with root package name */
    public final Set f429711g;

    public t(int i16, long j16, int i17, List list, boolean z16, String bypassData, int i18, kotlin.jvm.internal.i iVar) {
        z16 = (i18 & 16) != 0 ? false : z16;
        bypassData = (i18 & 32) != 0 ? "" : bypassData;
        kotlin.jvm.internal.o.g(list, "list");
        kotlin.jvm.internal.o.g(bypassData, "bypassData");
        this.f429705a = i16;
        this.f429706b = j16;
        this.f429707c = i17;
        this.f429708d = list;
        this.f429709e = z16;
        this.f429710f = bypassData;
        this.f429711g = new LinkedHashSet();
    }

    public boolean equals(Object obj) {
        return (obj instanceof t) && ((t) obj).f429707c == this.f429707c;
    }

    public int hashCode() {
        return this.f429707c;
    }

    public String toString() {
        return "FinderFeedAllJumpInfo(commentScene=" + this.f429705a + ", feedId=" + this.f429706b + ", position=" + this.f429707c + ", list=" + this.f429708d + ", isFromFeed=" + this.f429709e + ", bypassData=" + this.f429710f + ')';
    }
}
