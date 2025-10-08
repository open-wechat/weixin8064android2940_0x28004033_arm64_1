package c75;

import android.view.View;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f20333a;

    /* renamed from: b, reason: collision with root package name */
    public long f20334b = -1;

    /* renamed from: c, reason: collision with root package name */
    public long f20335c = -1;

    /* renamed from: d, reason: collision with root package name */
    public long f20336d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f20337e = -1;

    /* renamed from: f, reason: collision with root package name */
    public View f20338f;

    public e(Object obj) {
        this.f20333a = obj;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        if (this != obj) {
            Object obj2 = this.f20333a;
            int iHashCode = obj2 != null ? obj2.hashCode() : 0;
            Object obj3 = ((e) obj).f20333a;
            if (iHashCode != (obj3 != null ? obj3.hashCode() : 0)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.f20333a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("\n");
        sb6.append("adapterPosition = " + this.f20337e);
        sb6.append("\n");
        sb6.append("exposeTime = " + this.f20336d);
        sb6.append("\n");
        sb6.append("startTime = " + this.f20334b);
        sb6.append("\n");
        sb6.append("endTime = " + this.f20335c);
        sb6.append("\n");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
