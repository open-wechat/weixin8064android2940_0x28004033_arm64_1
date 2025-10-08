package a95;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class o extends vh5.l implements di5.u {

    /* renamed from: d */
    public int f1900d;

    /* renamed from: e */
    public /* synthetic */ int f1901e;

    /* renamed from: f */
    public /* synthetic */ int f1902f;

    /* renamed from: g */
    public /* synthetic */ int f1903g;

    /* renamed from: h */
    public /* synthetic */ int f1904h;

    /* renamed from: i */
    public /* synthetic */ boolean f1905i;

    /* renamed from: m */
    public final /* synthetic */ r f1906m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(r rVar, Continuation continuation) {
        super(7, continuation);
        this.f1906m = rVar;
    }

    @Override // di5.u
    public Object K(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        int iIntValue = ((Number) obj2).intValue();
        int iIntValue2 = ((Number) obj3).intValue();
        int iIntValue3 = ((Number) obj4).intValue();
        int iIntValue4 = ((Number) obj5).intValue();
        boolean zBooleanValue = ((Boolean) obj6).booleanValue();
        o oVar = new o(this.f1906m, (Continuation) obj7);
        oVar.f1901e = iIntValue;
        oVar.f1902f = iIntValue2;
        oVar.f1903g = iIntValue3;
        oVar.f1904h = iIntValue4;
        oVar.f1905i = zBooleanValue;
        return oVar.invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1900d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            int i17 = this.f1901e;
            int i18 = this.f1902f;
            int i19 = this.f1903g;
            int i26 = this.f1904h;
            boolean z16 = this.f1905i;
            r rVar = this.f1906m;
            rVar.f1933l = 0;
            a1 a1Var = rVar.f1923b;
            if (a1Var != null) {
                this.f1900d = 1;
                if (a1Var.d(i17, i18, i19, i26, z16, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
