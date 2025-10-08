package p64;

import android.view.View;

/* loaded from: classes5.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f325347a;

    /* renamed from: b, reason: collision with root package name */
    public final int f325348b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f325349c;

    /* renamed from: d, reason: collision with root package name */
    public final View.OnClickListener f325350d;

    public i1(int i16, int i17, Integer num, View.OnClickListener onClickListener) {
        this.f325347a = i16;
        this.f325348b = i17;
        this.f325349c = num;
        this.f325350d = onClickListener;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return this.f325347a == i1Var.f325347a && this.f325348b == i1Var.f325348b && kotlin.jvm.internal.o.b(this.f325349c, i1Var.f325349c) && kotlin.jvm.internal.o.b(this.f325350d, i1Var.f325350d);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f325347a) * 31) + Integer.hashCode(this.f325348b)) * 31;
        Integer num = this.f325349c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        View.OnClickListener onClickListener = this.f325350d;
        return iHashCode2 + (onClickListener != null ? onClickListener.hashCode() : 0);
    }

    public String toString() {
        return "SuffixColor(fromIndex=" + this.f325347a + ", toIndex=" + this.f325348b + ", color=" + this.f325349c + ", listener=" + this.f325350d + ')';
    }
}
