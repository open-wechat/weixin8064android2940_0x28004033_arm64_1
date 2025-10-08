package mf0;

import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import java.util.HashMap;
import qr.w0;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import xu4.a0;

@cv4.b
/* loaded from: classes6.dex */
public class e extends w implements w0 {

    /* renamed from: d */
    public static final Runnable f304724d = new g();

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        boolean z16 = false;
        if ((z.f182626k || tf0.a.a()) && x8.O(qy1.d.g().j("clicfg_plugin_kara_open", "1", false, true), 0) != 0) {
            z16 = true;
        }
        if (!z16) {
            m2.j("MicroMsg.KaraFeatureService", "expt 0", null);
            return;
        }
        m2.j("MicroMsg.KaraFeatureService", "PluginKara execute", null);
        a0 a0Var = wf0.e.f391540a;
        String str = j1.u().h() + "KaraCore.db";
        m2.j("MicroMsg.KaraFeatureService", "pluginKara cacheDbPath = %s", str);
        a0 a0VarB = wf0.e.b();
        HashMap map = new HashMap();
        map.put(1528336687, new e$$a());
        map.put(91360208, new e$$b());
        map.put(275963628, new e$$c());
        if (a0VarB.x(str, map, true, true)) {
            wf0.c.b();
            ((t0) t0.f344539d).p(vf0.e.f381307b.f381304a);
            ((t0) t0.f344539d).p(vf0.c.f381305b.f381304a);
            ((t0) t0.f344539d).p(vf0.d.f381306b.f381304a);
            ((nu4.a) gg0.b.f246811e).b(gg0.b.f246810d);
            u0 u0Var = t0.f344539d;
            Runnable runnable = f304724d;
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.t(runnable, 15000L, null);
        } else {
            m2.e("MicroMsg.KaraFeatureService", "dataDB.initDb fail, cacheDbPath = %s", str);
        }
        pf0.c.f326865a = new f(this);
    }
}
