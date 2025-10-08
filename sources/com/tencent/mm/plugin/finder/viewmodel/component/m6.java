package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.ld0;

/* loaded from: classes2.dex */
public final class m6 implements jm2.h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wq4.sm f127083a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f127084b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ld0 f127085c;

    public m6(wq4.sm smVar, BaseFinderFeed baseFinderFeed, ld0 ld0Var) {
        this.f127083a = smVar;
        this.f127084b = baseFinderFeed;
        this.f127085c = ld0Var;
    }

    @Override // jm2.h1
    public void a(ld0 comment) {
        kotlin.jvm.internal.o.g(comment, "comment");
        ah0.v.V(new l6(this.f127083a, comment, this.f127084b));
    }

    @Override // jm2.h1
    public void b(int i16, int i17, String errMsg) {
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        ah0.v.V(new k6(this.f127083a, this.f127085c, this.f127084b, i16, i17, errMsg));
    }
}
