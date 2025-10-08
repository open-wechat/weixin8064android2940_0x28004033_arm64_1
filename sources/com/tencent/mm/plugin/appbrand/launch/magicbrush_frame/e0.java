package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Locale;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f79399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t91.z f79400e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vb1.y f79401f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WAMagicBrushFrameLaunchParams f79402g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(t91.z zVar, vb1.y yVar, WAMagicBrushFrameLaunchParams wAMagicBrushFrameLaunchParams, Continuation continuation) {
        super(2, continuation);
        this.f79400e = zVar;
        this.f79401f = yVar;
        this.f79402g = wAMagicBrushFrameLaunchParams;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f79400e, this.f79401f, this.f79402g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f79399d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t91.z zVar = this.f79400e;
            this.f79399d = 1;
            obj = zVar.b(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zBooleanValue) {
            m2.s("MicroMsg.WAMagicBrushFrameLauncher", "bizHostImpl.ensureMBServiceReady()==false, bizInstance:".concat(this.f79400e.c()), null);
            return f0Var;
        }
        vb1.h hVarD = this.f79401f.d();
        t91.z cb6 = this.f79400e;
        kotlin.jvm.internal.o.g(cb6, "cb");
        hVarD.f380756h.add(cb6);
        t91.z zVar2 = this.f79400e;
        vb1.y yVar = this.f79401f;
        zVar2.f362735j = new d0(yVar, zVar2);
        String lowerCase = com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.b(yVar.f380787g).toString().toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        t91.z zVar3 = this.f79400e;
        String strC = this.f79401f.c();
        JSONObject jSONObject = (JSONObject) ((oh5.n) this.f79401f.f380795o).getValue();
        zVar3.getClass();
        zVar3.e(new t91.x(zVar3, strC, lowerCase, jSONObject));
        t91.z zVar4 = this.f79400e;
        String strC2 = this.f79401f.c();
        String str = this.f79402g.f79373h;
        WxaPkgWrappingInfo appPkgInfo = this.f79401f.e().f258277r;
        kotlin.jvm.internal.o.f(appPkgInfo, "appPkgInfo");
        zVar4.getClass();
        zVar4.e(new t91.t(zVar4, strC2, lowerCase, str, appPkgInfo));
        return f0Var;
    }
}
