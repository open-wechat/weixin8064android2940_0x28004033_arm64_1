package com.tencent.mm.ui.contact;

import java.util.List;

/* loaded from: classes7.dex */
public class c8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f8 f193709d;

    public c8(f8 f8Var) {
        this.f193709d = f8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        List listQ = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).Q();
        f8 f8Var = this.f193709d;
        f8Var.f193778f = listQ;
        f8Var.post(new b8(this));
    }
}
