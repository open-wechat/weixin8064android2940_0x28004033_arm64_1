package y62;

import android.content.res.AssetManager;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class gj extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f430739d;

    /* renamed from: e */
    public final /* synthetic */ MMPAGView f430740e;

    /* renamed from: f */
    public final /* synthetic */ kj f430741f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj(MMPAGView mMPAGView, kj kjVar, Continuation continuation) {
        super(2, continuation);
        this.f430740e = mMPAGView;
        this.f430741f = kjVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gj(this.f430740e, this.f430741f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((gj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430739d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            boolean zA = x52.nl.f420402a.a(s65.x5.f352711y1);
            MMPAGView mMPAGView = this.f430740e;
            mMPAGView.o(zA);
            mMPAGView.setRepeatCount(-1);
            AssetManager assets = mMPAGView.getContext().getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView.k(assets, this.f430741f.f431122q);
            mMPAGView.d();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            fj fjVar = new fj(mMPAGView, null);
            this.f430739d = 1;
            if (kotlinx.coroutines.l.g(f3Var, fjVar, this) == aVar) {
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
