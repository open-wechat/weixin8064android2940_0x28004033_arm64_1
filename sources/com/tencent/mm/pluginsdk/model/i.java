package com.tencent.mm.pluginsdk.model;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hj;

/* loaded from: classes12.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f179040d;

    /* renamed from: e, reason: collision with root package name */
    public int f179041e;

    public i(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new i((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f179041e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            if (z.A) {
                return f0Var;
            }
            z.A = true;
            z zVar = z.f179182a;
            zVar.g().y("live_bar_list_last_refresh_time", System.currentTimeMillis());
            this.f179040d = 10;
            this.f179041e = 1;
            obj = zVar.d(10, null, null, this);
            if (obj == aVar) {
                return aVar;
            }
            i16 = 10;
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i16 = this.f179040d;
            ResultKt.throwOnFailure(obj);
        }
        hj hjVar = (hj) obj;
        if (hjVar != null) {
            z zVar2 = z.f179182a;
            int i18 = hjVar.f400821g;
            zVar2.g().x("bar_list_refresh_interval-" + i16, i18);
            int i19 = hjVar.f400822h;
            zVar2.g().x("bar_list_keep_data_interval-" + i16, i19);
            zVar2.w(hjVar);
        }
        z.A = false;
        return f0Var;
    }
}
