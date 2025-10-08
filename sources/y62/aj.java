package y62;

import android.content.res.AssetManager;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class aj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f430239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kj f430240f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj(MMPAGView mMPAGView, kj kjVar, Continuation continuation) {
        super(2, continuation);
        this.f430239e = mMPAGView;
        this.f430240f = kjVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new aj(this.f430239e, this.f430240f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((aj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430238d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            boolean zA = x52.nl.f420402a.a(s65.x5.f352708x1);
            MMPAGView mMPAGView = this.f430239e;
            mMPAGView.o(zA);
            mMPAGView.setRepeatCount(-1);
            AssetManager assets = mMPAGView.getContext().getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView.k(assets, this.f430240f.f431122q);
            mMPAGView.d();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            zi ziVar = new zi(mMPAGView, null);
            this.f430238d = 1;
            if (kotlinx.coroutines.l.g(f3Var, ziVar, this) == aVar) {
                return aVar;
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
