package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class z implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f97235a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f97236b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f97237c;

    public z(j0 j0Var, Context context, Intent intent) {
        this.f97235a = j0Var;
        this.f97236b = context;
        this.f97237c = intent;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() {
        this.f97235a.Jh(this.f97236b, this.f97237c);
    }
}
