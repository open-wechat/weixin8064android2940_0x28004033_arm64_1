package com.tencent.mm.ui.chatting;

/* loaded from: classes10.dex */
public class z8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ mv0.e f193345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c9 f193346e;

    public z8(c9 c9Var, mv0.e eVar) {
        this.f193346e = c9Var;
        this.f193345d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c9.b(this.f193346e, this.f193345d, null);
    }
}
