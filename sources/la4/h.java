package la4;

import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import oa4.x;

/* loaded from: classes9.dex */
public class h implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TinkerSyncResponse f297029a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f297030b;

    public h(o oVar, TinkerSyncResponse tinkerSyncResponse, boolean z16) {
        this.f297029a = tinkerSyncResponse;
        this.f297030b = z16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        m2.j("MicroMsg.Updater.PluginUpdater", "onDialogClick HdiffApk %s", Boolean.valueOf(z16));
        boolean z17 = this.f297030b;
        if (!z16) {
            fy2.f.k(z17 ? 109 : ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL);
            g0.INSTANCE.idkeyStat(614L, z17 ? 109L : 309L, 1L, false);
        } else {
            x.f317587a.h(this.f297029a);
            fy2.f.k(z17 ? 110 : 310);
            g0.INSTANCE.idkeyStat(614L, z17 ? 110L : 310L, 1L, false);
        }
    }
}
