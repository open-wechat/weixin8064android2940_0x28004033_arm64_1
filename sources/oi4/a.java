package oi4;

import android.graphics.RectF;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f319992a;

    /* renamed from: b, reason: collision with root package name */
    public final String f319993b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f319994c;

    /* renamed from: d, reason: collision with root package name */
    public final String f319995d;

    public a(String query, String imagePath, RectF rect, String extInfo) {
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(imagePath, "imagePath");
        kotlin.jvm.internal.o.g(rect, "rect");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        this.f319992a = query;
        this.f319993b = imagePath;
        this.f319994c = rect;
        this.f319995d = extInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f319992a, aVar.f319992a) && kotlin.jvm.internal.o.b(this.f319993b, aVar.f319993b) && kotlin.jvm.internal.o.b(this.f319994c, aVar.f319994c) && kotlin.jvm.internal.o.b(this.f319995d, aVar.f319995d);
    }

    public int hashCode() {
        return (((((this.f319992a.hashCode() * 31) + this.f319993b.hashCode()) * 31) + this.f319994c.hashCode()) * 31) + this.f319995d.hashCode();
    }

    public String toString() {
        oh5.l lVar = new oh5.l("referrer", this.f319995d);
        oh5.l lVar2 = new oh5.l("url", this.f319993b);
        RectF rectF = this.f319994c;
        return String.valueOf(yh.l0.a(ph5.c1.j(lVar, new oh5.l("initialSliceList", ph5.b0.c(ph5.c1.j(lVar2, new oh5.l("box", yh.l0.a(ph5.c1.j(new oh5.l("x1", Float.valueOf(rectF.left)), new oh5.l("y1", Float.valueOf(rectF.top)), new oh5.l("x2", Float.valueOf(rectF.right)), new oh5.l("y2", Float.valueOf(rectF.bottom)))))))))));
    }
}
