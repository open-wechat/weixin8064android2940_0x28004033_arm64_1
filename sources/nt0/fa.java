package nt0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.k74;

/* loaded from: classes.dex */
public final class fa extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f314225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f314226e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(String str, Continuation continuation) {
        super(2, continuation);
        this.f314226e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fa(this.f314226e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fa) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f314225d;
        boolean z16 = false;
        try {
        } catch (ch0.j e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RelatedWordDataStore", "getQueryIsToIntercept >> exception\uff0c " + e16.f23799g, null);
        }
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Object objL = rg0.j1.u().d().l(274436, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RelatedWordDataStore", "getQueryIsToIntercept >> region: " + objL, null);
            if (!objL.equals("CN")) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RelatedWordDataStore", "no CN to intercept", null);
                return Boolean.valueOf(z16);
            }
            z8 z8Var = new z8(this.f314226e, "CN");
            this.f314225d = 1;
            obj = ch0.h.a(z8Var, 0L, null, this, 3, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        k74 k74Var = (k74) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RelatedWordDataStore", "response: " + k74Var.f402952e, null);
        if (k74Var.f402952e > 0) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
