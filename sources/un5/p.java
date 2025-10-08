package un5;

/* loaded from: classes14.dex */
public class p implements tn5.a {

    /* renamed from: d */
    public long f374484d;

    /* renamed from: e */
    public final /* synthetic */ rn5.r f374485e;

    /* renamed from: f */
    public final /* synthetic */ rn5.p f374486f;

    public p(q qVar, rn5.r rVar, rn5.p pVar) {
        this.f374485e = rVar;
        this.f374486f = pVar;
    }

    @Override // tn5.a
    public void call() {
        rn5.r rVar = this.f374485e;
        try {
            long j16 = this.f374484d;
            this.f374484d = 1 + j16;
            rVar.a(Long.valueOf(j16));
        } catch (Throwable th6) {
            try {
                this.f374486f.c();
            } finally {
                sn5.f.c(th6, rVar);
            }
        }
    }
}
