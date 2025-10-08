package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.autogen.events.DeleteProfileMsgEvent;

/* loaded from: classes13.dex */
public final class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f176311d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f176312e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f176313f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f176314g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f176315h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f176316i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f176317m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176318n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176319o;

    public p3(com.tencent.mm.ui.widget.dialog.r3 r3Var, String str, int i16, int i17, int i18, boolean z16, boolean z17, gj4.j jVar, gj4.y2 y2Var) {
        this.f176311d = r3Var;
        this.f176312e = str;
        this.f176313f = i16;
        this.f176314g = i17;
        this.f176315h = i18;
        this.f176316i = z16;
        this.f176317m = z17;
        this.f176318n = jVar;
        this.f176319o = y2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f176311d.dismiss();
        DeleteProfileMsgEvent deleteProfileMsgEvent = new DeleteProfileMsgEvent();
        String str = this.f176312e;
        dl.b4 b4Var = deleteProfileMsgEvent.f51435g;
        b4Var.f212370a = str;
        b4Var.f212371b = this.f176313f;
        b4Var.f212372c = this.f176314g;
        b4Var.f212373d = this.f176315h;
        b4Var.f212374e = this.f176316i;
        boolean z16 = this.f176317m;
        b4Var.f212375f = z16;
        deleteProfileMsgEvent.e();
        gj4.j jVar = this.f176318n;
        gj4.y2 y2Var = this.f176319o;
        if (z16) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
            return;
        }
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
    }
}
