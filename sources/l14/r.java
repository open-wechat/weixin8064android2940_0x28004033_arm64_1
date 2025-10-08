package l14;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import bv4.n0;
import com.tencent.mm.plugin.sport.model.SportForegroundService;
import com.tencent.mm.plugin.zero.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.q2;
import com.tencent.mm.vfs.w6;
import rg0.j1;

@cv4.b(dependencies = {n1.class})
/* loaded from: classes14.dex */
public class r extends bv4.w implements m {

    /* renamed from: g */
    public com.tencent.mm.plugin.sport.model.m f295127g;

    /* renamed from: d */
    public final com.tencent.mm.plugin.sport.model.d[] f295124d = {null};

    /* renamed from: e */
    public final com.tencent.mm.plugin.sport.model.f[] f295125e = {null};

    /* renamed from: f */
    public final com.tencent.mm.plugin.sport.model.s f295126f = new o(this);

    /* renamed from: h */
    public final BroadcastReceiver f295128h = new q(this);

    public com.tencent.mm.plugin.sport.model.d aa() {
        if (this.f295124d[0] == null && j1.a()) {
            synchronized (this.f295124d) {
                com.tencent.mm.plugin.sport.model.d[] dVarArr = this.f295124d;
                if (dVarArr[0] == null) {
                    dVarArr[0] = new com.tencent.mm.plugin.sport.model.d();
                }
            }
        }
        return this.f295124d[0];
    }

    public com.tencent.mm.plugin.sport.model.f da() {
        if (this.f295125e[0] == null && j1.a()) {
            synchronized (this.f295125e) {
                com.tencent.mm.plugin.sport.model.f[] fVarArr = this.f295125e;
                if (fVarArr[0] == null) {
                    fVarArr[0] = new com.tencent.mm.plugin.sport.model.f();
                }
            }
        }
        return this.f295125e[0];
    }

    public com.tencent.mm.plugin.sport.model.m fa() {
        if (a3.s() && this.f295127g == null) {
            this.f295127g = new com.tencent.mm.plugin.sport.model.m();
        }
        return this.f295127g;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        aa();
        da();
        com.tencent.mm.plugin.sport.model.s sVar = this.f295126f;
        com.tencent.mm.plugin.sport.model.t.f161927d = sVar;
        o oVar = (o) sVar;
        oVar.getClass();
        if (j1.a()) {
            oVar.f295121a.aa().b();
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.tencent.mm.plugin.sport.uploadstep");
        boolean zA = eo.h.a(33);
        BroadcastReceiver broadcastReceiver = this.f295128h;
        if (zA) {
            a3.f181960a.registerReceiver(broadcastReceiver, intentFilter);
        } else {
            a3.f181960a.registerReceiver(broadcastReceiver, intentFilter, 4);
        }
        rn0.r.f347531a.add(new n(this));
        if (j1.a()) {
            ((r) n0.c(r.class)).aa().c(com.tencent.mm.plugin.sport.model.t.c().toString());
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        a3.f181960a.unregisterReceiver(this.f295128h);
        com.tencent.mm.plugin.sport.model.t.f161927d = null;
        synchronized (this.f295124d) {
            com.tencent.mm.plugin.sport.model.d dVar = this.f295124d[0];
            if (dVar != null) {
                dVar.f161888a.b();
                if (dVar.f161889b != null) {
                    j1.d().d(dVar.f161889b);
                }
                this.f295124d[0] = null;
            }
        }
        synchronized (this.f295125e) {
            com.tencent.mm.plugin.sport.model.f fVar = this.f295125e[0];
            if (fVar != null) {
                if (fVar.f161893a != null) {
                    j1.d().d(fVar.f161893a);
                }
                this.f295125e[0] = null;
            }
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        com.tencent.mm.plugin.sport.model.u uVar;
        com.tencent.mm.plugin.sport.model.u uVar2;
        String str;
        if (a3.s()) {
            com.tencent.mm.plugin.sport.model.z zVar = com.tencent.mm.plugin.sport.model.z.f161938a;
            String str2 = com.tencent.mm.plugin.sport.model.z.f161940c;
            if (w6.k(str2)) {
                try {
                    uVar = new com.tencent.mm.plugin.sport.model.u(str2);
                } catch (OutOfMemoryError e16) {
                    m2.n("MicroMsg.Sport.SportKvStorage", e16, "", new Object[0]);
                    String str3 = com.tencent.mm.plugin.sport.model.z.f161940c;
                    w6.h(str3);
                    uVar = new com.tencent.mm.plugin.sport.model.u(str3);
                }
                com.tencent.mm.plugin.sport.model.x xVar = new com.tencent.mm.plugin.sport.model.x();
                xVar.f161930a = uVar.d(202, 0L) * 10000;
                xVar.f161935f = uVar.d(201, 0L);
                xVar.f161934e = uVar.d(203, 0L);
                xVar.f161931b = uVar.d(204, 0L);
                xVar.f161933d = uVar.d(209, 0L);
                xVar.f161936g = xVar.f161935f;
                xVar.f161932c = xVar.f161931b;
                zVar.c().A("KEY_STEP_DETAIL_INFO", xVar.toString());
                String str4 = com.tencent.mm.plugin.sport.model.z.f161940c;
                w6.h(str4);
                m2.j("MicroMsg.Sport.SportKvStorage", "compat first file:" + str4 + " detailInfo:" + xVar, null);
            }
            String str5 = com.tencent.mm.plugin.sport.model.z.f161941d;
            if (w6.k(str5)) {
                try {
                    uVar2 = new com.tencent.mm.plugin.sport.model.u(str5);
                } catch (OutOfMemoryError e17) {
                    m2.n("MicroMsg.Sport.SportKvStorage", e17, "", new Object[0]);
                    String str6 = com.tencent.mm.plugin.sport.model.z.f161941d;
                    w6.h(str6);
                    uVar2 = new com.tencent.mm.plugin.sport.model.u(str6);
                }
                str = "";
                synchronized (uVar2) {
                    if (uVar2.i()) {
                        q2 q2Var = uVar2.f183643i;
                        str = q2Var.c(301, "") instanceof String ? (String) q2Var.c(301, "") : "";
                    } else {
                        try {
                            Object objA = uVar2.a(301);
                            if (objA instanceof String) {
                                str = (String) objA;
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                com.tencent.mm.plugin.sport.model.x xVar2 = new com.tencent.mm.plugin.sport.model.x();
                kotlin.jvm.internal.o.d(str);
                xVar2.a(str);
                zVar.c().A("KEY_STEP_DETAIL_INFO", xVar2.toString());
                String str7 = com.tencent.mm.plugin.sport.model.z.f161941d;
                w6.h(str7);
                m2.j("MicroMsg.Sport.SportKvStorage", "compat second file:" + str7 + " detailInfo:" + xVar2, null);
            }
        }
        if (!a3.q() && a3.s()) {
            SportForegroundService.a();
        }
    }
}
