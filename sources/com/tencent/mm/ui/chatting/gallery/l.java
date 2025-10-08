package com.tencent.mm.ui.chatting.gallery;

import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class l implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f189082d;

    public l(String str) {
        this.f189082d = str;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
        aw0.t2 t2VarG = aw0.b3.g(this.f189082d);
        boolean zL = false;
        if (t2VarG != null) {
            sn0.f0 f0Var = sn0.g0.U0;
            com.tencent.mm.storage.i8 i8VarK = f0Var.k(t2VarG.h(), t2VarG.f9977n);
            if (i8VarK == null) {
                i8VarK = f0Var.k(t2VarG.f9981r, t2VarG.f9977n);
            }
            zL = n0.l(com.tencent.mm.sdk.platformtools.a3.f181960a, i8VarK, false);
        }
        return zL ? "Success" : "Fail";
    }
}
