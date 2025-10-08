package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.app.Activity;
import androidx.activity.ComponentActivity;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f76962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f76963e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ RecordConfigProvider f76964f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e65.b f76965g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(Activity activity, RecordConfigProvider recordConfigProvider, e65.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f76963e = activity;
        this.f76964f = recordConfigProvider;
        this.f76965g = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f76963e, this.f76964f, this.f76965g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f76962d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e80.w0 w0Var = (e80.w0) bv4.n0.c(e80.w0.class);
            Activity activity = this.f76963e;
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type androidx.activity.ComponentActivity");
            RecordConfigProvider provider = this.f76964f;
            kotlin.jvm.internal.o.f(provider, "$provider");
            this.f76962d = 1;
            obj = ((d80.d2) w0Var).aa((ComponentActivity) activity, provider, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        e80.g1 g1Var = (e80.g1) obj;
        int i17 = g1Var.f219659b;
        e65.b bVar = this.f76965g;
        if (i17 == 0) {
            bVar.c(v.f77244a);
        } else if (i17 == -1 && g1Var.f219660c == 0) {
            e80.f1 f1VarA = g1Var.a();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.ChooseMediaWorkFlow", "print model info:" + f1VarA, null);
            kotlin.jvm.internal.o.d(f1VarA);
            String str = f1VarA.f219648b;
            kotlin.jvm.internal.o.d(str);
            bVar.c(new x(ph5.b0.c(new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str))), 2));
        } else {
            bVar.c(new w("get null sight capture result"));
        }
        return oh5.f0.f319900a;
    }
}
