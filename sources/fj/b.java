package fj;

import com.tencent.mm.advertise.cgi.MagicAdIPCCgiCallbackData;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.l03;
import wq4.m03;

/* loaded from: classes7.dex */
public final class b implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ r f229614a;

    public b(r rVar, e eVar) {
        this.f229614a = rVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66521b;
        r rVar = this.f229614a;
        if (i16 != 0) {
            m2.e("MagicAdCommonFeatureService", "pullAds cgi fail, errCode: " + fVar.f66521b + ", errMsg: " + fVar.f66522c, null);
            if (rVar != null) {
                rVar.a(new MagicAdIPCCgiCallbackData(false, null, Integer.valueOf(fVar.f66521b), 2, null));
            }
        } else {
            l03 l03Var = (l03) fVar.f66523d;
            if (l03Var == null || l03Var.getInteger(1) == 0) {
                m03 m03Var = (m03) l03Var.getCustom(2);
                if (m03Var == null) {
                    m2.e("MagicAdCommonFeatureService", "pullAds cgi success but result is null", null);
                    if (rVar != null) {
                        rVar.a(new MagicAdIPCCgiCallbackData(false, null, null, 6, null));
                    }
                } else {
                    m2.j("MagicAdCommonFeatureService", "pullAds cgi success, size: " + m03Var.getList(3).size(), null);
                    if (rVar != null) {
                        rVar.a(new MagicAdIPCCgiCallbackData(false, ((m03) l03Var.getCustom(2)).toByteArray(), null, 5, null));
                    }
                }
            } else {
                m2.e("MagicAdCommonFeatureService", "cgi resp return error, retCode: " + l03Var.getInteger(1), null);
                if (rVar != null) {
                    rVar.a(new MagicAdIPCCgiCallbackData(false, null, null, 6, null));
                }
            }
        }
        return f0.f319900a;
    }
}
