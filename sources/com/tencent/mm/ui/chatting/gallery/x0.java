package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class x0 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f189509d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189510e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f189511f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f189512g;

    public x0(Context context, com.tencent.mm.storage.i8 i8Var, boolean z16, h1 h1Var) {
        this.f189509d = context;
        this.f189510e = i8Var;
        this.f189511f = z16;
        this.f189512g = h1Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        h1 h1Var;
        boolean zL = n0.l(this.f189509d, this.f189510e, this.f189511f);
        if (zL && (h1Var = this.f189512g) != null) {
            h1Var.a();
        }
        return zL ? "Success" : "Fail";
    }
}
