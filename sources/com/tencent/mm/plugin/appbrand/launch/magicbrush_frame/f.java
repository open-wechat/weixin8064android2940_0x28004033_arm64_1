package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import h21.b5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f79403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WAMagicBrushFrameLaunchParams f79404e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m f79405f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(WAMagicBrushFrameLaunchParams wAMagicBrushFrameLaunchParams, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f79404e = wAMagicBrushFrameLaunchParams;
        this.f79405f = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f79404e, this.f79405f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f79403d;
        m mVar = this.f79405f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            WAMagicBrushFrameLaunchParams wAMagicBrushFrameLaunchParams = this.f79404e;
            b91.g gVar = new b91.g(wAMagicBrushFrameLaunchParams.f79369d, wAMagicBrushFrameLaunchParams.f79370e, new e(mVar));
            w wVar = new w();
            this.f79403d = 1;
            obj = b91.f.b(wVar, gVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((c) mVar.a()).f79388d.f79370e = ((b5) obj).field_appId;
        return obj;
    }
}
