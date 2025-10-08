package com.tencent.mm.plugin.finder.presenter.contract;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.finder.presenter.contract.FinderFollowListContract;
import di5.l;
import g32.i5;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ljava/lang/Void;", "it", "Loh5/f0;", "invoke", "(Ljava/lang/Void;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderFollowListContract$FollowListPresent$onSceneEnd$1$1 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFollowListContract.FollowListPresent f115696d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n1 f115697e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFollowListContract$FollowListPresent$onSceneEnd$1$1(FinderFollowListContract.FollowListPresent followListPresent, n1 n1Var) {
        super(1);
        this.f115696d = followListPresent;
        this.f115697e = n1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderFollowListContract.FollowListPresent followListPresent = this.f115696d;
        followListPresent.f115690h.a();
        followListPresent.f115690h.c(((i5) this.f115697e).O());
        return f0.f319900a;
    }
}
