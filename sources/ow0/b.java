package ow0;

import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f322708a;

    /* renamed from: b, reason: collision with root package name */
    public final String f322709b;

    /* renamed from: c, reason: collision with root package name */
    public final int f322710c;

    /* renamed from: d, reason: collision with root package name */
    public final int f322711d;

    /* renamed from: e, reason: collision with root package name */
    public mw0.g f322712e;

    public b(String bizUsername, String templateId, int i16, int i17) {
        o.g(bizUsername, "bizUsername");
        o.g(templateId, "templateId");
        this.f322708a = bizUsername;
        this.f322709b = templateId;
        this.f322710c = i16;
        this.f322711d = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f322708a, bVar.f322708a) && o.b(this.f322709b, bVar.f322709b) && this.f322710c == bVar.f322710c && this.f322711d == bVar.f322711d;
    }

    public int hashCode() {
        return (((((this.f322708a.hashCode() * 31) + this.f322709b.hashCode()) * 31) + Integer.hashCode(this.f322710c)) * 31) + Integer.hashCode(this.f322711d);
    }

    public String toString() {
        return "UpdateSubscribeStatusTask(bizUsername=" + this.f322708a + ", templateId=" + this.f322709b + ", uiStatus=" + this.f322710c + ", businessType=" + this.f322711d + ')';
    }
}
