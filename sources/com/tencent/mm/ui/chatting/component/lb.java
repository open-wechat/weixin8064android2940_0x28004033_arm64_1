package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class lb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h21.b5 f187735d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ mb f187736e;

    public lb(mb mbVar, h21.b5 b5Var) {
        this.f187736e = mbVar;
        this.f187735d = b5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        mb mbVar = this.f187736e;
        mbVar.f187782b.v(mbVar.f187781a, this.f187735d);
    }
}
