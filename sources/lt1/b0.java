package lt1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f300309d;

    /* renamed from: e */
    public final /* synthetic */ long f300310e;

    /* renamed from: f */
    public final /* synthetic */ g0 f300311f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(long j16, g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f300310e = j16;
        this.f300311f = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f300310e, this.f300311f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        androidx.lifecycle.j0 j0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300309d;
        g0 g0Var = this.f300311f;
        try {
            try {
            } catch (ht1.a e16) {
                m2.s("MicroMsg.SpringLuckyEggViewModel", "unable to accept money: " + e16.getMessage(), null);
                g0Var.f300331i.setValue(Boolean.FALSE);
                j0Var = g0Var.f300338s;
            }
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                long j16 = this.f300310e;
                String str = g0Var.f300329g;
                if (str == null) {
                    str = "";
                }
                it1.e eVar = new it1.e("", 1, j16, str);
                this.f300309d = 1;
                if (ht1.d.a(eVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    if (i16 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    g0Var.f300331i.setValue(Boolean.FALSE);
                    j0Var = g0Var.f300338s;
                    j0Var.setValue(Boolean.TRUE);
                    return oh5.f0.f319900a;
                }
                ResultKt.throwOnFailure(obj);
            }
            long j17 = g0Var.f300339t;
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() - j17;
            if (jCurrentTimeMillis < 2000) {
                this.f300309d = 2;
                if (j1.b(2000 - jCurrentTimeMillis, this) == aVar) {
                    return aVar;
                }
            }
            g0Var.f300331i.setValue(Boolean.FALSE);
            j0Var = g0Var.f300338s;
            j0Var.setValue(Boolean.TRUE);
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            g0Var.f300331i.setValue(Boolean.FALSE);
            g0Var.f300338s.setValue(Boolean.TRUE);
            throw th6;
        }
    }
}
