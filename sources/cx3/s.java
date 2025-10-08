package cx3;

import com.tencent.mm.plugin.sns.storage.g2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.t84;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final int f206746a;

    /* renamed from: b, reason: collision with root package name */
    public final t84 f206747b;

    /* renamed from: c, reason: collision with root package name */
    public final t84 f206748c;

    /* renamed from: d, reason: collision with root package name */
    public final g2 f206749d;

    /* renamed from: e, reason: collision with root package name */
    public final m f206750e;

    /* renamed from: f, reason: collision with root package name */
    public final String f206751f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f206752g;

    /* renamed from: h, reason: collision with root package name */
    public final o f206753h;

    /* renamed from: i, reason: collision with root package name */
    public final String f206754i;

    /* renamed from: j, reason: collision with root package name */
    public final String f206755j;

    /* renamed from: k, reason: collision with root package name */
    public String f206756k;

    /* renamed from: l, reason: collision with root package name */
    public String f206757l;

    /* renamed from: m, reason: collision with root package name */
    public int f206758m;

    /* renamed from: n, reason: collision with root package name */
    public final dm.j f206759n;

    public s(int i16, t84 uploadInfo, t84 livePhotoVideoUploadInfo, g2 snsMedia, m callback, String livePhotoUUId, boolean z16, o workHelper) {
        kotlin.jvm.internal.o.g(uploadInfo, "uploadInfo");
        kotlin.jvm.internal.o.g(livePhotoVideoUploadInfo, "livePhotoVideoUploadInfo");
        kotlin.jvm.internal.o.g(snsMedia, "snsMedia");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(livePhotoUUId, "livePhotoUUId");
        kotlin.jvm.internal.o.g(workHelper, "workHelper");
        this.f206746a = i16;
        this.f206747b = uploadInfo;
        this.f206748c = livePhotoVideoUploadInfo;
        this.f206749d = snsMedia;
        this.f206750e = callback;
        this.f206751f = livePhotoUUId;
        this.f206752g = z16;
        this.f206753h = workHelper;
        this.f206754i = livePhotoVideoUploadInfo.f410566t;
        this.f206755j = livePhotoVideoUploadInfo.f410567u;
        this.f206756k = livePhotoVideoUploadInfo.f410562p;
        this.f206757l = livePhotoVideoUploadInfo.f410569w;
        this.f206759n = new p(this);
    }

    public static final /* synthetic */ String a(s sVar) {
        SnsMethodCalculate.markStartTimeMs("access$getClientId$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        String str = sVar.f206756k;
        SnsMethodCalculate.markEndTimeMs("access$getClientId$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        return str;
    }

    public static final /* synthetic */ t84 b(s sVar) {
        SnsMethodCalculate.markStartTimeMs("access$getLivePhotoVideoUploadInfo$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        t84 t84Var = sVar.f206748c;
        SnsMethodCalculate.markEndTimeMs("access$getLivePhotoVideoUploadInfo$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        return t84Var;
    }

    public static final /* synthetic */ int c(s sVar) {
        SnsMethodCalculate.markStartTimeMs("access$getLocalId$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        int i16 = sVar.f206746a;
        SnsMethodCalculate.markEndTimeMs("access$getLocalId$p", "com.tencent.mm.plugin.sns.model.upload.livephoto.SnsLivePhotoVideoUpload");
        return i16;
    }
}
