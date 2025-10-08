package ah1;

/* loaded from: classes14.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3432d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f3433e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3434f;

    public o(String str, v vVar, long j16) {
        this.f3432d = str;
        this.f3433e = vVar;
        this.f3434f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16 = this.f3434f;
        v vVar = this.f3433e;
        String str = this.f3432d;
        if (str == null) {
            com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
            if (w0Var != null) {
                w0Var.x(j16, -1, com.tencent.wechat.aff.affroam.c0.f202407m);
                return;
            }
            return;
        }
        kh1.g gVar = vVar.f3508c;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("mUDiskChannel");
            throw null;
        }
        com.tencent.wechat.aff.affroam.c0 c0VarB = gVar.b(str);
        if (c0VarB == null) {
            com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
            if (w0Var2 != null) {
                w0Var2.x(j16, -2, com.tencent.wechat.aff.affroam.c0.f202407m);
                return;
            }
            return;
        }
        com.tencent.wechat.aff.affroam.w0 w0Var3 = vVar.f3513h;
        if (w0Var3 != null) {
            w0Var3.x(j16, 0, c0VarB);
        }
    }
}
