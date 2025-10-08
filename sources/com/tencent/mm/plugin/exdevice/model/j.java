package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.storage.e8;
import wq4.s44;
import wq4.u44;

/* loaded from: classes10.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f93378d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f93379e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f93380f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f93381g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f93382h;

    public j(k kVar, String str, int i16, String str2, String str3) {
        this.f93378d = kVar;
        this.f93379e = str;
        this.f93380f = i16;
        this.f93381g = str2;
        this.f93382h = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f93378d;
        com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "send msgid %d", Long.valueOf(kVar.f93399a));
        NetworkDeviceInfo networkDeviceInfo = new NetworkDeviceInfo();
        networkDeviceInfo.f62743d = this.f93379e;
        networkDeviceInfo.f62752p = this.f93380f;
        networkDeviceInfo.f62751o = true;
        s44 s44Var = new s44();
        long j16 = kVar.f93399a;
        com.tencent.mm.modelbase.u0 u0Var = kVar.f93410l;
        if (j16 == -1) {
            e8 e8VarS7 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().S7(this.f93381g);
            u44 u44Var = new u44();
            u44Var.f411314d = (float) e8VarS7.f183341b;
            u44Var.f411315e = (float) e8VarS7.f183342c;
            u44Var.f411316f = e8VarS7.f183343d;
            u44Var.f411317g = e8VarS7.f183344e;
            u44Var.f411318h = e8VarS7.f183345f;
            s44Var.f409590f = u44Var;
            s44Var.f409588d = 2;
            if (kVar.a(s44Var, networkDeviceInfo)) {
                return;
            }
            kVar.b(s44Var, networkDeviceInfo, u0Var);
            return;
        }
        String str = this.f93382h;
        if (str == null) {
            if (!p.b(s44Var, null, j16, kVar.f93400b, "") || kVar.a(s44Var, networkDeviceInfo)) {
                return;
            }
            kVar.b(s44Var, networkDeviceInfo, u0Var);
            return;
        }
        if (!p.b(s44Var, null, j16, kVar.f93400b, str)) {
            com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "genMsg failed", null);
        } else {
            if (kVar.a(s44Var, networkDeviceInfo)) {
                return;
            }
            kVar.b(s44Var, networkDeviceInfo, u0Var);
        }
    }
}
