package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f79440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WAMagicBrushFrameLaunchParams f79441e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f79442f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(WAMagicBrushFrameLaunchParams wAMagicBrushFrameLaunchParams, com.tencent.mm.ipcinvoker.r rVar, Continuation continuation) {
        super(2, continuation);
        this.f79441e = wAMagicBrushFrameLaunchParams;
        this.f79442f = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f79441e, this.f79442f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f79440d;
        WAMagicBrushFrameLaunchParams params = this.f79441e;
        com.tencent.mm.ipcinvoker.r rVar = this.f79442f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                m mVar = new m();
                kotlin.jvm.internal.o.f(params, "$params");
                this.f79440d = 1;
                obj = mVar.b(params, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) obj;
            params.f79370e = appBrandSysConfigWC.f258267e;
            if (rVar != null) {
                rVar.a(new WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper(true, appBrandSysConfigWC, null, 4, null));
            }
        } catch (Exception e16) {
            if (rVar != null) {
                rVar.a(new WAMagicBrushFrameColdLaunchRuntimeLoaderProxy$WAMagicBrushFrameColdLaunchResultIPCWrapper(false, null, e16.getMessage(), 2, null));
            }
        }
        return oh5.f0.f319900a;
    }
}
