package c81;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import yr.v3;

/* loaded from: classes6.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f20703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20704e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f20705f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f20706g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f20704e = str;
        this.f20705f = str2;
        this.f20706g = str3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f20704e, this.f20705f, this.f20706g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f20703d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = bv4.n0.c(v3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String str = this.f20704e;
            String str2 = this.f20705f;
            String str3 = this.f20706g;
            this.f20703d = 1;
            obj = com.tencent.mm.plugin.appbrand.jsapi.webview.i.f78960a.a(str, str2, str3, null, null, this);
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
