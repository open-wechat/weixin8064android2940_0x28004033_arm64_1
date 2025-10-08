package k45;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f286290a;

    /* renamed from: b, reason: collision with root package name */
    public final int f286291b;

    /* renamed from: c, reason: collision with root package name */
    public final int f286292c;

    /* renamed from: d, reason: collision with root package name */
    public final int f286293d;

    /* renamed from: e, reason: collision with root package name */
    public final float f286294e;

    public a(CharSequence charSequence, int i16, int i17, int i18, float f16) {
        this.f286290a = charSequence;
        this.f286291b = i16;
        this.f286292c = i17;
        this.f286293d = i18;
        this.f286294e = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f286290a, aVar.f286290a) && this.f286291b == aVar.f286291b && this.f286292c == aVar.f286292c && this.f286293d == aVar.f286293d && Float.compare(this.f286294e, aVar.f286294e) == 0;
    }

    public int hashCode() {
        CharSequence charSequence = this.f286290a;
        return ((((((((charSequence == null ? 0 : charSequence.hashCode()) * 31) + Integer.hashCode(this.f286291b)) * 31) + Integer.hashCode(this.f286292c)) * 31) + Integer.hashCode(this.f286293d)) * 31) + Float.hashCode(this.f286294e);
    }

    public String toString() {
        return "VasActionBarData(title=" + ((Object) this.f286290a) + ", mapBackBtnIconColor=" + this.f286291b + ", backColor=" + this.f286292c + ", textColor=" + this.f286293d + ", titleTextSize=" + this.f286294e + ')';
    }
}
