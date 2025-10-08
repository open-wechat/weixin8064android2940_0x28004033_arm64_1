package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.graphics.SurfaceTexture;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f90657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f90658e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f90659f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(String str, u uVar, Continuation continuation) {
        super(2, continuation);
        this.f90658e = str;
        this.f90659f = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f90658e, this.f90659f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f90657d;
        String str = this.f90658e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            no1.g gVar = o2.INSTANCE.f90573p0;
            this.f90657d = 1;
            obj = gVar.b(str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar = (oh5.l) obj;
        lm0.c cVar = (lm0.c) lVar.f319907d;
        SurfaceTexture surfaceTexture = (SurfaceTexture) lVar.f319908e;
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = 2;
        u uVar = this.f90659f;
        surfaceTexture.setOnFrameAvailableListener(new s(uVar, f0Var, str, cVar));
        r rVar = uVar.B;
        rVar.f335684r = surfaceTexture;
        rVar.f335685s = true;
        rVar.h();
        return oh5.f0.f319900a;
    }
}
