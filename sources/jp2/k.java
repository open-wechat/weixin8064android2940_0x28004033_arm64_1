package jp2;

import android.view.View;
import gf5.k4;

/* loaded from: classes9.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final k4 f281720a;

    /* renamed from: b, reason: collision with root package name */
    public final int f281721b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f281722c;

    /* renamed from: d, reason: collision with root package name */
    public final View f281723d;

    public k(k4 showBoxItem, int i16, Integer num, View view) {
        kotlin.jvm.internal.o.g(showBoxItem, "showBoxItem");
        this.f281720a = showBoxItem;
        this.f281721b = i16;
        this.f281722c = num;
        this.f281723d = view;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.o.b(this.f281720a, kVar.f281720a) && this.f281721b == kVar.f281721b && kotlin.jvm.internal.o.b(this.f281722c, kVar.f281722c) && kotlin.jvm.internal.o.b(this.f281723d, kVar.f281723d);
    }

    public int hashCode() {
        int iHashCode = ((this.f281720a.hashCode() * 31) + Integer.hashCode(this.f281721b)) * 31;
        Integer num = this.f281722c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        View view = this.f281723d;
        return iHashCode2 + (view != null ? view.hashCode() : 0);
    }

    public String toString() {
        return "ShowBoxItemView(showBoxItem=" + this.f281720a + ", id=" + this.f281721b + ", itemWidth=" + this.f281722c + ", view=" + this.f281723d + ')';
    }
}
