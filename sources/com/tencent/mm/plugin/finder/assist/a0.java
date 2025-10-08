package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class a0 implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f96505a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f96506b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f96507c;

    public a0(j0 j0Var, Context context, Intent intent) {
        this.f96505a = j0Var;
        this.f96506b = context;
        this.f96507c = intent;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() {
        this.f96505a.Kh(this.f96506b, this.f96507c);
    }
}
