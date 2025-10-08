package com.tencent.mm.plugin.appbrand.launching;

import android.text.TextUtils;
import android.util.Pair;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class ub implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rb f80368d;

    public ub(rb rbVar) {
        this.f80368d = rbVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        boolean z16;
        h21.b5 b5Var;
        h21.b5 b5Var2;
        sb sbVar = new sb(this);
        tb tbVar = new tb(this);
        rb rbVar = this.f80368d;
        if (!TextUtils.isEmpty(rbVar.f80249i)) {
            z16 = rbVar.A && !tbVar.invoke();
            return (z16 || (b5Var = rbVar.f80253p) == null) ? com.tencent.mm.plugin.appbrand.config.p.h(rbVar.f80249i, z16, new xb(rbVar, null), sbVar) : Pair.create(b5Var, null);
        }
        z16 = rbVar.A && !tbVar.invoke();
        if (!z16 && (b5Var2 = rbVar.f80253p) != null) {
            return Pair.create(b5Var2, null);
        }
        String str = rbVar.f80250m;
        return com.tencent.mm.plugin.appbrand.config.p.i(str, z16, new xb(rbVar, null), new h21.w3(str, sbVar), null);
    }
}
