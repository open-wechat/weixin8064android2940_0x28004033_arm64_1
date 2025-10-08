package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.File;

/* loaded from: classes14.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3477d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f3478e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3479f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f3480g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f3481h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f3482i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(String str, v vVar, long j16, long j17, String str2, long j18) {
        super(0);
        this.f3477d = str;
        this.f3478e = vVar;
        this.f3479f = j16;
        this.f3480g = j17;
        this.f3481h = str2;
        this.f3482i = j18;
    }

    @Override // di5.a
    public Object invoke() {
        String str = this.f3477d;
        long length = new File(str).length();
        v vVar = this.f3478e;
        String str2 = vVar.f3506a;
        StringBuilder sb6 = new StringBuilder("uploadFileAsync taskId = ");
        long j16 = this.f3479f;
        sb6.append(j16);
        sb6.append(", go in thread time = ");
        sb6.append(System.currentTimeMillis() - this.f3480g);
        sb6.append(",localPath = ");
        sb6.append(str);
        sb6.append(", localFileSize = ");
        sb6.append(length);
        sb6.append(", exist = ");
        sb6.append(new File(str).exists());
        m2.j(str2, sb6.toString(), null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        kh1.g gVar = vVar.f3508c;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("mUDiskChannel");
            throw null;
        }
        kh1.f fVarE = gVar.e(str, this.f3481h, new s(vVar, this.f3479f, jCurrentTimeMillis, this.f3482i));
        m2.j(vVar.f3506a, "copy2Udisk errCode = " + fVarE.f289472d + " uploadFileAsync taskId = " + j16 + ", time = " + (System.currentTimeMillis() - jCurrentTimeMillis) + " localPath = " + str + ", localFileSize = " + length + ", exist = " + new File(str).exists(), null);
        com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
        if (w0Var != null) {
            w0Var.T(j16, fVarE.f289472d);
        }
        return oh5.f0.f319900a;
    }
}
