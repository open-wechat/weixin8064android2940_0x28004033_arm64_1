package h3;

/* loaded from: classes5.dex */
public final class d {

    /* renamed from: b, reason: collision with root package name */
    public static final d f258611b = new d(c.f258609b, 17, null);

    /* renamed from: a, reason: collision with root package name */
    public final int f258612a;

    public d(int i16, int i17, kotlin.jvm.internal.i iVar) {
        this.f258612a = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        int i16 = ((d) obj).f258612a;
        int i17 = c.f258608a;
        return this.f258612a == i16;
    }

    public int hashCode() {
        int i16 = c.f258608a;
        return (Integer.hashCode(this.f258612a) * 31) + Integer.hashCode(17);
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("LineHeightStyle(alignment=");
        int i16 = this.f258612a;
        if (i16 == 0) {
            int i17 = c.f258608a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (i16 == c.f258608a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (i16 == c.f258609b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (i16 == c.f258610c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + i16 + ')';
        }
        sb6.append((Object) str);
        sb6.append(", trim=");
        sb6.append((Object) "LineHeightStyle.Trim.Both");
        sb6.append(')');
        return sb6.toString();
    }
}
