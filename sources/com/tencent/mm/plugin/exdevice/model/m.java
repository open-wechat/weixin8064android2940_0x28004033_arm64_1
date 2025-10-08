package com.tencent.mm.plugin.exdevice.model;

import android.os.Looper;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o3 f93446d;

    /* renamed from: e */
    public final /* synthetic */ o f93447e;

    public m(o oVar, o3 o3Var) {
        this.f93447e = oVar;
        this.f93446d = o3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f93447e;
        boolean z16 = true;
        if (oVar.f93461a == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.exdevice.ExDeviceTaskService", "dispathcer is null, now try to reset it", null);
            if (oVar.f93462b != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExDeviceTaskService", "prepare dispatcher is not null. not prepare it", null);
                d0 d0Var = ((t) oVar.f93462b).f93520a;
                if (d0Var.f93320a == null) {
                    yv1.r rVar = new yv1.r();
                    d0Var.f93320a = rVar;
                    rVar.f439963d = null;
                }
                d0Var.f93320a.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
                new e4(Looper.getMainLooper(), (d4) new l(oVar), true).c(100L, 100L);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExDeviceTaskService", "prepare dispatcher is null", null);
            }
            z16 = false;
        }
        o3 o3Var = this.f93446d;
        if (z16) {
            o3Var.a(oVar.f93461a, oVar);
        } else {
            oVar.f93463c.add(o3Var);
        }
    }
}
