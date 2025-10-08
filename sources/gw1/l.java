package gw1;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import bv4.w;
import com.tencent.mm.autogen.events.SystemUpgradeFromExptEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.MMFragmentActivity;
import iw1.d0;
import java.util.HashMap;
import rg0.j1;
import vn.w0;
import yy0.k0;
import yy0.l0;

@cv4.b
/* loaded from: classes8.dex */
public class l extends w implements i {

    /* renamed from: e */
    public static final HashMap f256623e;

    /* renamed from: d */
    public final k0[] f256624d = {null};

    static {
        HashMap map = new HashMap();
        f256623e = map;
        map.put(1209385830, new j());
        map.put(-575865227, new k());
        String str = z.f182616a;
    }

    public k0 aa() {
        if (!j1.a()) {
            return null;
        }
        k0[] k0VarArr = this.f256624d;
        if (k0VarArr[0] == null) {
            synchronized (k0VarArr) {
                if (this.f256624d[0] == null) {
                    this.f256624d[0] = l0.a(hashCode(), j1.u().h() + "WxExpt.db", f256623e, true);
                }
            }
        }
        return this.f256624d[0];
    }

    public final void da() {
        if (a3.q()) {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int iH = j1.a() ? j1.b().h() : rg0.m.i();
            boolean z17 = false;
            if (iH != 0) {
                qy1.d.g().getClass();
                r4 r4VarH = r4.H("WxExptConfig");
                if (r4VarH != null) {
                    r4VarH.putInt("expt_uin", iH);
                    z17 = true;
                }
            }
            m2.j("MicroMsg.PluginExpt", "save uin to mmkv uin[%d] save[%b] cost[%d]", Integer.valueOf(iH), Boolean.valueOf(z17), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        m2.j("MicroMsg.PluginExpt", "Plugin expt onAccountInitialized [%d] [%d]", Integer.valueOf(hashCode()), Integer.valueOf(oy1.e.Hb().hashCode()));
        da();
        HashMap map = ry1.a.f350660a;
        ry1.a.f350660a.clear();
        if (vs4.c.a()) {
            m2.j("MicroMsg.ExptServiceShell", "setup", null);
            ry1.a.f350661b.alive();
        }
        py1.i iVar = py1.i.f331828a;
        py1.i.f331832e.alive();
        if (a3.q()) {
            if (!r4.G().getBoolean("expt_set_expt_device_info", false)) {
                r4.G().putString("expt_manufacturer", Build.MANUFACTURER);
                r4.G().putString("expt_model", w0.m());
                r4.G().putInt("expt_osapi", Build.VERSION.SDK_INT);
                r4.G().putBoolean("expt_set_expt_device_info", true);
                return;
            }
            String string = r4.G().getString("expt_manufacturer", "");
            String string2 = r4.G().getString("expt_model", "");
            int i16 = r4.G().getInt("expt_osapi", 0);
            String str = Build.MANUFACTURER;
            String strM = w0.m();
            int i17 = Build.VERSION.SDK_INT;
            boolean z16 = (x8.D0(str, string) && x8.D0(string2, strM) && i16 == i17) ? false : true;
            if (z16) {
                r4.G().putString("expt_manufacturer", str);
                r4.G().putString("expt_model", w0.m());
                r4.G().putInt("expt_osapi", i17);
                new SystemUpgradeFromExptEvent().e();
            }
            m2.j("MicroMsg.PluginExpt", "checkIsDeviceInfoChange [%b] manufacturer[%s] model[%s] osApi[%d] manufacturerFromMMKV[%s] modelFromMMKV[%s] osApiFromMMKV[%d]", Boolean.valueOf(z16), str, strM, Integer.valueOf(i17), string, string2, Integer.valueOf(i16));
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        boolean z16;
        super.onAccountReleased(context);
        m2.j("MicroMsg.PluginExpt", "Plugin expt onAccountRelease [%d] [%d]", Integer.valueOf(hashCode()), Integer.valueOf(oy1.e.Hb().hashCode()));
        py1.i.f331832e.dead();
        if (a3.q()) {
            boolean z17 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            qy1.d.g().getClass();
            r4 r4VarH = r4.H("WxExptConfig");
            if (r4VarH != null) {
                r4VarH.putInt("expt_uin", 0);
                z16 = true;
            } else {
                z16 = false;
            }
            m2.j("MicroMsg.PluginExpt", "reset uin to mmkv uin[%d] save[%b] cost[%d]", 0, Boolean.valueOf(z16), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
        synchronized (this.f256624d) {
            k0 k0Var = this.f256624d[0];
            if (k0Var != null) {
                m2.j("MicroMsg.PluginExpt", "[+] close db, dataDB: %s", k0Var);
                k0Var.A(hashCode());
                this.f256624d[0] = null;
            }
        }
        oy1.e eVarHb = oy1.e.Hb();
        synchronized (eVarHb.f323086d) {
            eVarHb.f323086d[0] = null;
            m2.j("MicroMsg.ExptService", "closeDB, set exptStorage to null.", null);
        }
        synchronized (eVarHb.f323087e) {
            eVarHb.f323087e[0] = null;
            m2.j("MicroMsg.ExptService", "closeDB, set exptKeyMapIdStorage to null.", null);
        }
        hx1.e.a().f265560a.a();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        da();
        Application application = com.tencent.mm.app.z.f51270a.getApplication();
        if (application != null) {
            if (x8.O(sy1.c.b().c(d0.clicfg_weixin_register_mm_life_call, "", false), 0) > 0) {
                application.registerActivityLifecycleCallbacks(com.tencent.mm.plugin.expt.pageflow.l.da());
            }
            application.registerActivityLifecycleCallbacks(ny1.b.aa());
        }
        try {
            ex1.f.a(application);
        } catch (Throwable th6) {
            m2.n("MicroMsg.PluginExpt", th6, "[-] Unexpected exception.", new Object[0]);
        }
        py1.i iVar = py1.i.f331828a;
        MMFragmentActivity.aMonitor = py1.d.f331822b;
    }
}
