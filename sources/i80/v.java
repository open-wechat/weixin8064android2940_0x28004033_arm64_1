package i80;

import android.widget.Button;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f268231a;

    /* renamed from: b, reason: collision with root package name */
    public final int f268232b;

    /* renamed from: c, reason: collision with root package name */
    public final int f268233c;

    /* renamed from: d, reason: collision with root package name */
    public final p f268234d;

    /* renamed from: e, reason: collision with root package name */
    public String f268235e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f268236f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f268237g = -1;

    /* renamed from: h, reason: collision with root package name */
    public String f268238h;

    /* renamed from: i, reason: collision with root package name */
    public int f268239i;

    /* renamed from: j, reason: collision with root package name */
    public Button f268240j;

    /* renamed from: k, reason: collision with root package name */
    public s f268241k;

    /* renamed from: l, reason: collision with root package name */
    public m f268242l;

    public v(String str, int i16, int i17, p pVar) {
        this.f268231a = str;
        this.f268232b = i16;
        this.f268233c = i17;
        this.f268234d = pVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.o.b(this.f268231a, vVar.f268231a) && this.f268232b == vVar.f268232b && this.f268233c == vVar.f268233c && kotlin.jvm.internal.o.b(this.f268234d, vVar.f268234d);
    }

    public int hashCode() {
        String str = this.f268231a;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.f268232b)) * 31) + Integer.hashCode(this.f268233c)) * 31;
        p pVar = this.f268234d;
        return iHashCode + (pVar != null ? pVar.hashCode() : 0);
    }

    public String toString() {
        return "SelectTextData(originalContent=" + this.f268231a + ", currentLength=" + this.f268232b + ", maxLength=" + this.f268233c + ", callback=" + this.f268234d + ')';
    }
}
