package o8;

import android.text.TextUtils;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f317279a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f317280b;

    public g(String str, boolean z16) {
        this.f317279a = str;
        this.f317280b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != g.class) {
            return false;
        }
        g gVar = (g) obj;
        return TextUtils.equals(this.f317279a, gVar.f317279a) && this.f317280b == gVar.f317280b;
    }

    public int hashCode() {
        String str = this.f317279a;
        return (((str == null ? 0 : str.hashCode()) + 31) * 31) + (this.f317280b ? 1231 : 1237);
    }
}
