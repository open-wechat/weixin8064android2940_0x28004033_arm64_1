package com.tencent.mm.plugin.finder.ui;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class fk extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f121559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SettingFragment f121560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewBindUIC f121561f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk(SettingFragment settingFragment, ViewBindUIC viewBindUIC, Continuation continuation) {
        super(2, continuation);
        this.f121560e = settingFragment;
        this.f121561f = viewBindUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fk(this.f121560e, this.f121561f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fk) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f121559d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            SettingFragment settingFragment = this.f121560e;
            ArrayList arrayListE0 = settingFragment.e0();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            ek ekVar = new ek(settingFragment, arrayListE0, this.f121561f, null);
            this.f121559d = 1;
            if (kotlinx.coroutines.l.g(f3Var, ekVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
