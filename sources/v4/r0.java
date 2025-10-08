package v4;

import android.text.TextUtils;

/* loaded from: classes11.dex */
public class r0 implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f378181a;

    /* renamed from: b, reason: collision with root package name */
    public final int f378182b;

    /* renamed from: c, reason: collision with root package name */
    public final int f378183c;

    public r0(String str, int i16, int i17) {
        this.f378181a = str;
        this.f378182b = i16;
        this.f378183c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        int i16 = this.f378183c;
        String str = this.f378181a;
        int i17 = this.f378182b;
        return (i17 < 0 || r0Var.f378182b < 0) ? TextUtils.equals(str, r0Var.f378181a) && i16 == r0Var.f378183c : TextUtils.equals(str, r0Var.f378181a) && i17 == r0Var.f378182b && i16 == r0Var.f378183c;
    }

    public int hashCode() {
        return f4.c.b(this.f378181a, Integer.valueOf(this.f378183c));
    }
}
