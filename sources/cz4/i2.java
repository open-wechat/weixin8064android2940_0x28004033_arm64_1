package cz4;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes.dex */
public final class i2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f207149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f207150e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2 f207151f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(String str, k2 k2Var, Continuation continuation) {
        super(2, continuation);
        this.f207150e = str;
        this.f207151f = k2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i2(this.f207150e, this.f207151f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f207149d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f207149d = 1;
            if (kotlinx.coroutines.j1.b(300L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = this.f207150e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSMultiSearchViewUIC", "doSearch:%s", str);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        h2 h2Var = new h2(this.f207151f, str, null);
        this.f207149d = 2;
        if (kotlinx.coroutines.l.g(f3Var, h2Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
