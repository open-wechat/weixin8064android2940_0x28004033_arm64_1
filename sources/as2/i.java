package as2;

import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyAcceptUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;

/* loaded from: classes13.dex */
public final class i implements l3 {

    /* renamed from: a */
    public final /* synthetic */ ForceNotifyAcceptUI f8942a;

    public i(ForceNotifyAcceptUI forceNotifyAcceptUI) {
        this.f8942a = forceNotifyAcceptUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        h hVar = ForceNotifyAcceptUI.f129133g;
        ForceNotifyAcceptUI forceNotifyAcceptUI = this.f8942a;
        if (hVar != null) {
            cs2.a aVar = (cs2.a) hVar;
            boolean zYa = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ya(aVar.f205718b);
            m2.s("MicroMsg.ForceNotifyPermissionUtil", "checkPermission cancel, ok:" + zYa, null);
            if (forceNotifyAcceptUI != null) {
                forceNotifyAcceptUI.finish();
            }
            aVar.f205717a.a(zYa);
        }
        ForceNotifyAcceptUI.f129133g = null;
        forceNotifyAcceptUI.finish();
    }
}
