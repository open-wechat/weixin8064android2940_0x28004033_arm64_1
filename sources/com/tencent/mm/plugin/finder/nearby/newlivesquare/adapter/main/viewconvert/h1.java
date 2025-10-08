package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.rv1;
import wq4.xu4;

/* loaded from: classes9.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f114767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rv1 f114768e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l1 f114769f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114770g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.p f114771h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ug2.l f114772i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(rv1 rv1Var, l1 l1Var, c75.s0 s0Var, di5.p pVar, ug2.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f114768e = rv1Var;
        this.f114769f = l1Var;
        this.f114770g = s0Var;
        this.f114771h = pVar;
        this.f114772i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h1(this.f114768e, this.f114769f, this.f114770g, this.f114771h, this.f114772i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f114767d;
        l1 l1Var = this.f114769f;
        c75.s0 s0Var = this.f114770g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rv1 noticeInfo = this.f114768e;
            xu4 xu4Var = (xu4) noticeInfo.getCustom(10);
            boolean z16 = false;
            if (xu4Var != null && xu4Var.getBoolean(0)) {
                z16 = true;
            }
            ko2.k kVar = ko2.k.f292660a;
            if (z16) {
                l1Var.q().a();
                Context context = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                kotlin.jvm.internal.o.f(noticeInfo, "$noticeInfo");
                di5.p pVar = this.f114771h;
                this.f114767d = 1;
                if (kVar.d(context, 0, noticeInfo, pVar, this) == aVar) {
                    return aVar;
                }
                l1.n(l1Var, s0Var, this.f114772i);
            } else {
                Context context2 = s0Var.f20431e;
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                kotlin.jvm.internal.o.f(noticeInfo, "$noticeInfo");
                di5.p pVar2 = this.f114771h;
                this.f114767d = 2;
                if (kVar.d(context2, 0, noticeInfo, pVar2, this) == aVar) {
                    return aVar;
                }
            }
        } else if (i16 == 1) {
            ResultKt.throwOnFailure(obj);
            l1.n(l1Var, s0Var, this.f114772i);
        } else {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
