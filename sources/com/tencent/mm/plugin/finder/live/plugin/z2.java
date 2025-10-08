package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f109203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f109204e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f109205f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f109206g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f109207h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f109208i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ xd2.b f109209m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(l3 l3Var, String str, boolean z16, boolean z17, boolean z18, xd2.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f109204e = l3Var;
        this.f109205f = str;
        this.f109206g = z16;
        this.f109207h = z17;
        this.f109208i = z18;
        this.f109209m = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z2(this.f109204e, this.f109205f, this.f109206g, this.f109207h, this.f109208i, this.f109209m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f109203d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f109203d = 1;
            if (l3.t1(this.f109204e, this.f109205f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        l3 l3Var = this.f109204e;
        boolean z16 = this.f109206g;
        boolean z17 = this.f109207h;
        boolean z18 = this.f109208i;
        l3.u1(l3Var, z16, z17, z18, false, new y2(l3Var, this.f109209m, z16, z17, z18));
        return oh5.f0.f319900a;
    }
}
