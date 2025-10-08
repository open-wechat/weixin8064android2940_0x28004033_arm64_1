package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import com.tencent.live.TXLivePluginDef;

/* loaded from: classes13.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f90500d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f90501e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2 f90502f;

    public l1(o2 o2Var, b bVar, boolean z16) {
        this.f90502f = o2Var;
        this.f90500d = bVar;
        this.f90501e = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalStateException {
        if (this.f90502f.f90570n != n2.InRoom) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceService", "hy: not in room!", null);
            b bVar = this.f90500d;
            if (bVar != null) {
                bVar.a(-10086, TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND, "not in room", "");
                return;
            }
        }
        o oVar = this.f90502f.f90565g;
        boolean z16 = this.f90501e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioMgr", "set record mute from %b to %b", Boolean.valueOf(oVar.f90541l), Boolean.valueOf(z16));
        boolean z17 = oVar.f90541l;
        oVar.f90541l = z16;
        o2 o2Var = o2.INSTANCE;
        o2Var.getClass();
        boolean zK = true;
        Object[] objArr = new Object[1];
        objArr[0] = z16 ? "mute" : "unMute";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "hy: onMicMute %s", objArr);
        o2Var.m(new q1(o2Var, z16));
        if (z17 != z16) {
            if (z16) {
                if (oVar.f90531b != null) {
                    boolean zL = oVar.f90531b.l();
                    oVar.f90531b = null;
                    g0.b(402, new byte[1], 1);
                    zK = zL;
                }
                if (!zK) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceAudioMgr", "Failed to stop recorder", null);
                }
            } else {
                if (oVar.f90531b == null) {
                    oVar.a();
                    zK = oVar.f90531b.k();
                }
                if (!zK) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceAudioMgr", "Failed to start record", null);
                }
            }
        }
        b bVar2 = this.f90500d;
        if (bVar2 != null) {
            if (zK) {
                bVar2.a(0, 0, "ok", "");
            } else {
                bVar2.a(-10086, -15, "set mute failed", "");
            }
        }
    }
}
