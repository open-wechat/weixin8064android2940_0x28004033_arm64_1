package qd5;

/* loaded from: classes15.dex */
public class o0 implements pd5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gd5.r f335770a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f335771b;

    public o0(p0 p0Var, gd5.r rVar) {
        this.f335771b = p0Var;
        this.f335770a = rVar;
    }

    @Override // pd5.b
    public void a(Object obj) {
        String str = gd5.j.a().f237615a;
        p0 p0Var = this.f335771b;
        p0Var.h(str, 0);
        boolean z16 = ((pd5.d) obj).f326686a;
        gd5.h.c("Soter.TaskPrepareAppSecureKey", "soter: ask upload result: %b", Boolean.valueOf(z16));
        if (z16) {
            p0Var.b(new ld5.c(0, this.f335770a));
        } else {
            dd5.a.r();
            p0Var.b(new ld5.c(1003, "upload app secure key failed"));
        }
    }
}
