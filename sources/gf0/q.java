package gf0;

import android.text.SpannableString;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f237964a;

    /* renamed from: b, reason: collision with root package name */
    public final int f237965b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f237966c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f237967d;

    /* renamed from: e, reason: collision with root package name */
    public final SpannableString f237968e;

    public q(int i16, int i17, boolean z16, boolean z17, SpannableString spannableString) {
        this.f237964a = i16;
        this.f237965b = i17;
        this.f237966c = z16;
        this.f237967d = z17;
        this.f237968e = spannableString;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f237964a == qVar.f237964a && this.f237965b == qVar.f237965b && this.f237966c == qVar.f237966c && this.f237967d == qVar.f237967d && kotlin.jvm.internal.o.b(this.f237968e, qVar.f237968e);
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.f237964a) * 31) + Integer.hashCode(this.f237965b)) * 31) + Boolean.hashCode(this.f237966c)) * 31) + Boolean.hashCode(this.f237967d)) * 31;
        SpannableString spannableString = this.f237968e;
        return iHashCode + (spannableString == null ? 0 : spannableString.hashCode());
    }

    public String toString() {
        return "TextItemDrawInfo(mColor=" + this.f237964a + ", mBgColor=" + this.f237965b + ", mStoke=" + this.f237966c + ", mShadow=" + this.f237967d + ", mText=" + ((Object) this.f237968e) + ')';
    }
}
