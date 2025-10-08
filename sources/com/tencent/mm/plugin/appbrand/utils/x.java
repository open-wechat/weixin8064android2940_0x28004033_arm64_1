package com.tencent.mm.plugin.appbrand.utils;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f85352d;

    /* renamed from: e, reason: collision with root package name */
    public int f85353e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x3 f85354f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f85355g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String[] f85356h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f85357i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f85358m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f85359n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(x3 x3Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, String[] strArr, int i16, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f85354f = x3Var;
        this.f85355g = lVar;
        this.f85356h = strArr;
        this.f85357i = i16;
        this.f85358m = str;
        this.f85359n = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f85354f, this.f85355g, this.f85356h, this.f85357i, this.f85358m, this.f85359n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x3 x3Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f85353e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f85355g;
            String[] strArr = this.f85356h;
            int i17 = this.f85357i;
            String str = this.f85358m;
            String str2 = this.f85359n;
            x3 x3Var2 = this.f85354f;
            this.f85352d = x3Var2;
            this.f85353e = 1;
            obj = y.c(lVar, strArr, i17, str, str2, this);
            if (obj == aVar) {
                return aVar;
            }
            x3Var = x3Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x3Var = (x3) this.f85352d;
            ResultKt.throwOnFailure(obj);
        }
        x3Var.a((h4) obj);
        return oh5.f0.f319900a;
    }
}
