package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.live.TXLivePluginDef;

/* loaded from: classes13.dex */
public class l3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f140888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f140889e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i4 f140890f;

    public l3(i4 i4Var, b bVar, boolean z16) {
        this.f140890f = i4Var;
        this.f140888d = bVar;
        this.f140889e = z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        byte b16;
        i4 i4Var = this.f140890f;
        int i16 = i4Var.f140832n;
        b bVar = this.f140888d;
        if (i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkService", "hy: not in room!", null);
            if (bVar != null) {
                bVar.a(-10086, TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND, "not in room", "");
                return;
            }
        }
        s sVar = i4Var.f140824g;
        boolean z16 = this.f140889e;
        if (sVar.f140959b != null) {
            sVar.f140959b.n(z16);
            b16 = true;
        } else {
            b16 = false;
        }
        Object[] objArr = new Object[1];
        objArr[0] = z16 ? "mute" : "unMute";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "hy: setMuteRecord call switchAV %s", objArr);
        boolean z17 = !z16;
        i4Var.M1 = z17;
        g0.f140784c.SwitchAV(z17 ? 1 : 0, i4Var.f140835p0 ? 1 : 0, i4Var.f140852x0);
        if (bVar != null) {
            if (b16 == true) {
                bVar.a(0, 0, "ok", "");
            } else {
                bVar.a(-10086, -15, "set mute failed", "");
            }
        }
    }
}
