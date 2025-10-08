package com.tencent.mm.plugin.finder.ui;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class ek extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingFragment f121432d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f121433e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewBindUIC f121434f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek(SettingFragment settingFragment, ArrayList arrayList, ViewBindUIC viewBindUIC, Continuation continuation) {
        super(2, continuation);
        this.f121432d = settingFragment;
        this.f121433e = arrayList;
        this.f121434f = viewBindUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ek(this.f121432d, this.f121433e, this.f121434f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ek ekVar = (ek) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ekVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        SettingFragment settingFragment = this.f121432d;
        settingFragment.f121166t.clear();
        ArrayList arrayList = settingFragment.f121166t;
        ArrayList arrayList2 = this.f121433e;
        arrayList.addAll(arrayList2);
        this.f121434f.B3(arrayList2);
        return oh5.f0.f319900a;
    }
}
