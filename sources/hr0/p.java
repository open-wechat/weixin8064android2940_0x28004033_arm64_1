package hr0;

import com.tencent.maas.camstudio.MJBeautyAdjustmentDesc;
import com.tencent.mm.R;
import jr0.z7;
import js0.m7;
import js0.s6;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes6.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f264478d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f264479e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f264480f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f264481g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ yq0.w f264482h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(c0 c0Var, di5.a aVar, yq0.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f264480f = c0Var;
        this.f264481g = aVar;
        this.f264482h = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        p pVar = new p(this.f264480f, this.f264481g, this.f264482h, continuation);
        pVar.f264479e = obj;
        return pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264478d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        c0 c0Var = this.f264480f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                yq0.w wVar = this.f264482h;
                Result.Companion companion = Result.INSTANCE;
                z7 z7Var = c0Var.f264416g;
                this.f264478d = 1;
                if (z7Var.l0(wVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        if (((oh5.f0) objM311constructorimpl) == null) {
            u7.g(c0Var.f426200d.getContext(), c0Var.f426200d.getContext().getString(R.string.htc));
        }
        this.f264481g.invoke();
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        MJBeautyAdjustmentDesc beautyDesc = c0Var.f264416g.S;
        m7 m7Var = (m7) l0Var;
        m7Var.getClass();
        kotlin.jvm.internal.o.g(beautyDesc, "beautyDesc");
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new s6(m7Var, beautyDesc, null), 3, null);
        return f0Var;
    }
}
