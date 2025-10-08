package lt1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f300304d;

    /* renamed from: e */
    public final /* synthetic */ String f300305e;

    /* renamed from: f */
    public final /* synthetic */ String f300306f;

    /* renamed from: g */
    public final /* synthetic */ g0 f300307g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String str, String str2, g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f300305e = str;
        this.f300306f = str2;
        this.f300307g = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f300305e, this.f300306f, this.f300307g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300304d;
        g0 g0Var = this.f300307g;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.f300305e;
                String str2 = this.f300306f;
                String str3 = g0Var.f300329g;
                if (str3 == null) {
                    str3 = "";
                }
                it1.a aVar2 = new it1.a(str, str2, "CNY_EXPRESSION", str3);
                this.f300304d = 1;
                obj = ht1.d.a(aVar2, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            pp.l lVar = (pp.l) obj;
            m2.s("MicroMsg.SpringLuckyEggViewModel", "accept coupon result: " + lVar.f329312d, null);
            if (lVar.f329312d == 0) {
                g0Var.f300338s.setValue(Boolean.TRUE);
                g0Var.f300332m.postValue(jt1.a.f284116d);
            } else {
                g0Var.f300332m.postValue(jt1.a.f284117e);
            }
        } catch (ht1.a e16) {
            g0Var.getClass();
            androidx.lifecycle.j0 j0Var = g0Var.f300332m;
            if (e16.f264760d > 0) {
                j0Var.postValue(jt1.a.f284118f);
            } else {
                j0Var.postValue(jt1.a.f284117e);
            }
            m2.s("MicroMsg.SpringLuckyEggViewModel", "Unable to accept money", null);
        }
        return oh5.f0.f319900a;
    }
}
