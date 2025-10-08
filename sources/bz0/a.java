package bz0;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final d f18679a;

    /* renamed from: b, reason: collision with root package name */
    public final c f18680b;

    public a(d uiConfig, c sourceConfig) {
        o.g(uiConfig, "uiConfig");
        o.g(sourceConfig, "sourceConfig");
        this.f18679a = uiConfig;
        this.f18680b = sourceConfig;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f18679a, aVar.f18679a) && o.b(this.f18680b, aVar.f18680b);
    }

    public int hashCode() {
        return (this.f18679a.hashCode() * 31) + this.f18680b.hashCode();
    }

    public String toString() {
        return "MMLivePhotoPlayerConfig(uiConfig=" + this.f18679a + ", sourceConfig=" + this.f18680b + ')';
    }
}
