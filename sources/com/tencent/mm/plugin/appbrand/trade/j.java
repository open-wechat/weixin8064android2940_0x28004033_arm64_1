package com.tencent.mm.plugin.appbrand.trade;

import com.tencent.mm.plugin.appbrand.k6;
import di5.p;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes8.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f84033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f84034e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k6 f84035f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f84036g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(long j16, k6 k6Var, Map map, Continuation continuation) {
        super(2, continuation);
        this.f84034e = j16;
        this.f84035f = k6Var;
        this.f84036g = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f84034e, this.f84035f, this.f84036g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f84033d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f84033d = 1;
            if (j1.b(this.f84034e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        cb1.f fVarA = cb1.c.a(this.f84035f);
        if (fVarA != null) {
            fVarA.h(this.f84036g, cb1.e.TAIL, "trade_custom_blink_handler");
        }
        return f0.f319900a;
    }
}
