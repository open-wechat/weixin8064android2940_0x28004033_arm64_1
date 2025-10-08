package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f186872d;

    public c1(w0 w0Var) {
        this.f186872d = w0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        nx4.c cVar = this.f186872d.f193246q;
        if (cVar != null) {
            cVar.G();
        }
    }
}
