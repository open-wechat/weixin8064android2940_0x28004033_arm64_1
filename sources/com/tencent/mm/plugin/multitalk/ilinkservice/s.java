package com.tencent.mm.plugin.multitalk.ilinkservice;

import com.tencent.mm.plugin.multitalk.ilinkservice.i4;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.n40;
import wq4.pa0;

/* loaded from: classes13.dex */
public class s {

    /* renamed from: a */
    public final t f140958a;

    /* renamed from: b */
    public volatile wk.w f140959b;

    /* renamed from: c */
    public final p f140960c;

    /* renamed from: d */
    public r73.a f140961d;

    /* renamed from: e */
    public int f140962e = 1;

    /* renamed from: f */
    public int f140963f = 92;

    /* renamed from: g */
    public int f140964g = 1;

    /* renamed from: h */
    public final Object f140965h = new Object();

    /* renamed from: i */
    public int f140966i = 0;

    /* renamed from: j */
    public int f140967j = 1;

    /* renamed from: k */
    public long f140968k = 0;

    /* renamed from: l */
    public int f140969l;

    /* renamed from: m */
    public int f140970m;

    /* renamed from: n */
    public int f140971n;

    /* renamed from: o */
    public int f140972o;

    /* renamed from: p */
    public int f140973p;

    /* renamed from: q */
    public int f140974q;

    /* renamed from: r */
    public final wk.v f140975r;

    public s(c0 c0Var) {
        int i16 = v2protocal.f166766c2;
        this.f140969l = i16;
        this.f140970m = 1;
        this.f140971n = 20;
        this.f140972o = i16;
        this.f140973p = 1;
        this.f140974q = 20;
        this.f140975r = new q(this);
        this.f140961d = new r73.a();
        com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J = this.f140961d;
        this.f140960c = new p();
        this.f140958a = new t();
    }

    public int a() {
        com.tencent.mm.plugin.voip.model.e eVar;
        t tVar = this.f140958a;
        if (tVar == null) {
            return 0;
        }
        tVar.getClass();
        r73.f fVar = com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J;
        if (fVar == null || (eVar = fVar.f342959k) == null) {
            return 0;
        }
        return eVar.L;
    }

    public void b() {
        if (this.f140962e == 2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkAudioMgr", "dev start already...", null);
            return;
        }
        this.f140958a.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioMgr", "start device......", null);
        this.f140962e = 2;
        this.f140960c.getClass();
        vn.v1.f384935c.c();
        this.f140960c.a();
        if (this.f140963f <= 10) {
            this.f140963f = 92;
        }
        this.f140959b = new wk.w(this.f140969l, this.f140970m, 1);
        this.f140959b.g(this.f140971n);
        this.f140959b.j(true);
        this.f140959b.f(true);
        this.f140959b.f392685m = -19;
        this.f140959b.h(1, false);
        this.f140959b.i(true);
        this.f140959b.f392697y = this.f140975r;
    }

    public void c() {
        this.f140961d = null;
        t tVar = this.f140958a;
        if (tVar != null) {
            synchronized (tVar.f140988a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioPlayer", "stopPlay, isStart: %s %s", Boolean.valueOf(tVar.f140989b), Integer.valueOf(tVar.hashCode()));
                if (tVar.f140989b) {
                    com.tencent.mm.plugin.voip.model.e eVar = tVar.f140990c;
                    if (eVar != null) {
                        eVar.e();
                        com.tencent.mm.plugin.voip.model.e eVar2 = tVar.f140990c;
                        kotlin.jvm.internal.o.d(eVar2);
                        eVar2.f();
                        tVar.f140990c = null;
                        r73.f fVar = com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J;
                        if (fVar != null) {
                            fVar.f342959k = null;
                        }
                    }
                    r73.f fVar2 = com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J;
                    if (fVar2 != null) {
                        fVar2.F();
                    }
                    tVar.f140991d.b();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioPlayer", "stopPlaying cost: " + tVar.f140991d.a(), null);
                    tVar.f140989b = false;
                }
            }
        }
        com.tencent.mm.plugin.multitalk.model.e3.fa().d();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioMgr", "stopRecord.", null);
        if (this.f140959b != null) {
            this.f140959b.l();
            this.f140959b = null;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioMgr", "finish pauseRecord", null);
        }
        i4.INSTANCE.G(false);
        this.f140962e = 3;
        if (this.f140958a != null) {
            r73.f fVar3 = com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J;
            if (fVar3 != null) {
                fVar3.F();
            }
            this.f140958a.getClass();
            r73.f fVar4 = com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J;
            if (fVar4 != null) {
                fVar4.Q();
            }
        }
        com.tencent.mm.plugin.multitalk.model.e3.fa().d();
    }

    public void d(n40 n40Var) {
        if (n40Var != null) {
            pa0 pa0Var = n40Var.f405369e;
            this.f140969l = pa0Var.f407212d;
            this.f140970m = pa0Var.f407214f;
            this.f140971n = pa0Var.f407213e;
            this.f140972o = pa0Var.f407221p;
            this.f140973p = pa0Var.f407223r;
            this.f140974q = pa0Var.f407222q;
        }
    }

    public boolean e() {
        t tVar;
        int i16;
        if (this.f140962e != 2 || (tVar = this.f140958a) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkAudioMgr", "hy: error not init when startplay, devStatus:" + this.f140962e, null);
            return false;
        }
        r rVar = new r(this);
        int i17 = this.f140972o;
        int i18 = this.f140973p;
        int i19 = this.f140974q;
        synchronized (tVar.f140988a) {
            if (tVar.f140989b) {
                i16 = -1;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioPlayer", "startPlay %s", Integer.valueOf(tVar.hashCode()));
                int iA = tVar.a(rVar, i17, i18, i19);
                r73.f fVar = com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J;
                if (fVar != null) {
                    com.tencent.mm.plugin.voip.model.e eVar = tVar.f140990c;
                    fVar.f342959k = eVar;
                    if (eVar != null) {
                        eVar.S = fVar.f342961m;
                    }
                }
                tVar.f140991d.b();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioPlayer", "startPlaying cost: " + tVar.f140991d.a(), null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioPlayer", "set start play", null);
                tVar.f140989b = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioPlayer", "finish start play: %s", Integer.valueOf(iA));
                i16 = iA;
            }
        }
        if (i16 <= 0) {
            return false;
        }
        final com.tencent.mm.plugin.multitalk.model.t0 t0VarFa = com.tencent.mm.plugin.multitalk.model.e3.fa();
        com.tencent.mm.sdk.platformtools.e4 e4Var = t0VarFa.f141329a;
        if (e4Var != null) {
            e4Var.d();
            t0VarFa.f141329a.quitSafely();
            t0VarFa.f141329a.removeCallbacksAndMessages(null);
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var2 = new com.tencent.mm.sdk.platformtools.e4(new com.tencent.mm.sdk.platformtools.d4() { // from class: com.tencent.mm.plugin.multitalk.model.t0$$a
            @Override // com.tencent.mm.sdk.platformtools.d4
            public final boolean onTimerExpired() {
                t0 t0Var = t0VarFa;
                t0Var.getClass();
                if (e3.sa().f141370t != null) {
                    e3.sa().getClass();
                    boolean z16 = x8.f182599a;
                    i4 i4Var = i4.INSTANCE;
                    ArrayList arrayListA = i4Var.f140822f.a();
                    HashMap map = new HashMap();
                    if (arrayListA == null || arrayListA.size() == 0 || i4Var.f140832n != 1) {
                        map = null;
                    } else {
                        Iterator it = arrayListA.iterator();
                        while (it.hasNext()) {
                            com.tencent.mm.plugin.multitalk.ilinkservice.w wVar = (com.tencent.mm.plugin.multitalk.ilinkservice.w) it.next();
                            int iGetVoiceActivity = com.tencent.mm.plugin.multitalk.ilinkservice.g0.f140784c.GetVoiceActivity(wVar.f141039a);
                            if (iGetVoiceActivity > 0) {
                                map.put(wVar.f141041c, Integer.valueOf(iGetVoiceActivity));
                            }
                        }
                    }
                    if (map != null) {
                        ArrayList arrayList = new ArrayList(map.entrySet());
                        Collections.sort(arrayList, new t0$$b());
                        t0Var.f141330b = new CopyOnWriteArrayList(arrayList);
                    }
                }
                return true;
            }
        }, true);
        t0VarFa.f141329a = e4Var2;
        e4Var2.c(300L, 300L);
        i4 i4Var = i4.INSTANCE;
        i4Var.U1 = 0;
        i4Var.V1 = 0;
        if (com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J != null) {
            i4Var.U1 = com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J.D();
            i4Var.V1 = com.tencent.mm.plugin.multitalk.model.e3.sa().f141350J.D();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioMgr", "seenli, startPlay mILinkStartSpeakerStreamType=%d", Integer.valueOf(i4Var.U1));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkAudioMgr", "seenli, startPlay SubCoreMultiTalk.getMultiTalkManager().mMultiTalkAudioManager == null", null);
        }
        return true;
    }

    public boolean f(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkAudioMgr", "hy: trigger startrecord, isMicEnable:%b", Boolean.valueOf(z16));
        if (this.f140962e != 2 || this.f140959b == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Multitalk.ILinkAudioMgr", "hy: not init when startrecord! devStatus:" + this.f140962e, null);
            return false;
        }
        synchronized (this.f140965h) {
            if (!this.f140959b.k()) {
                int i16 = this.f140959b.f392673a;
                return false;
            }
            i4 i4Var = i4.INSTANCE;
            i4Var.G(z16);
            i4Var.M1 = z16;
            boolean z17 = !z16;
            if (this.f140959b != null) {
                this.f140959b.n(z17);
            }
            i4Var.R1 = nf1.f.fa();
            i4Var.S1 = nf1.f.fa();
            i4Var.T1 = this.f140959b != null ? this.f140959b.f392677e : 0;
            return true;
        }
    }
}
