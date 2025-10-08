package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f190858d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rn0.q f190859e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190860f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f190861g;

    public e0(a0 a0Var, nx4.c cVar, rn0.q qVar, com.tencent.mm.storage.i8 i8Var) {
        this.f190861g = a0Var;
        this.f190858d = cVar;
        this.f190859e = qVar;
        this.f190860f = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f190861g.n(this.f190858d, this.f190859e, this.f190860f);
    }
}
