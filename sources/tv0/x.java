package tv0;

/* loaded from: classes4.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuffer f367149a = new StringBuffer();

    /* renamed from: b, reason: collision with root package name */
    public final StringBuffer f367150b = new StringBuffer();

    /* renamed from: c, reason: collision with root package name */
    public int f367151c = 0;

    public void a(String str, Object obj) {
        this.f367149a.append(str + "->" + obj + "\n");
        this.f367150b.append(obj);
    }

    public void b(String str, Object obj) {
        this.f367149a.append(this.f367151c + " " + str + "->" + obj + "\n");
        this.f367150b.append(obj);
        this.f367151c = this.f367151c + 1;
    }

    public String c() {
        this.f367151c = 0;
        StringBuffer stringBuffer = this.f367149a;
        stringBuffer.append("--end--\n\n");
        return stringBuffer.toString();
    }

    public String toString() {
        return this.f367150b.toString();
    }
}
