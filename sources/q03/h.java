package q03;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f332058d;

    public h(i iVar) {
        this.f332058d = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f332058d;
        iVar.getClass();
        lf0.g gVar = new lf0.g();
        gVar.h("type", "minimize");
        gVar.h(TPReportKeys.PlayerStep.PLAYER_REASON, ProviderConstants.API_PATH);
        LiteAppCenter.publishGlobalEvent(iVar.A, 0L, "tasks.addTask", gVar);
    }
}
