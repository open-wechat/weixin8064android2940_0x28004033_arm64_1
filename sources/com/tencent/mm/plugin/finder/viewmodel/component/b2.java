package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;

/* loaded from: classes2.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f125809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f125810e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(n2 n2Var, MultiTaskInfo multiTaskInfo) {
        super(0);
        this.f125809d = n2Var;
        this.f125810e = multiTaskInfo;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.megavideo.multitask.h hVar = this.f125809d.f127148d;
        if (hVar == null) {
            kotlin.jvm.internal.o.o("multiTaskHelper");
            throw null;
        }
        hVar.f13397a = this.f125810e;
        hVar.D();
        return oh5.f0.f319900a;
    }
}
