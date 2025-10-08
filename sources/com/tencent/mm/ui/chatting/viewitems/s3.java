package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public final class s3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f192365d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192366e;

    /* renamed from: f */
    public final /* synthetic */ t3 f192367f;

    public s3(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, t3 t3Var) {
        this.f192365d = cVar;
        this.f192366e = i8Var;
        this.f192367f = t3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t3 t3Var = this.f192367f;
        nx4.c cVar = this.f192365d;
        com.tencent.mm.storage.i8 i8Var = this.f192366e;
        x1.c(cVar, i8Var, t3Var.w(cVar, i8Var));
    }
}
