package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;

/* loaded from: classes2.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f125930d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f125931e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(n2 n2Var, long j16) {
        super(0);
        this.f125930d = n2Var;
        this.f125931e = j16;
    }

    @Override // di5.a
    public Object invoke() {
        n2 n2Var = this.f125930d;
        MultiTaskInfo multiTaskInfo = (MultiTaskInfo) n2Var.f127152h.remove(Long.valueOf(this.f125931e));
        if (multiTaskInfo != null) {
            ah0.v.V(new b2(n2Var, multiTaskInfo));
        }
        return oh5.f0.f319900a;
    }
}
