package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class nh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f187851d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f187852e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hx4.w f187853f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qh f187854g;

    public nh(qh qhVar, int i16, int i17, hx4.w wVar) {
        this.f187854g = qhVar;
        this.f187851d = i16;
        this.f187852e = i17;
        this.f187853f = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        qh qhVar = this.f187854g;
        qhVar.f186947d.Q(this.f187851d, this.f187852e, false, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr firstVisiblePosition 111 %s %s %s", Integer.valueOf(qhVar.f186947d.j()), Integer.valueOf(qhVar.f186947d.n()), Integer.valueOf(((com.tencent.mm.ui.chatting.adapter.k) this.f187853f).getCount()));
    }
}
