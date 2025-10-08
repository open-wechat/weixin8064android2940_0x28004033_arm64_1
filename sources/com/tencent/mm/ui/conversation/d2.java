package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public final class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f194726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f194727e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f194728f;

    public d2(String str, int i16, int i17) {
        this.f194726d = str;
        this.f194727e = i16;
        this.f194728f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.storage.i8 i8VarB6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().b6("notifymessage");
        if (i8VarB6 == null) {
            return;
        }
        int createTime = (int) (i8VarB6.getCreateTime() / 1000);
        int i16 = !rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC, true) ? 1 : 0;
        f2 f2Var = f2.f194772a;
        f2Var.b(1, createTime, this.f194726d, i16, this.f194727e, i8VarB6, this.f194728f);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f2.f194774c != i8VarB6.P0() || jCurrentTimeMillis - f2.f194777f > 1000) {
            f2Var.c(1, createTime, this.f194726d, this.f194727e, i8VarB6, this.f194728f, null);
        }
        f2.f194777f = jCurrentTimeMillis;
        f2.f194774c = i8VarB6.P0();
    }
}
