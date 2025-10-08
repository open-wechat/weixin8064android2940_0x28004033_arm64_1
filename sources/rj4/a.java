package rj4;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f346607a;

    public a(String str) {
        this.f346607a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && kotlin.jvm.internal.o.b(this.f346607a, ((a) obj).f346607a);
    }

    public int hashCode() {
        String str = this.f346607a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "MpImgPreloadData(picLinkUseToLocalCache=" + this.f346607a + ')';
    }
}
