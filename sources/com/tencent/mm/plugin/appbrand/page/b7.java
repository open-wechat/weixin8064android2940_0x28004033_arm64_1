package com.tencent.mm.plugin.appbrand.page;

import java.util.HashSet;

/* loaded from: classes8.dex */
public class b7 extends lb {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f7 f81389g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(f7 f7Var, f7 f7Var2) {
        super(f7Var2);
        this.f81389g = f7Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.lb
    public void d(String str) {
        ((HashSet) this.f81389g.H).add(str);
    }
}
