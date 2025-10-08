package pl5;

/* loaded from: classes14.dex */
public class z0 {

    /* renamed from: a */
    public w0 f328666a;

    /* renamed from: b */
    public r0 f328667b;

    /* renamed from: c */
    public int f328668c;

    /* renamed from: d */
    public String f328669d;

    /* renamed from: e */
    public g0 f328670e;

    /* renamed from: f */
    public h0 f328671f;

    /* renamed from: g */
    public c1 f328672g;

    /* renamed from: h */
    public a1 f328673h;

    /* renamed from: i */
    public a1 f328674i;

    /* renamed from: j */
    public a1 f328675j;

    /* renamed from: k */
    public long f328676k;

    /* renamed from: l */
    public long f328677l;

    public z0() {
        this.f328668c = -1;
        this.f328671f = new h0();
    }

    public a1 a() {
        if (this.f328666a == null) {
            throw new IllegalStateException("request == null");
        }
        if (this.f328667b == null) {
            throw new IllegalStateException("protocol == null");
        }
        if (this.f328668c >= 0) {
            if (this.f328669d != null) {
                return new a1(this);
            }
            throw new IllegalStateException("message == null");
        }
        throw new IllegalStateException("code < 0: " + this.f328668c);
    }

    public final void b(String str, a1 a1Var) {
        if (a1Var.f328436m != null) {
            throw new IllegalArgumentException(str + ".body != null");
        }
        if (a1Var.f328437n != null) {
            throw new IllegalArgumentException(str + ".networkResponse != null");
        }
        if (a1Var.f328438o != null) {
            throw new IllegalArgumentException(str + ".cacheResponse != null");
        }
        if (a1Var.f328439p == null) {
            return;
        }
        throw new IllegalArgumentException(str + ".priorResponse != null");
    }

    public z0(a1 a1Var) {
        this.f328668c = -1;
        this.f328666a = a1Var.f328430d;
        this.f328667b = a1Var.f328431e;
        this.f328668c = a1Var.f328432f;
        this.f328669d = a1Var.f328433g;
        this.f328670e = a1Var.f328434h;
        this.f328671f = a1Var.f328435i.e();
        this.f328672g = a1Var.f328436m;
        this.f328673h = a1Var.f328437n;
        this.f328674i = a1Var.f328438o;
        this.f328675j = a1Var.f328439p;
        this.f328676k = a1Var.f328440q;
        this.f328677l = a1Var.f328441r;
    }
}
