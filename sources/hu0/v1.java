package hu0;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class v1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f265113a;

    /* renamed from: b, reason: collision with root package name */
    public final String f265114b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f265115c;

    /* renamed from: d, reason: collision with root package name */
    public final long f265116d;

    /* renamed from: e, reason: collision with root package name */
    public long f265117e = -1;

    /* renamed from: f, reason: collision with root package name */
    public final long f265118f;
    public String field_mediaId;
    public long field_totalLen;

    /* renamed from: g, reason: collision with root package name */
    public final int f265119g;

    /* renamed from: h, reason: collision with root package name */
    public final int f265120h;

    /* renamed from: i, reason: collision with root package name */
    public final int f265121i;

    /* renamed from: j, reason: collision with root package name */
    public final int f265122j;

    /* renamed from: k, reason: collision with root package name */
    public final int f265123k;

    /* renamed from: l, reason: collision with root package name */
    public final int f265124l;

    /* renamed from: m, reason: collision with root package name */
    public final int f265125m;

    /* renamed from: n, reason: collision with root package name */
    public final int f265126n;

    /* renamed from: o, reason: collision with root package name */
    public final String f265127o;

    /* renamed from: p, reason: collision with root package name */
    public final int f265128p;

    /* renamed from: q, reason: collision with root package name */
    public final int f265129q;

    /* renamed from: r, reason: collision with root package name */
    public final long f265130r;

    public v1(String str, String str2, String str3, long j16, dm.l lVar) {
        this.f265113a = "";
        this.f265114b = "task_default";
        this.field_totalLen = 0L;
        this.f265116d = 0L;
        this.f265118f = 0L;
        this.f265119g = 0;
        this.f265120h = 0;
        this.f265121i = 0;
        this.f265122j = 0;
        this.f265123k = 0;
        this.f265124l = 0;
        this.f265125m = 0;
        this.f265126n = 0;
        this.f265127o = "";
        this.f265128p = 0;
        this.f265129q = 0;
        this.f265130r = 0L;
        this.f265113a = str;
        this.f265114b = str2;
        this.field_mediaId = str3;
        this.f265115c = lVar.f214948e;
        this.field_totalLen = lVar.field_totalLen;
        this.f265116d = j16;
        this.f265118f = Thread.currentThread().getId();
        this.f265119g = lVar.field_fileType;
        this.f265120h = lVar.field_appType;
        this.f265121i = lVar.field_bzScene;
        this.f265122j = lVar.f214951h;
        this.f265123k = lVar.field_chattype;
        this.f265124l = lVar.field_advideoflag;
        this.f265125m = lVar.field_largesvideo;
        this.f265126n = lVar.field_requestVideoFormat;
        String str4 = lVar.field_snsScene;
        boolean z16 = x8.f182599a;
        this.f265127o = str4 != null ? str4 : "";
        this.f265128p = lVar.K ? 1 : 0;
        this.f265129q = lVar.W;
        this.f265130r = System.currentTimeMillis();
    }

    public String toString() {
        return "CdnTaskReportInfo{cdnCallbackReportId='" + this.f265113a + "', taskName='" + this.f265114b + "', field_mediaId='" + this.field_mediaId + "', isSend=" + this.f265115c + ", field_totalLen=" + this.field_totalLen + ", startTime=" + this.f265116d + ", endTime=" + this.f265117e + ", threadId=" + this.f265118f + ", _FileType=" + this.f265119g + ", _AppType=" + this.f265120h + ", _BzScene=" + this.f265121i + ", _BizType=" + this.f265122j + ", _Chattype=" + this.f265123k + ", _Advideoflag=" + this.f265124l + ", _Largesvideo=" + this.f265125m + ", _RequestVideoFormat=" + this.f265126n + ", _SnsScene='" + this.f265127o + "', _SnsImageDownload=" + this.f265128p + ", _VideoTaskType=" + this.f265129q + ", localTime=" + this.f265130r + '}';
    }
}
