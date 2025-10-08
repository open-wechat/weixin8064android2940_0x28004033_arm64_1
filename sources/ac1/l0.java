package ac1;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.shortlink.WxaShortLinkRiskManager$UploadResult;

/* loaded from: classes6.dex */
public final class l0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ k6 f2339d;

    /* renamed from: e */
    public final /* synthetic */ h7 f2340e;

    /* renamed from: f */
    public final /* synthetic */ String f2341f;

    public l0(k6 k6Var, h7 h7Var, String str) {
        this.f2339d = k6Var;
        this.f2340e = h7Var;
        this.f2341f = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        WxaShortLinkRiskManager$UploadResult wxaShortLinkRiskManager$UploadResult = (WxaShortLinkRiskManager$UploadResult) obj;
        if (wxaShortLinkRiskManager$UploadResult.f83677d) {
            int i16 = this.f2339d.f70472o.f72851g;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.g(21830, true, true, true, this.f2340e.getAppId(), Integer.valueOf(this.f2339d.A1()), Integer.valueOf(i16 != 0 ? i16 != 1 ? i16 != 2 ? 0 : 3 : 2 : 1), this.f2341f, wxaShortLinkRiskManager$UploadResult.f83678e, this.f2340e.f1(), this.f2340e.V0());
        }
    }
}
