package p62;

import wq4.hz1;

/* loaded from: classes3.dex */
public final class w3 {

    /* renamed from: a, reason: collision with root package name */
    public final hz1 f325189a;

    /* renamed from: b, reason: collision with root package name */
    public final String f325190b;

    /* renamed from: c, reason: collision with root package name */
    public final String f325191c;

    /* renamed from: d, reason: collision with root package name */
    public final s3 f325192d;

    public w3(hz1 originData) {
        kotlin.jvm.internal.o.g(originData, "originData");
        this.f325189a = originData;
        String string = originData.getString(0);
        this.f325190b = string == null ? "" : string;
        String string2 = originData.getString(4);
        this.f325191c = string2 != null ? string2 : "";
        this.f325192d = s3.f325114d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w3) && kotlin.jvm.internal.o.b(this.f325189a, ((w3) obj).f325189a);
    }

    public int hashCode() {
        return this.f325189a.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("id = " + this.f325190b);
        sb6.append(", ");
        sb6.append("micId = " + this.f325191c);
        sb6.append(", ");
        sb6.append("state = " + this.f325192d);
        sb6.append("\n");
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
