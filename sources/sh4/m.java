package sh4;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f356489a;

    /* renamed from: b, reason: collision with root package name */
    public final int f356490b;

    /* renamed from: c, reason: collision with root package name */
    public final int f356491c;

    /* renamed from: d, reason: collision with root package name */
    public final int f356492d;

    /* renamed from: e, reason: collision with root package name */
    public final int f356493e;

    public m(String content, int i16, int i17, int i18, int i19) {
        o.g(content, "content");
        this.f356489a = content;
        this.f356490b = i16;
        this.f356491c = i17;
        this.f356492d = i18;
        this.f356493e = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return o.b(this.f356489a, mVar.f356489a) && this.f356490b == mVar.f356490b && this.f356491c == mVar.f356491c && this.f356492d == mVar.f356492d && this.f356493e == mVar.f356493e;
    }

    public int hashCode() {
        return (((((((this.f356489a.hashCode() * 31) + Integer.hashCode(this.f356490b)) * 31) + Integer.hashCode(this.f356491c)) * 31) + Integer.hashCode(this.f356492d)) * 31) + Integer.hashCode(this.f356493e);
    }

    public String toString() {
        return "WeTypeEmojiSearchTipsData(content=" + this.f356489a + ", interval=" + this.f356490b + ", maxCount=" + this.f356491c + ", aliveTime=" + this.f356492d + ", exitCondition=" + this.f356493e + ')';
    }
}
