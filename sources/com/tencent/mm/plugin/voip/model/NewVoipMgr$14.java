package com.tencent.mm.plugin.voip.model;

import android.content.Intent;
import com.tencent.mm.autogen.events.ShortcutVoipControllerEvent;
import com.tencent.mm.autogen.mmdata.rpt.VoIPShortcutAnswerReportStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes13.dex */
class NewVoipMgr$14 extends IListener<ShortcutVoipControllerEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f166246d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewVoipMgr$14(d0 d0Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f166246d = d0Var;
        this.__eventId = 635809864;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        final ShortcutVoipControllerEvent shortcutVoipControllerEvent = (ShortcutVoipControllerEvent) iEvent;
        if (shortcutVoipControllerEvent == null) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.voip.model.NewVoipMgr$14$$a
            @Override // java.lang.Runnable
            public final void run() {
                NewVoipMgr$14 newVoipMgr$14 = this.f166233d;
                newVoipMgr$14.getClass();
                int i16 = shortcutVoipControllerEvent.f52120g.f213615a;
                d0 d0Var = newVoipMgr$14.f166246d;
                if (i16 == 1) {
                    if (nd4.n0.g(d0Var.f166322e.f310485a)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "video mode not allow ti response accept", null);
                        return;
                    }
                    fd4.f fVar = fd4.f.f227957a;
                    if (!fd4.f.f227962f) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "current has not broadcast coming message,not allow to response accept", null);
                        return;
                    }
                    bd4.c1 c1Var = yc4.v.fa().f166597x;
                    if (c1Var.f14646b) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "recalledVoipResumeByShortCut ", null);
                        com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.VoipFloatCardManager", "AcceptByShortCut " + c1Var.f14650f, null);
                        Intent intent = c1Var.f14650f;
                        if (intent != null) {
                            c1Var.k(intent);
                        }
                    }
                    int i17 = d0Var.f166338t;
                    long j16 = d0Var.f166339u;
                    long j17 = d0Var.f166340v;
                    boolean zA = fVar.a();
                    VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct = new VoIPShortcutAnswerReportStruct();
                    voIPShortcutAnswerReportStruct.f58752d = i17;
                    voIPShortcutAnswerReportStruct.f58753e = j16;
                    voIPShortcutAnswerReportStruct.f58754f = (int) j17;
                    voIPShortcutAnswerReportStruct.f58755g = zA ? 1 : 0;
                    voIPShortcutAnswerReportStruct.f58756h = 1;
                    voIPShortcutAnswerReportStruct.f58757i = 0;
                    voIPShortcutAnswerReportStruct.o();
                    voIPShortcutAnswerReportStruct.k();
                    d0Var.e0();
                    return;
                }
                if (i16 != 2) {
                    return;
                }
                if (nd4.n0.e(d0Var.i())) {
                    fd4.f fVar2 = fd4.f.f227957a;
                    if (!fd4.f.f227962f) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.NewVoipMgr", "current has not broadcast coming message,not allow to response reject ", null);
                        return;
                    }
                    boolean zG = nd4.n0.g(d0Var.f166322e.f310485a);
                    int i18 = d0Var.f166338t;
                    long j18 = d0Var.f166339u;
                    long j19 = d0Var.f166340v;
                    boolean zA2 = fVar2.a();
                    VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct2 = new VoIPShortcutAnswerReportStruct();
                    voIPShortcutAnswerReportStruct2.f58752d = i18;
                    voIPShortcutAnswerReportStruct2.f58753e = j18;
                    voIPShortcutAnswerReportStruct2.f58754f = (int) j19;
                    voIPShortcutAnswerReportStruct2.f58755g = zA2 ? 1 : 0;
                    voIPShortcutAnswerReportStruct2.f58756h = 1;
                    voIPShortcutAnswerReportStruct2.f58757i = 2;
                    voIPShortcutAnswerReportStruct2.o();
                    voIPShortcutAnswerReportStruct2.k();
                    d0Var.w0(zG);
                    return;
                }
                if (nd4.n0.f(d0Var.i())) {
                    boolean z16 = d0Var.f166337s;
                    int i19 = d0Var.f166338t;
                    long j26 = d0Var.f166339u;
                    long j27 = d0Var.f166340v;
                    boolean zA3 = fd4.f.f227957a.a();
                    VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct3 = new VoIPShortcutAnswerReportStruct();
                    voIPShortcutAnswerReportStruct3.f58752d = i19;
                    voIPShortcutAnswerReportStruct3.f58753e = j26;
                    voIPShortcutAnswerReportStruct3.f58754f = (int) j27;
                    voIPShortcutAnswerReportStruct3.f58755g = zA3 ? 1 : 0;
                    voIPShortcutAnswerReportStruct3.f58756h = 1;
                    voIPShortcutAnswerReportStruct3.f58757i = 5;
                    voIPShortcutAnswerReportStruct3.o();
                    voIPShortcutAnswerReportStruct3.k();
                    d0Var.h0(z16);
                    return;
                }
                int i26 = d0Var.f166338t;
                long j28 = d0Var.f166339u;
                long j29 = d0Var.f166340v;
                boolean zA4 = fd4.f.f227957a.a();
                boolean z17 = d0Var.f166336r;
                VoIPShortcutAnswerReportStruct voIPShortcutAnswerReportStruct4 = new VoIPShortcutAnswerReportStruct();
                voIPShortcutAnswerReportStruct4.f58752d = i26;
                voIPShortcutAnswerReportStruct4.f58753e = j28;
                voIPShortcutAnswerReportStruct4.f58754f = (int) j29;
                voIPShortcutAnswerReportStruct4.f58755g = zA4 ? 1 : 0;
                voIPShortcutAnswerReportStruct4.f58756h = 1;
                voIPShortcutAnswerReportStruct4.f58757i = z17 ? 6 : 1;
                voIPShortcutAnswerReportStruct4.o();
                voIPShortcutAnswerReportStruct4.k();
                d0Var.q0();
            }
        });
        return false;
    }
}
