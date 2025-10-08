package dq0;

import kotlin.jvm.internal.o;
import wq4.m95;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final m95 f215418a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f215419b;

    public a(m95 titleInfo, boolean z16) {
        o.g(titleInfo, "titleInfo");
        this.f215418a = titleInfo;
        this.f215419b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f215418a, aVar.f215418a) && this.f215419b == aVar.f215419b;
    }

    public int hashCode() {
        return (this.f215418a.hashCode() * 31) + Boolean.hashCode(this.f215419b);
    }

    public String toString() {
        return "RecommendTitleItem(titleInfo=" + this.f215418a + ", selected=" + this.f215419b + ')';
    }
}
