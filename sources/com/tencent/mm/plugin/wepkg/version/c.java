package com.tencent.mm.plugin.wepkg.version;

import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.wepkg.utils.i;
import com.tencent.mm.plugin.wepkg.utils.n;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.g00;

/* loaded from: classes6.dex */
public class c implements i {

    /* renamed from: a */
    public final /* synthetic */ WepkgVersionUpdater$WepkgNetSceneProcessTask f178297a;

    public c(WepkgVersionUpdater$WepkgNetSceneProcessTask wepkgVersionUpdater$WepkgNetSceneProcessTask) {
        this.f178297a = wepkgVersionUpdater$WepkgNetSceneProcessTask;
    }

    @Override // com.tencent.mm.plugin.wepkg.utils.i
    public void a(int i16, int i17, String str, o oVar) {
        com.tencent.mm.protobuf.f fVar;
        if (i16 != 0 || i17 != 0 || (fVar = oVar.f66621b.f66604a) == null) {
            m2.e("MicroMsg.Wepkg.WepkgVersionUpdater", "check wepkg version, cgi failed, errType = %d, errCode = %d, errMsg = %s, rr.resp = %s", Integer.valueOf(i16), Integer.valueOf(i17), str, oVar.f66621b.f66604a);
            g0.INSTANCE.idkeyStat(859L, 16L, 1L, false);
        } else {
            try {
                n.d().postToWorker(new b(this, (g00) fVar));
            } catch (Exception unused) {
                m2.e("MicroMsg.Wepkg.WepkgVersionUpdater", "get checkwepkgversion error", null);
            }
        }
    }
}
