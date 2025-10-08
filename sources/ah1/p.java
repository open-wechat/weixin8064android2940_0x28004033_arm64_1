package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f3441e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3442f;

    public p(String str, v vVar, long j16) {
        this.f3440d = str;
        this.f3441e = vVar;
        this.f3442f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16 = this.f3442f;
        v vVar = this.f3441e;
        String str = this.f3440d;
        if (str != null) {
            kh1.g gVar = vVar.f3508c;
            if (gVar == null) {
                kotlin.jvm.internal.o.o("mUDiskChannel");
                throw null;
            }
            com.tencent.wechat.aff.affroam.d0 d0VarC = gVar.c(str);
            if (d0VarC != null) {
                m2.j(vVar.f3506a, "Get backup files count: %s", Integer.valueOf(d0VarC.f202419d.size()));
                com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
                if (w0Var != null) {
                    w0Var.e0(j16, 0, d0VarC);
                    return;
                }
                return;
            }
        }
        m2.e(vVar.f3506a, "Get backup files failed!", null);
        com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
        if (w0Var2 != null) {
            w0Var2.e0(j16, -2, com.tencent.wechat.aff.affroam.d0.f202418e);
        }
    }
}
