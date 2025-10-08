package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.InputStream;

/* loaded from: classes14.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f3382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3383e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f3384f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f3385g;

    public i(v vVar, long j16, String str, long j17) {
        this.f3382d = vVar;
        this.f3383e = j16;
        this.f3384f = str;
        this.f3385g = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kh1.g gVar;
        v vVar = this.f3382d;
        String str = vVar.f3506a;
        StringBuilder sb6 = new StringBuilder("fileStreamReadBeginAsync, before open, taskId=");
        long j16 = this.f3383e;
        sb6.append(j16);
        sb6.append(", remotePath=");
        String str2 = this.f3384f;
        sb6.append(str2);
        m2.j(str, sb6.toString(), null);
        try {
            gVar = vVar.f3508c;
        } catch (Throwable th6) {
            m2.n(vVar.f3506a, th6, "Failed to read. taskId = " + j16 + ", remotePath = " + str2 + ", readSize = " + this.f3385g, new Object[0]);
        }
        if (gVar == null) {
            kotlin.jvm.internal.o.o("mUDiskChannel");
            throw null;
        }
        InputStream inputStreamF = gVar.f(str2);
        if (inputStreamF != null) {
            String str3 = this.f3384f;
            long j17 = this.f3383e;
            vVar.f3512g.put(str3, inputStreamF);
            com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
            if (w0Var != null) {
                w0Var.L(j17, 0, str3, new byte[0]);
                return;
            }
            return;
        }
        com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
        if (w0Var2 != null) {
            w0Var2.L(this.f3383e, -2, this.f3384f, new byte[0]);
        }
    }
}
