package cf1;

import bd0.p1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f23360d;

    /* renamed from: e */
    public final /* synthetic */ a0 f23361e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f23361e = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f23361e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objH;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f23360d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f23360d = 1;
            jf1.a aVar2 = a0.f23297i;
            a0 a0Var = this.f23361e;
            a0Var.getClass();
            m2.j("MicroMsg.BizAudioRouter", "start to destroyEngine", null);
            p1 p1Var = a0Var.f23301f;
            a0Var.f23301f = null;
            if (p1Var == null || (objH = p1Var.h(a0Var.f23302g, this)) != aVar) {
                objH = f0Var;
            }
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
