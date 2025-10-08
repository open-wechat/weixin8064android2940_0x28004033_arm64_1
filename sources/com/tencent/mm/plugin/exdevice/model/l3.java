package com.tencent.mm.plugin.exdevice.model;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@cv4.b
/* loaded from: classes10.dex */
public class l3 extends bv4.w {

    /* renamed from: d */
    public zv1.c f93428d;

    /* renamed from: e */
    public zv1.g f93429e;

    /* renamed from: f */
    public zv1.e f93430f;

    /* renamed from: g */
    public wv1.d f93431g;

    /* renamed from: h */
    public tm3.b f93432h;

    /* renamed from: i */
    public wv1.a f93433i;

    /* renamed from: m */
    public wv1.b f93434m;

    /* renamed from: n */
    public wv1.e f93435n;

    /* renamed from: o */
    public o0 f93436o;

    /* renamed from: p */
    public d0 f93437p;

    /* renamed from: q */
    public uv1.c f93438q;

    /* renamed from: r */
    public uv1.a f93439r;

    /* renamed from: s */
    public tv1.b f93440s;

    /* renamed from: v */
    public d1 f93443v;

    /* renamed from: t */
    public vu0.a f93441t = null;

    /* renamed from: u */
    public wu0.g f93442u = null;

    /* renamed from: w */
    public final com.tencent.mm.network.s0 f93444w = new g3(this);

    /* renamed from: x */
    public final ht4.x0 f93445x = new j3(this);

    public static zv1.d Ba(long j16) {
        Cursor cursorK = Ca().f447619d.k("HardIotCdnInfo", null, "msgid=?", new String[]{String.valueOf(j16)}, null, null, null, 2);
        if (cursorK == null) {
            return null;
        }
        if (cursorK.moveToFirst()) {
            zv1.d dVar = new zv1.d();
            dVar.convertFrom(cursorK);
            cursorK.close();
            return dVar;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.HardIotCdnInfoStorage", "get null with msgId:" + j16, null);
        cursorK.close();
        return null;
    }

    public static zv1.e Ca() {
        rg0.j1.b().c();
        if (da().f93430f == null) {
            da().f93430f = new zv1.e(rg0.j1.u().f345459f);
        }
        return da().f93430f;
    }

    public static zv1.g Fa() {
        rg0.j1.b().c();
        if (da().f93429e == null) {
            da().f93429e = new zv1.g(rg0.j1.u().f345459f);
        }
        return da().f93429e;
    }

    public static wv1.e Ia() {
        rg0.j1.b().c();
        if (da().f93435n == null) {
            da().f93435n = new wv1.e(rg0.j1.u().f345459f);
        }
        return da().f93435n;
    }

    public static uv1.c Ka() {
        if (da().f93438q == null) {
            da().f93438q = new uv1.c();
        }
        return da().f93438q;
    }

    public static wv1.d Ma() {
        rg0.j1.b().c();
        if (da().f93431g == null) {
            da().f93431g = new wv1.d(rg0.j1.u().f345459f);
        }
        return da().f93431g;
    }

    public static uv1.a Na() {
        if (da().f93439r == null) {
            da().f93439r = new uv1.a();
        }
        return da().f93439r;
    }

    public static tm3.b Pa() {
        rg0.j1.b().c();
        if (da().f93432h == null) {
            da().f93432h = new tm3.b(rg0.j1.u().f345459f);
        }
        return da().f93432h;
    }

    public static wv1.b aa() {
        rg0.j1.b().c();
        if (da().f93434m == null) {
            da().f93434m = new wv1.b(rg0.j1.u().f345459f);
        }
        return da().f93434m;
    }

    public static l3 da() {
        return (l3) bv4.n0.c(l3.class);
    }

    public static d0 fa() {
        if (da().f93437p == null) {
            da().f93437p = new d0();
        }
        return da().f93437p;
    }

    public static o0 ga() {
        if (da().f93436o == null) {
            da().f93436o = new o0();
        }
        return da().f93436o;
    }

    public static d1 ma() {
        if (da().f93443v == null) {
            da().f93443v = new d1();
        }
        return da().f93443v;
    }

    public static wv1.a sa() {
        rg0.j1.b().c();
        if (da().f93433i == null) {
            da().f93433i = new wv1.a(rg0.j1.u().f345459f);
        }
        return da().f93433i;
    }

    public static zv1.c ya() {
        rg0.j1.b().c();
        if (da().f93428d == null) {
            da().f93428d = new zv1.c(rg0.j1.u().f345459f);
        }
        return da().f93428d;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SubCoreExDevice", "onAccountPostReset", null);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().a(this.f93445x);
        mv1.s sVarA = mv1.s.a();
        sVarA.getClass();
        rg0.j1.n().f345592b.a(538, sVarA);
        ga().f93471e.alive();
        ga().f93472f.alive();
        ga().f93473g.alive();
        ga().f93492z.alive();
        ga().f93470d.alive();
        ga().f93469c.alive();
        ga().f93474h.alive();
        ga().f93475i.alive();
        ((tq.c) com.tencent.mm.sdk.event.q.f181913a.a(tq.c.class)).A3(rg0.j1.b().f345549g, "MicroMsg.exdevice.SubCoreExDevice", ga().f93476j);
        ga().A.alive();
        ga().f93477k.alive();
        ga().f93478l.alive();
        ga().f93479m.alive();
        ga().f93480n.alive();
        ga().f93482p.alive();
        ga().f93481o.alive();
        ga().f93486t.alive();
        ga().f93484r.alive();
        ga().f93485s.alive();
        ga().f93487u.alive();
        ga().B.alive();
        ga().C.alive();
        ga().f93483q.alive();
        ga().f93488v.alive();
        ga().f93489w.alive();
        ga().f93490x.alive();
        ga().f93491y.alive();
        ga().L.alive();
        ga().M.alive();
        ga().N.alive();
        ga().P.alive();
        ga().O.alive();
        ga().D.alive();
        ga().F.alive();
        ga().E.alive();
        ga().G.alive();
        ga().H.alive();
        ga().f93466J.alive();
        ga().K.alive();
        ga().I.alive();
        ga().Q.alive();
        if (eo.h.c(19)) {
            try {
                x3.i(new k3(this), 30000L);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.SubCoreExDevice", "[hakon][step] exception in deviceFeaturesKVStat, %s", e16.getMessage());
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.SubCoreExDevice", e16, "", new Object[0]);
            }
        }
        ((sm3.l) ((mm3.e) bv4.n0.c(mm3.e.class))).aa();
        rg0.j1.n().a(this.f93444w);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SubCoreExDevice", "onAccountRelease", null);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this.f93445x);
        ga().f93471e.dead();
        ga().f93472f.dead();
        ga().f93473g.dead();
        ga().f93492z.dead();
        ga().B.dead();
        ga().f93470d.dead();
        ga().f93469c.dead();
        ga().f93474h.dead();
        ga().f93475i.dead();
        ga().A.dead();
        ga().L.dead();
        ga().M.dead();
        ga().N.dead();
        ga().P.dead();
        ga().O.dead();
        ga().D.dead();
        ga().F.dead();
        ga().G.dead();
        ga().H.dead();
        ga().f93466J.dead();
        ga().K.dead();
        ga().I.dead();
        ga().f93479m.dead();
        ga().Q.dead();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSharePreferencesManager", "releaseAllSharePreferences", null);
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("exdevice_pref", 0);
        if (sharedPreferences == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSharePreferencesManager", "null == sp", null);
        } else if (!sharedPreferences.edit().clear().commit()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSharePreferencesManager", "sp.edit().clear().commit() Failed!!!", null);
        }
        r4 r4VarH = r4.H("exdevice_kv");
        if (r4VarH != null) {
            r4VarH.clear();
        }
        yv1.w wVarA = yv1.h1.a();
        wVarA.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceInfoManager", "delAllDeviceAuthFlag", null);
        HashMap map = wVarA.f439997a;
        if (map == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceInfoManager", "null == exdeviceInfoList", null);
        } else {
            for (Map.Entry entry : map.entrySet()) {
                yv1.v vVar = (yv1.v) entry.getValue();
                vVar.f439991f = false;
                entry.setValue(vVar);
            }
        }
        mv1.s sVarA = mv1.s.a();
        sVarA.getClass();
        rg0.j1.n().f345592b.s(538, sVarA);
        mv1.s.f307316g = null;
        ga().f93477k.dead();
        ga().f93478l.dead();
        da();
        HashMap map2 = fa().f93322c;
        if (map2 != null && !map2.isEmpty()) {
            Iterator it = map2.entrySet().iterator();
            while (it.hasNext()) {
                ((e4) ((Map.Entry) it.next()).getValue()).d();
            }
            map2.clear();
        }
        if (da().f93438q != null) {
            uv1.c cVar = da().f93438q;
            cVar.getClass();
            rg0.j1.n().f345592b.s(1042, cVar);
            rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.auth.v1.CTRL_INDEX, cVar);
            rg0.j1.n().f345592b.s(1043, cVar);
            rg0.j1.n().f345592b.s(1040, cVar);
        }
        if (da().f93441t != null) {
            da().f93441t.c();
        }
        ((sm3.l) ((mm3.e) bv4.n0.c(mm3.e.class))).Ca();
        rg0.j1.n().d(this.f93444w);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SubCoreExDevice", "onCreate: ", null);
        if (this.f93437p == null) {
            this.f93437p = new d0();
        }
        if (this.f93436o == null) {
            this.f93436o = new o0();
        }
        ProcessExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new h3(this));
    }
}
