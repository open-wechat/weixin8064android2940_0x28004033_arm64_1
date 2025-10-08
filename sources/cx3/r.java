package cx3;

import bv4.n0;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.g2;
import com.tencent.mm.plugin.sns.storage.h2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.j84;
import wq4.t84;
import xv.w;

/* loaded from: classes4.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f206740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f206741e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f206742f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f206743g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f206744h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f206745i;

    public r(s sVar, String str, String str2, int i16, String str3, int i17) {
        this.f206740d = sVar;
        this.f206741e = str;
        this.f206742f = str2;
        this.f206743g = i16;
        this.f206744h = str3;
        this.f206745i = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$onPostScene$1");
        h2 h2VarMc = l4.mc();
        s sVar = this.f206740d;
        g2 g2VarJ1 = h2VarMc.J1(s.c(sVar));
        StringBuilder sb6 = new StringBuilder("upload ok ");
        String str = this.f206741e;
        sb6.append(str);
        sb6.append("  ");
        sb6.append(this.f206742f);
        sb6.append("  ");
        int i16 = this.f206743g;
        sb6.append(i16);
        sb6.append(" thread: ");
        sb6.append(Thread.currentThread().getName());
        m2.j("MicroMsg.SnsLivePhotoVideoUpload", sb6.toString(), null);
        j84 j84Var = new j84();
        j84Var.f402166e = i16;
        j84Var.f402165d = str;
        s.b(sVar).f410556g = j84Var;
        s.b(sVar).f410560n = 0;
        t84 t84VarB = s.b(sVar);
        w wVar = (w) n0.c(w.class);
        SnsMethodCalculate.markStartTimeMs("access$getVideoPath$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        SnsMethodCalculate.markEndTimeMs("access$getVideoPath$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        t84VarB.A = ((wv.a) wVar).fa(sVar.f206754i);
        m2.j("MicroMsg.SnsLivePhotoVideoUpload", "onPostScene videoMd5 %s", s.b(sVar).A);
        String str2 = this.f206744h;
        if (!x8.K0(str2)) {
            j84 j84Var2 = new j84();
            j84Var2.f402166e = this.f206745i;
            j84Var2.f402165d = str2;
            s.b(sVar).f410558i.add(j84Var2);
        }
        SnsMethodCalculate.markStartTimeMs("access$getUploadInfo$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        SnsMethodCalculate.markEndTimeMs("access$getUploadInfo$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        t84 t84VarB2 = s.b(sVar);
        t84 t84Var = sVar.f206747b;
        t84Var.D = t84VarB2;
        try {
            SnsMethodCalculate.markStartTimeMs("access$getUploadInfo$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            SnsMethodCalculate.markEndTimeMs("access$getUploadInfo$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
            g2VarJ1.m(t84Var.toByteArray());
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsLivePhotoVideoUpload", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markStartTimeMs("access$getCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        SnsMethodCalculate.markEndTimeMs("access$getCallback$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        ((i) sVar.f206750e).a(true, true);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload$onPostScene$1");
    }
}
