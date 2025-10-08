package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import com.tencent.live.TXLivePluginDef;

/* loaded from: classes13.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f90492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f90493e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2 f90494f;

    public k1(o2 o2Var, b bVar, boolean z16) {
        this.f90494f = o2Var;
        this.f90492d = bVar;
        this.f90493e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        o2 o2Var = this.f90494f;
        n2 n2Var = o2Var.f90570n;
        n2 n2Var2 = n2.InRoom;
        b bVar = this.f90492d;
        if (n2Var != n2Var2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceService", "hy: not in room!", null);
            if (bVar != null) {
                bVar.a(-10086, TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND, "not in room", "");
                return;
            }
        }
        o2Var.f90565g.f90540k = this.f90493e;
        if (bVar != null) {
            bVar.a(0, 0, "ok", "");
        }
    }
}
