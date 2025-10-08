package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public final class o3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f191954d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191955e;

    /* renamed from: f */
    public final /* synthetic */ p3 f191956f;

    public o3(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, p3 p3Var) {
        this.f191954d = cVar;
        this.f191955e = i8Var;
        this.f191956f = p3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p3 p3Var = this.f191956f;
        nx4.c cVar = this.f191954d;
        com.tencent.mm.storage.i8 i8Var = this.f191955e;
        x1.c(cVar, i8Var, p3Var.w(cVar, i8Var));
    }
}
