package iu1;

import j1.p4;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.vr0;

/* loaded from: classes12.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f272489d;

    /* renamed from: e */
    public final /* synthetic */ l0 f272490e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f272490e = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k0(this.f272490e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272489d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g gVar = new g(0, null, null, 0, 0, 28, null);
            this.f272489d = 1;
            obj = ch0.h.b(gVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean zB = fVar.b();
        l0 l0Var = this.f272490e;
        if (zB) {
            l0Var.f272494e = ((vr0) fVar.f66523d).getByteString(1);
            l0Var.f272497h.clear();
            t1.i0 i0Var = l0Var.f272497h;
            LinkedList list = ((vr0) fVar.f66523d).getList(3);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            i0Var.addAll(l0.A3(l0Var, list));
            ((p4) l0Var.f272495f).setValue(Boolean.valueOf(((vr0) fVar.f66523d).getInteger(2) == 0));
            vc5.g.c("MicroMsg.FindersFeedViewModel", "refresh, isEnded: " + l0Var.f272495f);
        } else {
            ((p4) l0Var.f272498i).setValue(Boolean.TRUE);
        }
        ((p4) l0Var.f272496g).setValue(Boolean.FALSE);
        return oh5.f0.f319900a;
    }
}
