package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class eo extends RefreshLoadMoreLayout {

    /* renamed from: s1 */
    public final /* synthetic */ lo f126252s1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo(lo loVar, Activity activity) {
        super(activity);
        this.f126252s1 = loVar;
    }

    @Override // com.tencent.mm.view.RefreshLoadMoreLayout, s65.p1
    public void onPreFinishLoadMoreSmooth(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        super.onPreFinishLoadMoreSmooth(reason);
        lo loVar = this.f126252s1;
        loVar.E3().f(reason.f352595h > 0);
        loVar.E3().E(!reason.f352593f);
    }

    @Override // com.tencent.mm.view.RefreshLoadMoreLayout, s65.p1
    public void onPreFinishRefresh(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        Q(reason);
        lo loVar = this.f126252s1;
        loVar.E3().f(reason.f352595h > 0);
        loVar.E3().E(!reason.f352593f);
    }

    @Override // com.tencent.mm.view.RefreshLoadMoreLayout
    public void q(boolean z16, di5.l onUpdate, di5.a callback) {
        kotlin.jvm.internal.o.g(onUpdate, "onUpdate");
        kotlin.jvm.internal.o.g(callback, "callback");
        super.q(z16, onUpdate, callback);
        this.f126252s1.E3().f(true);
    }
}
