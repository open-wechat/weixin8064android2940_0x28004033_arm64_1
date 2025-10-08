package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class s implements kh1.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f3468a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f3469b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f3470c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3471d;

    public s(v vVar, long j16, long j17, long j18) {
        this.f3468a = vVar;
        this.f3469b = j16;
        this.f3470c = j17;
        this.f3471d = j18;
    }

    @Override // kh1.d
    public void a(long j16) {
        v vVar = this.f3468a;
        m2.j(vVar.f3506a, "copyLocal2UDisk onCopied " + j16 + " taskId = " + this.f3469b + ", time = " + (System.currentTimeMillis() - this.f3470c), null);
        com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
        if (w0Var != null) {
            w0Var.M(this.f3471d, j16, 0L);
        }
    }
}
