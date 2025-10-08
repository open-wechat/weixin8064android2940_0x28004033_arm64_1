package com.tencent.mm.plugin.finder.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ic2;

/* loaded from: classes9.dex */
public final class ef extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSettingDetailInfoUI f121426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ic2 f121427e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef(FinderSettingDetailInfoUI finderSettingDetailInfoUI, ic2 ic2Var, Continuation continuation) {
        super(2, continuation);
        this.f121426d = finderSettingDetailInfoUI;
        this.f121427e = ic2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ef(this.f121426d, this.f121427e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ef efVar = (ef) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        efVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderSettingDetailInfoUI finderSettingDetailInfoUI = this.f121426d;
        ic2 ic2Var = this.f121427e;
        finderSettingDetailInfoUI.f121076o = ic2Var;
        if (ic2Var != null) {
            finderSettingDetailInfoUI.P6();
        }
        return oh5.f0.f319900a;
    }
}
