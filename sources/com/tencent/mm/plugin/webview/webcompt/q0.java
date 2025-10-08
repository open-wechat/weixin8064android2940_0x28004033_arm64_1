package com.tencent.mm.plugin.webview.webcompt;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qo4.i2;
import wq4.zr3;

/* loaded from: classes6.dex */
public final class q0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f177691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f177692e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i2 f177693f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f177694g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zr3 f177695h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(f1 f1Var, i2 i2Var, String str, zr3 zr3Var, Continuation continuation) {
        super(2, continuation);
        this.f177692e = f1Var;
        this.f177693f = i2Var;
        this.f177694g = str;
        this.f177695h = zr3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q0(this.f177692e, this.f177693f, this.f177694g, this.f177695h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f177691d;
        i2 i2Var = this.f177693f;
        f1 f1Var = this.f177692e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j0 j0Var = j0.f177640g;
            h0 h0Var = f1.f177608e;
            f1Var.l(i2Var, j0Var);
            String name = this.f177695h.f416346d;
            kotlin.jvm.internal.o.f(name, "name");
            this.f177691d = 1;
            obj = f1Var.i(this.f177694g, name, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        f1.a(f1Var, i2Var, j0.f177640g);
        return obj;
    }
}
