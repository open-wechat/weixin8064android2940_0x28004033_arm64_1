package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class zy extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f128525d;

    /* renamed from: e */
    public final /* synthetic */ String f128526e;

    /* renamed from: f */
    public final /* synthetic */ Context f128527f;

    /* renamed from: g */
    public final /* synthetic */ int f128528g;

    /* renamed from: h */
    public final /* synthetic */ di5.a f128529h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy(String str, Context context, int i16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f128526e = str;
        this.f128527f = context;
        this.f128528g = i16;
        this.f128529h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zy(this.f128526e, this.f128527f, this.f128528g, this.f128529h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zy) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f128525d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            az azVar = az.f125793a;
            this.f128525d = 1;
            obj = az.a(azVar, this.f128526e, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        ry ryVar = (ry) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PublishSecurityCheck", "[safeVerify] ret=" + ryVar, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        yy yyVar = new yy(ryVar, this.f128527f, this.f128528g, this.f128529h, null);
        this.f128525d = 2;
        if (kotlinx.coroutines.l.g(f3Var, yyVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
