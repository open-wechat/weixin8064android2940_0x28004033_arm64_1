package g9;

import android.text.TextUtils;

/* loaded from: classes14.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f236816a;

    /* renamed from: b, reason: collision with root package name */
    public final int f236817b;

    /* renamed from: c, reason: collision with root package name */
    public final String f236818c;

    public f(int i16, int i17, String str) {
        this.f236816a = i16;
        this.f236817b = i17;
        this.f236818c = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        return this.f236816a == fVar.f236816a && this.f236817b == fVar.f236817b && TextUtils.equals(this.f236818c, fVar.f236818c);
    }

    public int hashCode() {
        int i16 = ((this.f236816a * 31) + this.f236817b) * 31;
        String str = this.f236818c;
        return i16 + (str != null ? str.hashCode() : 0);
    }
}
