package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class ce implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.chatting.viewitems.a0 f187188d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f187189e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187190f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f187191g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ud f187192h;

    public ce(ud udVar, com.tencent.mm.ui.chatting.viewitems.a0 a0Var, String str, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        this.f187192h = udVar;
        this.f187188d = a0Var;
        this.f187189e = str;
        this.f187190f = i8Var;
        this.f187191g = r3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.ui.chatting.viewitems.a0 a0Var = this.f187188d;
        String str = this.f187189e;
        com.tencent.mm.storage.i8 i8Var = this.f187190f;
        a0Var.getClass();
        ud.k0(i8Var, str);
        o80.l.b(1, this.f187190f, 1);
        this.f187191g.dismiss();
        ((rd5.t0) rd5.t0.f344539d).B(new be(this));
    }
}
