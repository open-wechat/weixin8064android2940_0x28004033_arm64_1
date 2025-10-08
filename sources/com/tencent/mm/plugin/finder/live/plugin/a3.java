package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f105910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f105911e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f105912f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f105913g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f105914h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f105915i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ xd2.b f105916m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(l3 l3Var, String str, boolean z16, boolean z17, boolean z18, xd2.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f105911e = l3Var;
        this.f105912f = str;
        this.f105913g = z16;
        this.f105914h = z17;
        this.f105915i = z18;
        this.f105916m = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a3(this.f105911e, this.f105912f, this.f105913g, this.f105914h, this.f105915i, this.f105916m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f105910d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            z2 z2Var = new z2(this.f105911e, this.f105912f, this.f105913g, this.f105914h, this.f105915i, this.f105916m, null);
            this.f105910d = 1;
            if (kotlinx.coroutines.l.g(o0Var, z2Var, this) == aVar) {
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
