package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class lh implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f187746d;

    /* renamed from: e */
    public final /* synthetic */ int f187747e;

    /* renamed from: f */
    public final /* synthetic */ String f187748f;

    /* renamed from: g */
    public final /* synthetic */ SilenceMsgComponent$1 f187749g;

    public lh(SilenceMsgComponent$1 silenceMsgComponent$1, int i16, int i17, String str) {
        this.f187749g = silenceMsgComponent$1;
        this.f187746d = i16;
        this.f187747e = i17;
        this.f187748f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        int i16 = this.f187746d;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = this.f187747e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr SilenceNotifyEvent in chatting lastSeq[%d], undeliverCount[%d]", numValueOf, Integer.valueOf(i17));
        long j17 = i16;
        long j18 = i17;
        long jA6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().A6(this.f187748f);
        if (jA6 <= 0 || jA6 >= j17) {
            j16 = j17;
        } else {
            j18 = (jA6 - jA6) - 1;
            j16 = jA6;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr SilenceNotifyEvent in chatting down [%d, %d, %d, %d]", Long.valueOf(j17), Long.valueOf(j16), Long.valueOf(jA6), Long.valueOf(j18 > 0 ? j18 : 1L));
        this.f187749g.f186935d.getClass();
    }
}
