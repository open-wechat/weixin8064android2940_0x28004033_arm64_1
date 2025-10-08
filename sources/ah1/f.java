package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class f implements kh1.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f3350a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f3351b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f3352c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3353d;

    public f(v vVar, long j16, long j17, long j18) {
        this.f3350a = vVar;
        this.f3351b = j16;
        this.f3352c = j17;
        this.f3353d = j18;
    }

    @Override // kh1.d
    public void a(long j16) {
        v vVar = this.f3350a;
        m2.j(vVar.f3506a, "copyUDisk2Local onCopied " + j16 + " taskId = " + this.f3351b + ", time = " + (System.currentTimeMillis() - this.f3352c), null);
        com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
        if (w0Var != null) {
            w0Var.Z(this.f3353d, j16, 0L);
        }
    }
}
