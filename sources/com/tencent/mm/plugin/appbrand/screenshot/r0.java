package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f83409d;

    /* renamed from: e */
    public final /* synthetic */ t0 f83410e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandRuntime f83411f;

    /* renamed from: g */
    public final /* synthetic */ String f83412g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(t0 t0Var, AppBrandRuntime appBrandRuntime, String str, Continuation continuation) {
        super(2, continuation);
        this.f83410e = t0Var;
        this.f83411f = appBrandRuntime;
        this.f83412g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f83410e, this.f83411f, this.f83412g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f83409d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f83409d = 1;
            obj = t0.c(this.f83410e, this.f83411f, this.f83412g, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        AppBrandScreenshotInfo appBrandScreenshotInfo = (AppBrandScreenshotInfo) obj;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (appBrandScreenshotInfo == null) {
            return f0Var;
        }
        df0.a.c(appBrandScreenshotInfo, q0.f83408d, null, 4, null);
        return f0Var;
    }
}
