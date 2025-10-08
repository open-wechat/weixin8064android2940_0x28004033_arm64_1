package fj;

import com.tencent.mm.advertise.cgi.MagicAdIPCCgiReportData;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.cv4;

/* loaded from: classes7.dex */
public final class d implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MagicAdIPCCgiReportData f229616a;

    public d(MagicAdIPCCgiReportData magicAdIPCCgiReportData) {
        this.f229616a = magicAdIPCCgiReportData;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66521b != 0) {
            m2.e("MagicAdCommonFeatureService", "reportAd(pay) cgi fail, errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c, null);
        } else {
            cv4 cv4Var = (cv4) fVar.f66523d;
            if (cv4Var == null || cv4Var.getInteger(1) == 0) {
                m2.j("MagicAdCommonFeatureService", "reportAd(pay) cgi success, aid: " + this.f229616a.f50509e, null);
            } else {
                m2.e("MagicAdCommonFeatureService", "reportAd(pay) cgi resp return error, retCode: " + cv4Var.getInteger(1), null);
            }
        }
        return f0.f319900a;
    }
}
