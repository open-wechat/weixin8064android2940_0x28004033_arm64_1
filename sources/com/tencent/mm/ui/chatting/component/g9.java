package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class g9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f187428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k9 f187429e;

    public g9(k9 k9Var, String str) {
        this.f187429e = k9Var;
        this.f187428d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f187429e.f187655g = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().b6(this.f187428d);
        if (this.f187429e.f187655g == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomComponent", "[onChattingInit] cost:%sms talker:%s createTime:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), this.f187428d, Long.valueOf(this.f187429e.f187655g.getCreateTime()));
    }
}
