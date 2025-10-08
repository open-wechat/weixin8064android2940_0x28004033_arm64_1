package gx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f256816a;

    /* renamed from: b, reason: collision with root package name */
    public final int f256817b;

    /* renamed from: c, reason: collision with root package name */
    public final String f256818c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f256819d;

    /* renamed from: e, reason: collision with root package name */
    public j f256820e;

    /* renamed from: f, reason: collision with root package name */
    public final String f256821f;

    /* renamed from: g, reason: collision with root package name */
    public int f256822g;

    /* renamed from: h, reason: collision with root package name */
    public final JSONObject f256823h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f256824i;

    /* renamed from: j, reason: collision with root package name */
    public final k f256825j;

    /* renamed from: k, reason: collision with root package name */
    public final k f256826k;

    /* renamed from: l, reason: collision with root package name */
    public final k f256827l;

    /* renamed from: m, reason: collision with root package name */
    public final k f256828m;

    /* renamed from: n, reason: collision with root package name */
    public final k f256829n;

    /* renamed from: o, reason: collision with root package name */
    public long f256830o;

    /* renamed from: p, reason: collision with root package name */
    public String f256831p;

    public a(String mediaId, int i16, String fromScene, boolean z16, j stage, String str) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(fromScene, "fromScene");
        kotlin.jvm.internal.o.g(stage, "stage");
        this.f256816a = mediaId;
        this.f256817b = i16;
        this.f256818c = fromScene;
        this.f256819d = z16;
        this.f256820e = stage;
        this.f256821f = str;
        this.f256822g = -1;
        this.f256823h = new JSONObject();
        this.f256825j = new k(0, 0, 0, 7, null);
        this.f256826k = new k(0, 0, 0, 7, null);
        this.f256827l = new k(0, 0, 0, 7, null);
        this.f256828m = new k(0, 0, 0, 7, null);
        this.f256829n = new k(0, 0, 0, 7, null);
        this.f256831p = "";
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getMediaId", "com.tencent.mm.plugin.sns.report.Data");
        SnsMethodCalculate.markEndTimeMs("getMediaId", "com.tencent.mm.plugin.sns.report.Data");
        return this.f256816a;
    }

    public final j b() {
        SnsMethodCalculate.markStartTimeMs("getStage", "com.tencent.mm.plugin.sns.report.Data");
        j jVar = this.f256820e;
        SnsMethodCalculate.markEndTimeMs("getStage", "com.tencent.mm.plugin.sns.report.Data");
        return jVar;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.report.Data");
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.report.Data");
            return false;
        }
        boolean zB = kotlin.jvm.internal.o.b(((a) obj).f256816a, this.f256816a);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.report.Data");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.report.Data");
        int iHashCode = ((((((((this.f256816a.hashCode() * 31) + Integer.hashCode(this.f256817b)) * 31) + this.f256818c.hashCode()) * 31) + Boolean.hashCode(this.f256819d)) * 31) + this.f256820e.hashCode()) * 31;
        String str = this.f256821f;
        int iHashCode2 = iHashCode + (str == null ? 0 : str.hashCode());
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.report.Data");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.report.Data");
        String str = "mediaId:" + this.f256816a + ", requestType:" + this.f256817b + ", from:" + this.f256818c + ", batchDownload:" + this.f256819d + ", stage:" + this.f256820e + ", stageCost:" + this.f256823h + ", startImageLoaderQueueSize:" + this.f256828m.a() + ", finishedImageLoaderQueueSize:" + this.f256829n.a() + ", enqueueQueueSize:" + this.f256825j + ", startDownloadQueueSize:" + this.f256826k + ", callbackUIQueueSize:" + this.f256827l + ", cdnRet:" + this.f256822g + ", isAd:" + this.f256824i + ", session:" + this.f256831p + " snsId:" + this.f256821f;
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.report.Data");
        return str;
    }
}
