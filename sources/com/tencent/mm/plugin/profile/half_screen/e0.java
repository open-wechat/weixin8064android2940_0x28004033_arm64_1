package com.tencent.mm.plugin.profile.half_screen;

import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ModImageDescriptionUI f144672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f144673e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(ModImageDescriptionUI modImageDescriptionUI, List list, Continuation continuation) {
        super(2, continuation);
        this.f144672d = modImageDescriptionUI;
        this.f144673e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f144672d, this.f144673e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e0 e0Var = (e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ModImageDescriptionUI modImageDescriptionUI = this.f144672d;
        ((ArrayList) modImageDescriptionUI.f144641t).addAll(this.f144673e);
        modImageDescriptionUI.onChange();
        return oh5.f0.f319900a;
    }
}
