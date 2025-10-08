package cm4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rd5.u0;

@cv4.b
/* loaded from: classes6.dex */
public class m extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public de5.c f25329d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.wepkg.utils.g f25330e;

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        m2.j("MicroMsg.WePkg.PluginWePkg", "onAccountInitialized", null);
        u0 u0Var = t0.f344539d;
        l lVar = new l(this);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        this.f25329d = t0Var.z(lVar, 1000L, false);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        m2.j("MicroMsg.WePkg.PluginWePkg", "onAccountRelease", null);
        de5.c cVar = this.f25329d;
        if (cVar != null) {
            cVar.cancel(false);
        }
        com.tencent.mm.plugin.wepkg.utils.g gVar = this.f25330e;
        if (gVar != null) {
            gVar.getClass();
            m2.j("MicroMsg.Wepkg.WepkgListener", "wepkg stop listen", null);
            gVar.f178278c.dead();
            gVar.f178276a.dead();
            gVar.f178277b.dead();
            em4.p pVar = em4.q.f222164a;
            if (pVar != null) {
                try {
                    a3.f181960a.unregisterReceiver(pVar);
                } catch (Exception unused) {
                }
            }
            em4.q.f222164a = null;
            m2.j("MicroMsg.Wepkg.WepkgAutoDownloader", "WepkgAutoDownloader stopListen", null);
            if (com.tencent.mm.plugin.wepkg.utils.n.f178286b != null) {
                synchronized (com.tencent.mm.plugin.wepkg.utils.n.f178285a) {
                    if (com.tencent.mm.plugin.wepkg.utils.n.f178286b != null) {
                        com.tencent.mm.plugin.wepkg.utils.n.f178286b.quit();
                        com.tencent.mm.plugin.wepkg.utils.n.f178286b = null;
                    }
                }
            }
            this.f25330e = null;
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        if (a3.v()) {
            vu2.c.b().a("preload_commlib", new k(this));
        }
        a3.q();
    }
}
