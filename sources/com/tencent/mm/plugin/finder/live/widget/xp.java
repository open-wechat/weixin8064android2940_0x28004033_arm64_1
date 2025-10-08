package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.a72;
import wq4.o60;

/* loaded from: classes3.dex */
public final class xp implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dq f113647d;

    public xp(dq dqVar) {
        this.f113647d = dqVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        boolean z16 = ((o60) obj) == o60.CREATELIVEPAGEMODE_SIMPLE_MODE;
        dq dqVar = this.f113647d;
        Object objO3 = dq.O3(dqVar, z16, (a72) ((kotlinx.coroutines.flow.g3) ((zd2.z0) dqVar.getStore().business(zd2.z0.class)).f444367n).getValue(), continuation);
        return objO3 == uh5.a.f373049d ? objO3 : oh5.f0.f319900a;
    }
}
