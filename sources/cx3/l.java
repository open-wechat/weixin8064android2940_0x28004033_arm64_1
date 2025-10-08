package cx3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.g2;
import com.tencent.mm.plugin.sns.storage.h2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.t84;

/* loaded from: classes4.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f206724a;

    /* renamed from: b, reason: collision with root package name */
    public final g2 f206725b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f206726c;

    /* renamed from: d, reason: collision with root package name */
    public final int f206727d;

    /* renamed from: e, reason: collision with root package name */
    public volatile t84 f206728e;

    /* renamed from: f, reason: collision with root package name */
    public final o f206729f;

    /* renamed from: g, reason: collision with root package name */
    public final i f206730g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f206731h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f206732i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f206733j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f206734k;

    public l(int i16, g2 snsMedia, boolean z16, int i17) {
        kotlin.jvm.internal.o.g(snsMedia, "snsMedia");
        this.f206724a = i16;
        this.f206725b = snsMedia;
        this.f206726c = z16;
        this.f206727d = i17;
        this.f206729f = new o();
        this.f206730g = new i(this);
        this.f206731h = oh5.h.a(h.f206720d);
        this.f206732i = oh5.h.a(new g(this));
        this.f206733j = oh5.h.a(new k(this));
        this.f206734k = oh5.h.a(new f(this));
    }

    public static final String a(l lVar) {
        SnsMethodCalculate.markStartTimeMs("access$getLivePhotoUUId", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        lVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getLivePhotoUUId", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        String str = (String) ((oh5.n) lVar.f206731h).getValue();
        SnsMethodCalculate.markEndTimeMs("getLivePhotoUUId", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        SnsMethodCalculate.markEndTimeMs("access$getLivePhotoUUId", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        return str;
    }

    public static final /* synthetic */ int b(l lVar) {
        SnsMethodCalculate.markStartTimeMs("access$getLocalId$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        int i16 = lVar.f206724a;
        SnsMethodCalculate.markEndTimeMs("access$getLocalId$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        return i16;
    }

    public static final void c(l lVar, boolean z16, boolean z17) {
        SnsMethodCalculate.markStartTimeMs("access$updateSnsMedia", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        lVar.getClass();
        SnsMethodCalculate.markStartTimeMs("updateSnsMedia", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        m2.j("MicroMsg.LivePhotoUpload", "updateSnsMedia >> needResetOffset: " + z16 + " needUnSetUpload: " + z17, null);
        h2 h2VarMc = l4.mc();
        int i16 = lVar.f206724a;
        g2 g2VarJ1 = h2VarMc.J1((long) i16);
        try {
            g2VarJ1.m(lVar.d().toByteArray());
            if (z16) {
                g2VarJ1.j(0);
            }
            if (z17) {
                g2VarJ1.n();
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.LivePhotoUpload", "upload callback is update snsMedia error", null);
        }
        l4.Hb().C(i16);
        l4.mc().X3(i16, g2VarJ1);
        SnsMethodCalculate.markEndTimeMs("updateSnsMedia", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        SnsMethodCalculate.markEndTimeMs("access$updateSnsMedia", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
    }

    public final t84 d() {
        SnsMethodCalculate.markStartTimeMs("getUploadInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
        t84 t84Var = this.f206728e;
        if (t84Var != null) {
            SnsMethodCalculate.markEndTimeMs("getUploadInfo", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoUploadManager");
            return t84Var;
        }
        kotlin.jvm.internal.o.o("uploadInfo");
        throw null;
    }
}
