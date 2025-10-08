package ql;

/* loaded from: classes10.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f337885d;

    /* renamed from: e */
    public final /* synthetic */ boolean f337886e;

    /* renamed from: f */
    public final /* synthetic */ boolean f337887f;

    /* renamed from: g */
    public final /* synthetic */ x f337888g;

    public q(x xVar, String str, boolean z16, boolean z17) {
        this.f337888g = xVar;
        this.f337885d = str;
        this.f337886e = z16;
        this.f337887f = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        x.c(this.f337888g, this.f337885d, this.f337886e, this.f337887f);
    }
}
