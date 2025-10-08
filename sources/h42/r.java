package h42;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class r extends a {

    /* renamed from: d, reason: collision with root package name */
    public final int f258961d;

    /* renamed from: e, reason: collision with root package name */
    public BaseFinderFeed f258962e;

    /* renamed from: f, reason: collision with root package name */
    public long f258963f = -1;

    /* renamed from: g, reason: collision with root package name */
    public long f258964g = -1;

    public r(int i16) {
        this.f258961d = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r) && this.f258961d == ((r) obj).f258961d;
    }

    public int hashCode() {
        return Integer.hashCode(this.f258961d);
    }

    public String toString() {
        return "HorizontalVideoEvent(actionType=" + this.f258961d + ')';
    }
}
