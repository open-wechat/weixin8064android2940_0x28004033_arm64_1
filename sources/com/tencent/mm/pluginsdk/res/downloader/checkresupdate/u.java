package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public final class u extends com.tencent.mm.pluginsdk.res.downloader.model.x {
    public u(t tVar) {
        super(tVar);
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.x, com.tencent.mm.pluginsdk.res.downloader.model.i
    public boolean b(long j16) {
        return super.b(j16);
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.x
    public com.tencent.mm.pluginsdk.res.downloader.model.v g(com.tencent.mm.pluginsdk.res.downloader.model.t tVar) throws Throwable {
        t tVar2 = (t) this.f179389d;
        tVar2.getClass();
        String strB = tVar2.b();
        String str = tVar2.f179337m;
        if (tVar2.f179339o) {
            String strQ = w6.q(tVar2.b());
            boolean z16 = x8.f182599a;
            if (strQ == null) {
                strQ = "";
            }
            if (strQ.equals(str)) {
                m2.j("MicroMsg.ResDownloader.CheckResUpdateNetworkRequestHandler", "file already cached and valid, send complete status", null);
                return new com.tencent.mm.pluginsdk.res.downloader.model.v(tVar2, 2, up4.a.f(strB), (String) null);
            }
        }
        if (!x8.M0(((t) this.f179389d).f179338n) && up4.a.i(((t) this.f179389d).b(), ((t) this.f179389d).f179338n)) {
            String strQ2 = w6.q(((t) this.f179389d).b());
            if ((strQ2 != null ? strQ2 : "").equals(((t) this.f179389d).f179337m)) {
                com.tencent.mm.pluginsdk.res.downloader.model.k kVar = this.f179389d;
                return new com.tencent.mm.pluginsdk.res.downloader.model.v((com.tencent.mm.pluginsdk.res.downloader.model.u) kVar, 2, up4.a.f(((t) kVar).b()), (String) null);
            }
        }
        com.tencent.mm.pluginsdk.res.downloader.model.v vVarG = super.g(tVar);
        m2.j("MicroMsg.ResDownloader.CheckResUpdateNetworkRequestHandler", "%s: network get over, received response = " + vVarG, tVar2.f179413a);
        if (vVarG == null) {
            return new com.tencent.mm.pluginsdk.res.downloader.model.v("CheckResUpdate", f(), a(), e(), 0L, "", 3, new tp4.e());
        }
        if (vVarG.f179430g == 2) {
            if (x8.K0(((t) this.f179389d).f179337m) || !((t) this.f179389d).f179337m.equals(w6.q(e()))) {
                m2.j("MicroMsg.ResDownloader.CheckResUpdateNetworkRequestHandler", "%s: file invalid, md5 not match", tVar2.f179413a);
                return new com.tencent.mm.pluginsdk.res.downloader.model.v("CheckResUpdate", f(), a(), e(), vVarG.f179427d, vVarG.f179428e, 3, new tp4.c());
            }
            m2.j("MicroMsg.ResDownloader.CheckResUpdateNetworkRequestHandler", "%s: file valid, md5 ok", tVar2.f179413a);
        }
        return vVarG;
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.i
    public String getGroupId() {
        return "CheckResUpdate";
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.model.x, com.tencent.mm.pluginsdk.res.downloader.model.i
    public boolean retry() {
        boolean zRetry = super.retry();
        com.tencent.mm.pluginsdk.res.downloader.model.k kVar = this.f179389d;
        if (zRetry) {
            e0.a(((t) kVar).f179336l, 12L);
            return true;
        }
        e0.a(((t) kVar).f179336l, 27L);
        return false;
    }
}
