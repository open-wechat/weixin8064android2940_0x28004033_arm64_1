package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public class c1 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f188828d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188829e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f188830f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f188831g;

    public c1(Context context, com.tencent.mm.storage.i8 i8Var, boolean z16, h1 h1Var) {
        this.f188828d = context;
        this.f188829e = i8Var;
        this.f188830f = z16;
        this.f188831g = h1Var;
    }

    @Override // java.util.concurrent.Callable
    public Object call() throws Throwable {
        h1 h1Var;
        boolean zJ = n0.j(this.f188828d, this.f188829e, this.f188830f);
        if (zJ && (h1Var = this.f188831g) != null) {
            h1Var.a();
        }
        return zJ ? "Success" : "Fail";
    }
}
