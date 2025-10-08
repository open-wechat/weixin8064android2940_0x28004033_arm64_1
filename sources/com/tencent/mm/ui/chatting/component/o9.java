package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class o9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f187890d;

    public o9(s9 s9Var) {
        this.f187890d = s9Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        nx4.c cVar = this.f187890d.f186947d;
        if (cVar != null) {
            cVar.G();
        }
    }
}
