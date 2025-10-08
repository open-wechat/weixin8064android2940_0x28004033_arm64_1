package com.tencent.mm.ui.chatting.component;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final l f187693d = new l();

    public l() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strIa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_wxgame_dynamic_card_scroll_frequency_millseconds", "");
        kotlin.jvm.internal.o.f(strIa, "getExpt(...)");
        Long lH = wk5.h0.h(strIa);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "sendScrollTime value is " + lH, null);
        return Long.valueOf(lH != null ? lH.longValue() : 66L);
    }
}
