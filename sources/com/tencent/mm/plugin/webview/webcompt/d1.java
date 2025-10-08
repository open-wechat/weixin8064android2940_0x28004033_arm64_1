package com.tencent.mm.plugin.webview.webcompt;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f177590d;

    /* renamed from: e */
    public final /* synthetic */ f1 f177591e;

    /* renamed from: f */
    public final /* synthetic */ k0 f177592f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f177593g;

    /* renamed from: h */
    public final /* synthetic */ di5.l f177594h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(f1 f1Var, k0 k0Var, di5.l lVar, di5.l lVar2, Continuation continuation) {
        super(2, continuation);
        this.f177591e = f1Var;
        this.f177592f = k0Var;
        this.f177593g = lVar;
        this.f177594h = lVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f177591e, this.f177592f, this.f177593g, this.f177594h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f177590d;
        f1 f1Var = this.f177591e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.f177592f.f177657i;
                this.f177590d = 1;
                h0 h0Var = f1.f177608e;
                obj = f1Var.i(str, "", this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            di5.l lVar = this.f177593g;
            h0 h0Var2 = f1.f177608e;
            lVar.invoke(f1Var.m((c) obj));
        } catch (i0 e16) {
            this.f177594h.invoke(e16);
        }
        return oh5.f0.f319900a;
    }
}
