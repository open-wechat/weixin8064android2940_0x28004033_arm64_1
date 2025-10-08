package de2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ev0;

/* loaded from: classes3.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f210540d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k4 f210541e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f210542f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f210543g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f210544h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f210545i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ev0 f210546m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f210547n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f210548o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(k4 k4Var, boolean z16, int i16, boolean z17, String str, ev0 ev0Var, int i17, String str2, Continuation continuation) {
        super(2, continuation);
        this.f210541e = k4Var;
        this.f210542f = z16;
        this.f210543g = i16;
        this.f210544h = z17;
        this.f210545i = str;
        this.f210546m = ev0Var;
        this.f210547n = i17;
        this.f210548o = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f210541e, this.f210542f, this.f210543g, this.f210544h, this.f210545i, this.f210546m, this.f210547n, this.f210548o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f210540d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k4 k4Var = this.f210541e;
            com.tencent.mm.sdk.platformtools.m2.j(k4Var.f210430f, "isReadyPluginCountDownOk startCollect", null);
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.v0) k4Var.c(zd2.v0.class)).f444237v5;
            u uVar = new u(this.f210541e, this.f210542f, this.f210543g, this.f210544h, this.f210545i, this.f210546m, this.f210547n, this.f210548o);
            this.f210540d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(uVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
