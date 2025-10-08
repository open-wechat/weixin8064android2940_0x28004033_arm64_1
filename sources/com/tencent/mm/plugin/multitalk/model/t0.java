package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes13.dex */
public class t0 {

    /* renamed from: a */
    public e4 f141329a;

    /* renamed from: b */
    public CopyOnWriteArrayList f141330b;

    public t0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.MultiTalkEngine", "init multiTalk engine", null);
        x8.q1((Integer) rg0.j1.u().f345454a.a(1));
    }

    public void a(boolean z16) {
        byte[] bArr = {z16 ? (byte) 1 : (byte) 0};
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MT.MultiTalkEngine", "setEngineHeadsetPlugged, %s", Boolean.valueOf(z16));
        i4.INSTANCE.getClass();
        com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(425, bArr, 1);
        if (!z16) {
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.CTRL_INDEX, bArr, 1);
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.CTRL_INDEX, bArr, 1);
            c(nf1.f.f310832h.k());
        } else {
            if (nf1.f.sa()) {
                com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1.CTRL_INDEX, bArr, 1);
            }
            if (nf1.f.ma()) {
                com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.CTRL_INDEX, bArr, 1);
            }
        }
    }

    public void b(boolean z16) {
        byte[] bArr = new byte[1];
        com.tencent.mm.sdk.platformtools.m2.m("MicroMsg.MT.MultiTalkEngine", "setEngineMicOn, %s", Boolean.valueOf(z16));
        if (z16) {
            bArr[0] = 1;
            i4.INSTANCE.getClass();
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(413, bArr, 1);
        } else {
            bArr[0] = 0;
            i4.INSTANCE.getClass();
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(412, bArr, 1);
        }
    }

    public void c(boolean z16) {
        byte[] bArr = new byte[1];
        com.tencent.mm.sdk.platformtools.m2.m("MicroMsg.MT.MultiTalkEngine", "qipengfeng, setEngineSpeakerOn, %s", Boolean.valueOf(z16));
        if (z16) {
            bArr[0] = 1;
            i4.INSTANCE.getClass();
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(401, bArr, 1);
        } else {
            bArr[0] = 0;
            i4.INSTANCE.getClass();
            com.tencent.mm.plugin.multitalk.ilinkservice.g0.c(402, bArr, 1);
        }
    }

    public void d() {
        e4 e4Var = this.f141329a;
        if (e4Var != null) {
            e4Var.d();
            this.f141329a.quitSafely();
            this.f141329a.removeCallbacksAndMessages(null);
        }
    }
}
