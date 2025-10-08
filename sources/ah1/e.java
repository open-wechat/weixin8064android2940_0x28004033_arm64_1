package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f3345e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3346f;

    public e(String str, v vVar, long j16) {
        this.f3344d = str;
        this.f3345e = vVar;
        this.f3346f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zH;
        long j16 = this.f3346f;
        v vVar = this.f3345e;
        String str = this.f3344d;
        if (str != null) {
            try {
                kh1.g gVar = vVar.f3508c;
                if (gVar == null) {
                    kotlin.jvm.internal.o.o("mUDiskChannel");
                    throw null;
                }
                zH = gVar.h(str);
            } catch (Throwable th6) {
                m2.n(vVar.f3506a, th6, "", new Object[0]);
                com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
                if (w0Var != null) {
                    w0Var.U(j16, -1);
                    return;
                }
                return;
            }
        } else {
            zH = false;
        }
        m2.j(vVar.f3506a, "[deleteFileAsync] delete successfully, filePath=" + str, null);
        com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
        if (w0Var2 != null) {
            w0Var2.U(j16, zH ? 0 : -2);
        }
    }
}
