package mh0;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f304920a;

    /* renamed from: b, reason: collision with root package name */
    public int f304921b;

    /* renamed from: c, reason: collision with root package name */
    public int f304922c;

    /* renamed from: d, reason: collision with root package name */
    public int f304923d;

    /* renamed from: e, reason: collision with root package name */
    public String f304924e;

    public a(int i16, int i17, int i18, int i19, String enterpriseFather) {
        o.g(enterpriseFather, "enterpriseFather");
        this.f304920a = i16;
        this.f304921b = i17;
        this.f304922c = i18;
        this.f304923d = i19;
        this.f304924e = enterpriseFather;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f304920a == aVar.f304920a && this.f304921b == aVar.f304921b && this.f304922c == aVar.f304922c && this.f304923d == aVar.f304923d && o.b(this.f304924e, aVar.f304924e);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f304920a) * 31) + Integer.hashCode(this.f304921b)) * 31) + Integer.hashCode(this.f304922c)) * 31) + Integer.hashCode(this.f304923d)) * 31) + this.f304924e.hashCode();
    }

    public String toString() {
        return "LightPushContactData(verifyFlag=" + this.f304920a + ", type=" + this.f304921b + ", bizType=" + this.f304922c + ", chatroomNotify=" + this.f304923d + ", enterpriseFather=" + this.f304924e + ')';
    }
}
