package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class z2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h21.b5 f61645d;

    /* renamed from: e */
    public final /* synthetic */ a3 f61646e;

    public z2(a3 a3Var, h21.b5 b5Var) {
        this.f61646e = a3Var;
        this.f61645d = b5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a3 a3Var = this.f61646e;
        a3Var.f61086b.v(a3Var.f61085a, this.f61645d);
    }
}
