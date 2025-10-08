package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class oh implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f187905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f187906e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hx4.w f187907f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qh f187908g;

    public oh(qh qhVar, int i16, int i17, hx4.w wVar) {
        this.f187908g = qhVar;
        this.f187905d = i16;
        this.f187906e = i17;
        this.f187907f = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        qh qhVar = this.f187908g;
        qhVar.f186947d.Q(this.f187905d, this.f187906e, false, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SilenceMsgComponent", "summerbadcr firstVisiblePosition 222 %s %s %s", Integer.valueOf(qhVar.f186947d.j()), Integer.valueOf(qhVar.f186947d.n()), Integer.valueOf(((com.tencent.mm.ui.chatting.adapter.k) this.f187907f).getCount()));
    }
}
