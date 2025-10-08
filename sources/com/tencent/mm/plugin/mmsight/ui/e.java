package com.tencent.mm.plugin.mmsight.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMMSightRecordButton f140513d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ImproveMMSightRecordButton improveMMSightRecordButton, Continuation continuation) {
        super(2, continuation);
        this.f140513d = improveMMSightRecordButton;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f140513d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e eVar = (e) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        eVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ImproveMMSightRecordButton.a(this.f140513d, false);
        return oh5.f0.f319900a;
    }
}
