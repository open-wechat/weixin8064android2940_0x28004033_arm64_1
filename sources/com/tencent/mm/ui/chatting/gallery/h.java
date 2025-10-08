package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class h implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f188977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f188978e;

    public h(String str, long j16) {
        this.f188977d = str;
        this.f188978e = j16;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
        aw0.t2 t2VarG = aw0.b3.g(this.f188977d);
        boolean zL = false;
        if (t2VarG != null) {
            sn0.f0 f0Var = sn0.g0.U0;
            com.tencent.mm.storage.i8 i8VarK = f0Var.k(t2VarG.h(), t2VarG.f9977n);
            if (i8VarK == null) {
                i8VarK = f0Var.k(t2VarG.f9981r, t2VarG.f9977n);
            }
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            Long l16 = k.f189058d;
            if (l16 != null && l16.longValue() == this.f188978e) {
                zL = true;
            }
            zL = n0.l(context, i8VarK, zL);
        }
        return zL ? "Success" : "Fail";
    }
}
