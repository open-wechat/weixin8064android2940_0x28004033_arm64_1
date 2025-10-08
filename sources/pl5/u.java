package pl5;

/* loaded from: classes14.dex */
public final class u {

    /* renamed from: a */
    public final boolean f328622a;

    /* renamed from: b */
    public String[] f328623b;

    /* renamed from: c */
    public String[] f328624c;

    /* renamed from: d */
    public boolean f328625d;

    public u(boolean z16) {
        this.f328622a = z16;
    }

    public u a(String... strArr) {
        if (!this.f328622a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
        this.f328623b = (String[]) strArr.clone();
        return this;
    }

    public u b(r... rVarArr) {
        if (!this.f328622a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }
        String[] strArr = new String[rVarArr.length];
        for (int i16 = 0; i16 < rVarArr.length; i16++) {
            strArr[i16] = rVarArr[i16].f328602a;
        }
        a(strArr);
        return this;
    }

    public u c(String... strArr) {
        if (!this.f328622a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        if (strArr.length == 0) {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
        this.f328624c = (String[]) strArr.clone();
        return this;
    }

    public u d(e1... e1VarArr) {
        if (!this.f328622a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }
        String[] strArr = new String[e1VarArr.length];
        for (int i16 = 0; i16 < e1VarArr.length; i16++) {
            strArr[i16] = e1VarArr[i16].f328461d;
        }
        c(strArr);
        return this;
    }

    public u(v vVar) {
        this.f328622a = vVar.f328635a;
        this.f328623b = vVar.f328637c;
        this.f328624c = vVar.f328638d;
        this.f328625d = vVar.f328636b;
    }
}
