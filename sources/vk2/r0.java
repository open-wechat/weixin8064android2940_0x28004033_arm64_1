package vk2;

import android.content.Context;
import com.tencent.mm.feature.finder.live.z5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import sf2.j5;
import wk2.b4;
import wq4.cu2;

/* loaded from: classes3.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f383885d;

    /* renamed from: e */
    public final /* synthetic */ b4 f383886e;

    /* renamed from: f */
    public final /* synthetic */ j5 f383887f;

    /* renamed from: g */
    public final /* synthetic */ l1 f383888g;

    /* renamed from: h */
    public final /* synthetic */ j11.w0 f383889h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(b4 b4Var, j5 j5Var, l1 l1Var, j11.w0 w0Var, Continuation continuation) {
        super(2, continuation);
        this.f383886e = b4Var;
        this.f383887f = j5Var;
        this.f383888g = l1Var;
        this.f383889h = w0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(this.f383886e, this.f383887f, this.f383888g, this.f383889h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f383885d;
        j5 j5Var = this.f383887f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s00.a1 a1Var = (s00.a1) bv4.n0.c(s00.a1.class);
            Context context = this.f383886e.itemView.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            cu2 cu2Var = ((qd2.m0) j5Var).f335606v;
            this.f383885d = 1;
            if (((z5) a1Var).Fa(context, cu2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        l1 l1Var = this.f383888g;
        di5.p pVar = l1Var.f383837x;
        if (pVar != null) {
            pVar.invoke(new Integer(2), this.f383889h);
        }
        di5.l lVar = l1Var.A;
        if (lVar != null) {
            lVar.invoke(new Long(((qd2.m0) j5Var).f335607w));
        }
        return oh5.f0.f319900a;
    }
}
