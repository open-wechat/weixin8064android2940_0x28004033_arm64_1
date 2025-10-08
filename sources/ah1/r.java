package ah1;

/* loaded from: classes14.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f3460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3461e;

    public r(v vVar, long j16) {
        this.f3460d = vVar;
        this.f3461e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f3460d;
        vVar.f3510e = null;
        kh1.g gVar = vVar.f3508c;
        long j16 = this.f3461e;
        if (gVar != null) {
            if (gVar == null) {
                kotlin.jvm.internal.o.o("mUDiskChannel");
                throw null;
            }
            if (gVar.uninit()) {
                com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
                if (w0Var != null) {
                    w0Var.l(j16, 0);
                    return;
                }
                return;
            }
        }
        com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
        if (w0Var2 != null) {
            w0Var2.l(j16, -1);
        }
    }
}
