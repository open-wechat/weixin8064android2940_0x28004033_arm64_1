package th4;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.WCTopicSearchShareActionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.r3;
import mh4.e3;
import nt0.kc;
import qo4.n1;
import wq4.be3;
import wq4.ef0;
import wq4.xk5;

/* loaded from: classes9.dex */
public final class i implements n1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f364593a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f364594b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ be3 f364595c;

    public i(k kVar, String str, be3 be3Var) {
        this.f364593a = kVar;
        this.f364594b = str;
        this.f364595c = be3Var;
    }

    @Override // qo4.n1
    public final void a(String str, IEmojiInfo iEmojiInfo, boolean z16, long j16) {
        k kVar = this.f364593a;
        m2.j(kVar.f364600h, "share: " + iEmojiInfo.getMd5() + ", " + z16 + ", shareId:" + j16 + ", currentShareId:" + kVar.f364606q, null);
        if (j16 == kVar.f364606q) {
            String str2 = this.f364594b;
            if (z16) {
                iEmojiInfo.T0(iEmojiInfo.getMd5(), str2 == null ? "" : str2);
                ((com.tencent.mm.view.manager.e) kVar.f364599g).a(str, iEmojiInfo);
            }
            be3 shareContent = this.f364595c;
            kotlin.jvm.internal.o.g(shareContent, "shareContent");
            r3 r3Var = kVar.f364607r;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            kVar.dismiss();
            WCTopicSearchShareActionReportStruct wCTopicSearchShareActionReportStruct = new WCTopicSearchShareActionReportStruct();
            wCTopicSearchShareActionReportStruct.f59235e = kc.e();
            wCTopicSearchShareActionReportStruct.f59234d = 2L;
            wCTopicSearchShareActionReportStruct.f59236f = 2L;
            if (str2 == null) {
                str2 = "";
            }
            wCTopicSearchShareActionReportStruct.f59237g = wCTopicSearchShareActionReportStruct.b("ResultQuery", str2, true);
            ef0 ef0Var = kVar.f364598f;
            wCTopicSearchShareActionReportStruct.f59238h = d3.E4(ef0Var.f398158o) ? 2L : 1L;
            wCTopicSearchShareActionReportStruct.f59239i = wCTopicSearchShareActionReportStruct.b("ShareSceneId", ef0Var.f398158o, true);
            String str3 = shareContent.f395493d.f414430d;
            if (str3 == null) {
                str3 = "";
            }
            wCTopicSearchShareActionReportStruct.f59240j = wCTopicSearchShareActionReportStruct.b("ShareSessionId", str3, true);
            String str4 = shareContent.f395493d.f414431e;
            if (str4 == null) {
                str4 = "";
            }
            wCTopicSearchShareActionReportStruct.f59241k = wCTopicSearchShareActionReportStruct.b("ShareSearchId", str4, true);
            String str5 = shareContent.f395493d.f414432f;
            if (str5 == null) {
                str5 = "";
            }
            wCTopicSearchShareActionReportStruct.f59242l = wCTopicSearchShareActionReportStruct.b("ShareRequestId", str5, true);
            String str6 = shareContent.f395493d.f414435i;
            wCTopicSearchShareActionReportStruct.f59243m = wCTopicSearchShareActionReportStruct.b("ShareDocId", str6 != null ? str6 : "", true);
            xk5 xk5Var = shareContent.f395493d;
            wCTopicSearchShareActionReportStruct.f59245o = xk5Var.f414434h;
            wCTopicSearchShareActionReportStruct.f59244n = xk5Var.f414433g;
            wCTopicSearchShareActionReportStruct.k();
            e3.m(wCTopicSearchShareActionReportStruct);
        }
    }
}
