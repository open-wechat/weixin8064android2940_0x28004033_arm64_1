package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f189583e;

    public h3(com.tencent.mm.storage.i8 i8Var, String str) {
        this.f189582d = i8Var;
        this.f189583e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        aw0.n3 n3VarCa = aw0.m2.Ca();
        com.tencent.mm.storage.i8 i8Var = this.f189582d;
        n3VarCa.f(i8Var.I0(), 3, new i3(this.f189583e, i8Var));
    }
}
