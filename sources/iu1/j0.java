package iu1;

import j1.p4;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.vr0;

/* loaded from: classes12.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f272486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f272487e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f272487e = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f272487e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272486d;
        l0 l0Var = this.f272487e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            g gVar = new g(2, null, l0Var.f272494e, 0, 0, 24, null);
            this.f272486d = 1;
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
        ((p4) l0Var.f272495f).setValue(Boolean.valueOf(((vr0) fVar.f66523d).getInteger(2) == 0));
        if (fVar.b()) {
            t1.i0 i0Var = l0Var.f272497h;
            LinkedList list = ((vr0) fVar.f66523d).getList(3);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            i0Var.addAll(l0.A3(l0Var, list));
            vc5.g.c("MicroMsg.FindersFeedViewModel", "next, isEnded: " + l0Var.f272495f);
            l0Var.f272494e = ((vr0) fVar.f66523d).getByteString(1);
        }
        ((p4) l0Var.f272496g).setValue(Boolean.FALSE);
        return oh5.f0.f319900a;
    }
}
