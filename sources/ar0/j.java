package ar0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.fragment.MaterialImportPreviewFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RingProgressView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.ez0;

/* loaded from: classes6.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ez0 f8754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MaterialImportPreviewFragment f8755e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ez0 ez0Var, MaterialImportPreviewFragment materialImportPreviewFragment, Continuation continuation) {
        super(2, continuation);
        this.f8754d = ez0Var;
        this.f8755e = materialImportPreviewFragment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f8754d, this.f8755e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("handleOnAIGCTaskQuery ");
        ez0 ez0Var = this.f8754d;
        sb6.append(ez0Var.getInteger(7));
        sb6.append(' ');
        sb6.append(ez0Var.getInteger(6));
        m2.j("MaterialImportPreviewFragment", sb6.toString(), null);
        float f16 = ji5.p.f(ez0Var.getInteger(7), 0, 100) / 100.0f;
        RingProgressView ringProgressView = (RingProgressView) this.f8755e.f65562i.getValue();
        if (ringProgressView != null) {
            ringProgressView.progress = (int) (ji5.p.e(f16, 0.0f, 1.0f) * 100);
            ringProgressView.invalidate();
        }
        return f0.f319900a;
    }
}
