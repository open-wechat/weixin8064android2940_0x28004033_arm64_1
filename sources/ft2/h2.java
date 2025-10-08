package ft2;

/* loaded from: classes10.dex */
public class h2 extends l2 {

    /* renamed from: b, reason: collision with root package name */
    public final String f233421b;

    /* renamed from: c, reason: collision with root package name */
    public final String f233422c;

    public h2(String str, String str2) {
        this.f233453a = 0;
        this.f233421b = str;
        this.f233422c = str2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h2) {
            h2 h2Var = (h2) obj;
            if (this.f233422c.equals(h2Var.f233422c) && this.f233421b.equals(h2Var.f233421b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((629 + this.f233421b.hashCode()) * 37) + this.f233422c.hashCode();
    }
}
