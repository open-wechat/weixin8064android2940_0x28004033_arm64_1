package ae2;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final String f2688a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2689b;

    /* renamed from: c, reason: collision with root package name */
    public final tg5.a f2690c;

    public w(String version, int i16, tg5.a qrc) {
        kotlin.jvm.internal.o.g(version, "version");
        kotlin.jvm.internal.o.g(qrc, "qrc");
        this.f2688a = version;
        this.f2689b = i16;
        this.f2690c = qrc;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return kotlin.jvm.internal.o.b(this.f2688a, wVar.f2688a) && this.f2689b == wVar.f2689b && kotlin.jvm.internal.o.b(this.f2690c, wVar.f2690c);
    }

    public int hashCode() {
        return (((this.f2688a.hashCode() * 31) + Integer.hashCode(this.f2689b)) * 31) + this.f2690c.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("version ");
        sb6.append(this.f2688a);
        sb6.append(" compressType: ");
        sb6.append(this.f2689b);
        sb6.append(" qrcSize: ");
        ArrayList arrayList = this.f2690c.f364354a;
        sb6.append(arrayList != null ? arrayList.size() : 0);
        return sb6.toString();
    }
}
