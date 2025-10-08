package com.tencent.mm.plugin.finder.view;

/* loaded from: classes.dex */
public final class eq implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f124157a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LoadingSwitchBtn f124158b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f124159c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f124160d;

    public eq(di5.a aVar, LoadingSwitchBtn loadingSwitchBtn, kotlinx.coroutines.x0 x0Var, di5.p pVar) {
        this.f124157a = aVar;
        this.f124158b = loadingSwitchBtn;
        this.f124159c = x0Var;
        this.f124160d = pVar;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        boolean zBooleanValue = ((Boolean) this.f124157a.invoke()).booleanValue();
        LoadingSwitchBtn loadingSwitchBtn = this.f124158b;
        if (z16 == zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j(loadingSwitchBtn.R, "setSwitchListener isCheck:" + z16 + " equals currentState, skip", null);
            return;
        }
        if (!kotlinx.coroutines.y0.h(this.f124159c)) {
            com.tencent.mm.sdk.platformtools.m2.j(loadingSwitchBtn.R, "setSwitchListener isCheck:" + z16 + " but !scope.isActive", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(loadingSwitchBtn.R, "click:" + z16, null);
        loadingSwitchBtn.setEnabled(false);
        kotlinx.coroutines.x0 x0Var = this.f124159c;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.internal.b0.f293133a, null, new dq(loadingSwitchBtn, this.f124160d, z16, null), 2, null);
    }
}
