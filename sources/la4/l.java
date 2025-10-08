package la4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.o1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f297033d;

    public l(m mVar) {
        this.f297033d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.Updater.PluginUpdater", "checkMMDiffBoostInstall, have tinker update.", null);
        m mVar = this.f297033d;
        o1.d(mVar.f297035e, mVar.f297034d.f396245e, null, false);
        fy2.f.k(mVar.f297034d.f396257t == 4 ? 129 : 130);
        g0.INSTANCE.idkeyStat(614L, mVar.f297034d.f396257t != 4 ? 130 : 129, 1L, false);
    }
}
