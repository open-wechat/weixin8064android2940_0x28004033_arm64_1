package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l1 f61328d;

    public k1(l1 l1Var) {
        this.f61328d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l1 l1Var = this.f61328d;
        if (l1Var.f61353d.f60802f.getCount() == 0) {
            l1Var.f61353d.finish();
        }
    }
}
