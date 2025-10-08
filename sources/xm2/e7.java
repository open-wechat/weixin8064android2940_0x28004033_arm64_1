package xm2;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.video.FinderVLogCompositionPlayView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class e7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f424891d;

    /* renamed from: e, reason: collision with root package name */
    public int f424892e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l65.w f424893f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderVLogCompositionPlayView f424894g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(l65.w wVar, FinderVLogCompositionPlayView finderVLogCompositionPlayView, Continuation continuation) {
        super(2, continuation);
        this.f424893f = wVar;
        this.f424894g = finderVLogCompositionPlayView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e7(this.f424893f, this.f424894g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.h0 h0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f424892e;
        FinderVLogCompositionPlayView finderVLogCompositionPlayView = this.f424894g;
        l65.w wVar = this.f424893f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
            h0Var2.f292782d = wVar.f296267n;
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293216c;
            d7 d7Var = new d7(wVar, finderVLogCompositionPlayView, h0Var2, null);
            this.f424891d = h0Var2;
            this.f424892e = 1;
            if (kotlinx.coroutines.l.g(o0Var, d7Var, this) == aVar) {
                return aVar;
            }
            h0Var = h0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            h0Var = (kotlin.jvm.internal.h0) this.f424891d;
            ResultKt.throwOnFailure(obj);
        }
        wVar.f296267n = (Bitmap) h0Var.f292782d;
        finderVLogCompositionPlayView.K = false;
        super/*com.tencent.mm.videocomposition.play.VideoCompositionPlayView*/.l(wVar);
        return oh5.f0.f319900a;
    }
}
