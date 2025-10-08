package fj;

import com.tencent.mm.advertise.cgi.MagicAdIPCCgiReportData;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.ed5;

/* loaded from: classes7.dex */
public final class c implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MagicAdIPCCgiReportData f229615a;

    public c(MagicAdIPCCgiReportData magicAdIPCCgiReportData) {
        this.f229615a = magicAdIPCCgiReportData;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66521b != 0) {
            m2.e("MagicAdCommonFeatureService", "report cgi fail, errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c, null);
        } else {
            ed5 ed5Var = (ed5) fVar.f66523d;
            if (ed5Var == null || ed5Var.getInteger(1) == 0) {
                m2.j("MagicAdCommonFeatureService", "report cgi success, aid: " + this.f229615a.f50509e, null);
            } else {
                m2.e("MagicAdCommonFeatureService", "report cgi resp return error, retCode: " + ed5Var.getInteger(1), null);
            }
        }
        return f0.f319900a;
    }
}
