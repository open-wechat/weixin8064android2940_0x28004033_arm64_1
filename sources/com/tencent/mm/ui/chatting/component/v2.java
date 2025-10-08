package com.tencent.mm.ui.chatting.component;

/* loaded from: classes.dex */
public final class v2 extends a implements ym.e {

    /* renamed from: e */
    public static String f188228e = "";

    /* renamed from: f */
    public static long f188229f;

    static {
        new t2(null);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        if (com.tencent.mm.storage.d3.B4(this.f186947d.v()) || com.tencent.mm.storage.d3.A4(this.f186947d.v())) {
            ((rd5.t0) rd5.t0.f344539d).g(new u2(this));
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        f188228e = this.f186947d.v();
        f188229f = nt0.kc.c() / 1000;
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("normsg_last_resume_userinfo");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        r4VarH.putString("last_resume_user_string", f188228e);
        com.tencent.mm.sdk.platformtools.r4 r4VarH2 = com.tencent.mm.sdk.platformtools.r4.H("normsg_last_resume_userinfo");
        kotlin.jvm.internal.o.f(r4VarH2, "getMMKV(...)");
        r4VarH2.putLong("last_resume_user_ts_long", f188229f);
    }
}
