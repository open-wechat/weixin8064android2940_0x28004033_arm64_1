package com.tencent.mm.plugin.finder.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class lf extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSettingInfoUI f121787d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf(FinderSettingInfoUI finderSettingInfoUI, Continuation continuation) {
        super(2, continuation);
        this.f121787d = finderSettingInfoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lf(this.f121787d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        lf lfVar = (lf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lfVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = FinderSettingInfoUI.f121081o;
        this.f121787d.O6(true);
        return oh5.f0.f319900a;
    }
}
