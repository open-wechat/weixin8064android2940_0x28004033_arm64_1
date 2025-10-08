package com.tencent.mm.plugin.finder.presenter.contract;

import di5.l;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import sf2.t1;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lsf2/t1;", "data", "", "invoke", "(Lsf2/t1;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
final class FinderFollowListContract$FollowListPresent$onSceneEnd$4 extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f115702d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderFollowListContract$FollowListPresent$onSceneEnd$4(String str) {
        super(1);
        this.f115702d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        t1 data = (t1) obj;
        o.g(data, "data");
        return Boolean.valueOf(data.f355602d.O0().equals(this.f115702d));
    }
}
