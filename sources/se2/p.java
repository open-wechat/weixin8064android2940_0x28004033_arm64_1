package se2;

import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f355085a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageView f355086b;

    public p(TextView giftCount, ImageView giftIcon) {
        kotlin.jvm.internal.o.g(giftCount, "giftCount");
        kotlin.jvm.internal.o.g(giftIcon, "giftIcon");
        this.f355085a = giftCount;
        this.f355086b = giftIcon;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f355085a, pVar.f355085a) && kotlin.jvm.internal.o.b(this.f355086b, pVar.f355086b);
    }

    public int hashCode() {
        return (this.f355085a.hashCode() * 31) + this.f355086b.hashCode();
    }

    public String toString() {
        return "ViewHolder(giftCount=" + this.f355085a + ", giftIcon=" + this.f355086b + ')';
    }
}
