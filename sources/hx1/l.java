package hx1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.pm3;
import zk5.c0;
import zk5.w;

/* loaded from: classes13.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f265567d;

    /* renamed from: e */
    public final /* synthetic */ r f265568e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(r rVar, Continuation continuation) {
        super(2, continuation);
        this.f265568e = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f265568e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objJ;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f265567d;
        r rVar = this.f265568e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w wVar = rVar.f265581c;
            this.f265567d = 1;
            objJ = ((zk5.k) wVar).j(this);
            if (objJ == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objJ = ((c0) obj).f445939a;
        }
        pm3 pm3Var = (pm3) c0.b(objJ);
        if (pm3Var != null) {
            try {
                g gVar = rVar.f265553a;
                if (gVar != null) {
                    ((kx1.c) gVar).a(f.a(pm3Var));
                }
                Thread.currentThread().getId();
            } catch (Exception e16) {
                m2.e("MicroMsg.NewMsgQ", "onMsg err " + e16, null);
            }
        }
        return f0.f319900a;
    }
}
