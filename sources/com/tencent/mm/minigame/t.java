package com.tencent.mm.minigame;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f65084d;

    /* renamed from: e, reason: collision with root package name */
    public int f65085e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f65086f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f65087g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(com.tencent.mm.plugin.appbrand.service.c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f65087g = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t tVar = new t(this.f65087g, continuation);
        tVar.f65086f = obj;
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f65085e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f65087g;
            Context f139119d = c0Var.getF139119d();
            if (ue.u.b(f139119d, c0Var, "android.permission.READ_EXTERNAL_STORAGE")) {
                return Boolean.TRUE;
            }
            if (mt4.a.a(f139119d) == null) {
                f0.d(f0.f65021a, "step:requestPermission, context !is Activity", null, 2, null);
                return Boolean.FALSE;
            }
            this.f65086f = "android.permission.READ_EXTERNAL_STORAGE";
            this.f65084d = c0Var;
            this.f65085e = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            ue.h.a(c0Var.getF139119d()).i(c0Var, new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, new s(nVar));
            obj = nVar.a();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
