package com.tencent.mm.ui.chatting.component;

/* loaded from: classes3.dex */
public class p8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f187921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nt0.y7 f187922e;

    public p8(n8 n8Var, String str, nt0.y7 y7Var) {
        this.f187921d = str;
        this.f187922e = y7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        nt0.z7 z7VarA = nt0.x7.a();
        ((nt0.w6) z7VarA).a(this.f187921d, "", this.f187922e);
    }

    public String toString() {
        return super.toString() + "|getContactCallBack2";
    }
}
