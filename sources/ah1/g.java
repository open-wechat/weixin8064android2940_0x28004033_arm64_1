package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;

/* loaded from: classes14.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f3358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3359e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3360f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f3361g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3362h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f3363i;

    public g(v vVar, long j16, long j17, String str, String str2, long j18) {
        this.f3358d = vVar;
        this.f3359e = j16;
        this.f3360f = j17;
        this.f3361g = str;
        this.f3362h = str2;
        this.f3363i = j18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f3358d;
        String str = vVar.f3506a;
        StringBuilder sb6 = new StringBuilder("downloadFileAsync, taskId = ");
        long j16 = this.f3359e;
        sb6.append(j16);
        sb6.append(", go in thread time = ");
        sb6.append(System.currentTimeMillis() - this.f3360f);
        m2.j(str, sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        v vVar2 = this.f3358d;
        kh1.g gVar = vVar2.f3508c;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("mUDiskChannel");
            throw null;
        }
        f fVar = new f(vVar2, this.f3359e, jCurrentTimeMillis, this.f3363i);
        String str2 = this.f3361g;
        String str3 = this.f3362h;
        kh1.f fVarI = gVar.i(str2, str3, fVar);
        m2.j(vVar.f3506a, "copyUDisk2Local downloadFileAsync, taskId = " + j16 + ", errCode.value = " + fVarI.f289472d + ", time = " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", localFileSize = " + new File(str3).length(), null);
        com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
        if (w0Var != null) {
            w0Var.z(j16, fVarI.f289472d);
        }
    }
}
