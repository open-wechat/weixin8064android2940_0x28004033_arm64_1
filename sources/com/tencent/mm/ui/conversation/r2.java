package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class r2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f195164d;

    /* renamed from: e */
    public final /* synthetic */ int f195165e;

    /* renamed from: f */
    public final /* synthetic */ int f195166f;

    /* renamed from: g */
    public final /* synthetic */ String f195167g;

    public r2(t2 t2Var, String str, int i16, int i17, String str2) {
        this.f195164d = str;
        this.f195165e = i16;
        this.f195166f = i17;
        this.f195167g = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.i8 i8VarB6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().b6("notifymessage");
        int createTime = (int) (i8VarB6.getCreateTime() / 1000);
        int i16 = !rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC, true) ? 1 : 0;
        f2 f2Var = f2.f194772a;
        f2Var.b(2, createTime, this.f195164d, i16, this.f195165e, i8VarB6, this.f195166f);
        f2Var.c(2, createTime, this.f195164d, this.f195165e, i8VarB6, this.f195166f, this.f195167g);
    }
}
