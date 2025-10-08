package ub;

/* loaded from: classes4.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f371756a;

    /* renamed from: b, reason: collision with root package name */
    public final String f371757b;

    /* renamed from: c, reason: collision with root package name */
    public final String f371758c;

    /* renamed from: d, reason: collision with root package name */
    public final int f371759d;

    public n(long j16, String str, String str2, String str3, int i16, int i17) {
        this.f371756a = str;
        this.f371757b = str2;
        this.f371758c = str3;
        this.f371759d = i17;
    }

    public final String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f371756a);
        sb6.append(this.f371757b.replace('/', '.'));
        sb6.append(" - ");
        sb6.append(this.f371758c);
        sb6.append(":");
        int i16 = this.f371759d;
        sb6.append(i16 != -3 ? i16 != -2 ? i16 != -1 ? i16 != 0 ? String.valueOf(i16) : "No line number" : "Unknown line number" : "Compiled method" : "Native method");
        return sb6.toString();
    }
}
