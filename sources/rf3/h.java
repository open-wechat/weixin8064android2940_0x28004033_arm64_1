package rf3;

import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes.dex */
public final class h extends pb3.a {

    /* renamed from: m, reason: collision with root package name */
    public static final g f344941m = new g(null);

    /* renamed from: d, reason: collision with root package name */
    public final String f344942d;

    /* renamed from: e, reason: collision with root package name */
    public final String f344943e;

    /* renamed from: f, reason: collision with root package name */
    public String f344944f;

    /* renamed from: g, reason: collision with root package name */
    public String f344945g;

    /* renamed from: h, reason: collision with root package name */
    public final String f344946h;

    /* renamed from: i, reason: collision with root package name */
    public int f344947i;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ h(String str, String str2, String str3, String str4, String str5, int i16, int i17, kotlin.jvm.internal.i iVar) {
        String str6 = (i17 & 1) != 0 ? "" : str;
        String str7 = (i17 & 2) == 0 ? str2 : "";
        String str8 = (i17 & 4) != 0 ? null : str3;
        this(str6, str7, str8, (i17 & 8) != 0 ? null : str4, (i17 & 16) != 0 ? pv0.o.h().d(str7, str8) : str5, (i17 & 32) != 0 ? 0 : i16);
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        h other = (h) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.b(this, other) && k() == other.k();
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        h other = (h) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return kotlin.jvm.internal.o.i(this.f344947i, other.f344947i);
    }

    @Override // pb3.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f344942d, hVar.f344942d) && kotlin.jvm.internal.o.b(this.f344943e, hVar.f344943e) && kotlin.jvm.internal.o.b(this.f344944f, hVar.f344944f) && kotlin.jvm.internal.o.b(this.f344945g, hVar.f344945g) && kotlin.jvm.internal.o.b(this.f344946h, hVar.f344946h) && this.f344947i == hVar.f344947i;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f344947i;
    }

    @Override // pb3.a
    public int hashCode() {
        int iHashCode = ((this.f344942d.hashCode() * 31) + this.f344943e.hashCode()) * 31;
        String str = this.f344944f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f344945g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f344946h;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.f344947i);
    }

    public final boolean k() {
        String str = this.f344946h;
        if (str == null) {
            return false;
        }
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    public String toString() {
        return "DescImageData(fileName=" + this.f344942d + ", username=" + this.f344943e + ", url=" + this.f344944f + ", aesKey=" + this.f344945g + ", fullPath=" + this.f344946h + ", type=" + this.f344947i + ')';
    }

    @Override // pb3.d
    public String v() {
        return this.f344942d;
    }

    public h(String fileName, String username, String str, String str2, String str3, int i16) {
        kotlin.jvm.internal.o.g(fileName, "fileName");
        kotlin.jvm.internal.o.g(username, "username");
        this.f344942d = fileName;
        this.f344943e = username;
        this.f344944f = str;
        this.f344945g = str2;
        this.f344946h = str3;
        this.f344947i = i16;
    }
}
