package oi4;

import android.graphics.RectF;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f319998a;

    /* renamed from: b, reason: collision with root package name */
    public final String f319999b;

    /* renamed from: c, reason: collision with root package name */
    public final RectF f320000c;

    /* renamed from: d, reason: collision with root package name */
    public final String f320001d;

    public b(String preRequestKey, String imagePath, RectF rect, String extInfo) {
        kotlin.jvm.internal.o.g(preRequestKey, "preRequestKey");
        kotlin.jvm.internal.o.g(imagePath, "imagePath");
        kotlin.jvm.internal.o.g(rect, "rect");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        this.f319998a = preRequestKey;
        this.f319999b = imagePath;
        this.f320000c = rect;
        this.f320001d = extInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f319998a, bVar.f319998a) && kotlin.jvm.internal.o.b(this.f319999b, bVar.f319999b) && kotlin.jvm.internal.o.b(this.f320000c, bVar.f320000c) && kotlin.jvm.internal.o.b(this.f320001d, bVar.f320001d);
    }

    public int hashCode() {
        return (((((this.f319998a.hashCode() * 31) + this.f319999b.hashCode()) * 31) + this.f320000c.hashCode()) * 31) + this.f320001d.hashCode();
    }

    public String toString() {
        oh5.l lVar = new oh5.l("preRequestKey", this.f319998a);
        oh5.l lVar2 = new oh5.l("url", this.f319999b);
        RectF rectF = this.f320000c;
        return String.valueOf(yh.l0.a(ph5.c1.j(lVar, new oh5.l("initialSliceList", ph5.b0.c(ph5.c1.j(lVar2, new oh5.l("box", yh.l0.a(ph5.c1.j(new oh5.l("x1", Float.valueOf(rectF.left)), new oh5.l("y1", Float.valueOf(rectF.top)), new oh5.l("x2", Float.valueOf(rectF.right)), new oh5.l("y2", Float.valueOf(rectF.bottom))))), new oh5.l("extInfo", this.f320001d)))))));
    }
}
