package com.tencent.mm.plugin.finder.presenter.contract;

import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class FinderFollowListContract$FollowListPresent$onSceneEnd$3 extends q implements a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f115701d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFollowListContract$FollowListPresent$onSceneEnd$3(h0 h0Var) {
        super(0);
        this.f115701d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Runnable runnable = (Runnable) this.f115701d.f292782d;
        if (runnable != null) {
            runnable.run();
        }
        return f0.f319900a;
    }
}
