package mh4;

import com.tencent.mm.autogen.mmdata.rpt.TopStoryRedDotReportClientStruct;
import com.tencent.mm.sdk.platformtools.x8;
import q90.r4;
import r90.m4;

/* loaded from: classes9.dex */
public class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f305024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f305025e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f305026f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f305027g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f305028h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f305029i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f305030m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f305031n;

    public b3(String str, long j16, int i16, int i17, int i18, long j17, String str2, int i19) {
        this.f305024d = str;
        this.f305025e = j16;
        this.f305026f = i16;
        this.f305027g = i17;
        this.f305028h = i18;
        this.f305029i = j17;
        this.f305030m = str2;
        this.f305031n = i19;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = !x8.K0((String) rg0.j1.u().d().l(68377, null)) ? 1 : 0;
        int i17 = 0;
        int iR1 = ((r4) ((m4) bv4.n0.c(m4.class))).aa() != null ? ((com.tencent.mm.plugin.sns.storage.r1) ((r4) ((m4) bv4.n0.c(m4.class))).aa()).r1() : 0;
        if (iR1 > 0) {
            i17 = 2;
        } else {
            iR1 = 0;
            if (i16 > 0) {
                i17 = 1;
            }
        }
        TopStoryRedDotReportClientStruct topStoryRedDotReportClientStruct = new TopStoryRedDotReportClientStruct();
        topStoryRedDotReportClientStruct.f58403d = topStoryRedDotReportClientStruct.b("RedDotId", this.f305024d, true);
        topStoryRedDotReportClientStruct.f58403d = topStoryRedDotReportClientStruct.b("RedDotId", String.valueOf(this.f305025e), true);
        topStoryRedDotReportClientStruct.f58404e = topStoryRedDotReportClientStruct.b("NetType", com.tencent.mm.plugin.websearch.o1.b(), true);
        topStoryRedDotReportClientStruct.f58405f = this.f305026f;
        topStoryRedDotReportClientStruct.f58406g = this.f305027g;
        topStoryRedDotReportClientStruct.f58407h = this.f305028h;
        topStoryRedDotReportClientStruct.f58408i = this.f305029i;
        topStoryRedDotReportClientStruct.f58409j = topStoryRedDotReportClientStruct.b("NotShowReason", this.f305030m, true);
        topStoryRedDotReportClientStruct.f58410k = i17;
        topStoryRedDotReportClientStruct.f58411l = iR1;
        topStoryRedDotReportClientStruct.f58412m = this.f305031n;
        topStoryRedDotReportClientStruct.k();
        topStoryRedDotReportClientStruct.o();
    }
}
