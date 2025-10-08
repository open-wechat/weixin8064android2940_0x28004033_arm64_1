package p42;

import com.tencent.mm.plugin.finder.extension.reddot.m9;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RenderView f324301d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f324302e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(RenderView renderView, long j16, Continuation continuation) {
        super(2, continuation);
        this.f324301d = renderView;
        this.f324302e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f324301d, this.f324302e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long j16 = this.f324302e;
        RenderView renderView = this.f324301d;
        renderView.post(new l0(renderView, j16));
        renderView.setHasInit(true);
        androidx.lifecycle.j0 j0Var = m9.f99932a;
        m9.f99932a.setValue(new oh5.l(new Integer(renderView.hashCode()), Boolean.TRUE));
        return oh5.f0.f319900a;
    }
}
