package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f3334e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3335f;

    public d(String str, v vVar, long j16) {
        this.f3333d = str;
        this.f3334e = vVar;
        this.f3335f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA;
        long j16 = this.f3335f;
        v vVar = this.f3334e;
        String str = this.f3333d;
        if (str != null) {
            try {
                kh1.g gVar = vVar.f3508c;
                if (gVar == null) {
                    kotlin.jvm.internal.o.o("mUDiskChannel");
                    throw null;
                }
                zA = gVar.a(str);
            } catch (Throwable th6) {
                m2.n(vVar.f3506a, th6, "", new Object[0]);
                com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
                if (w0Var != null) {
                    w0Var.X(j16, -1);
                    return;
                }
                return;
            }
        } else {
            zA = false;
        }
        m2.j(vVar.f3506a, "[deleteDirAsync] delete successfully, dirPath=" + str, null);
        com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
        if (w0Var2 != null) {
            w0Var2.X(j16, zA ? 0 : -2);
        }
    }
}
