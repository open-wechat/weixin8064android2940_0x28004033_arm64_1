package b72;

import android.view.View;
import com.tencent.mm.plugin.finder.live.controller.anchormilestoneshare.view.AnchorMilestoneShareView;
import com.tencent.mm.view.MMPAGView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.ts1;

/* loaded from: classes9.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f12869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ts1 f12870e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AnchorMilestoneShareView f12871f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f12872g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f12873h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ts1 ts1Var, AnchorMilestoneShareView anchorMilestoneShareView, MMPAGView mMPAGView, View view, Continuation continuation) {
        super(2, continuation);
        this.f12870e = ts1Var;
        this.f12871f = anchorMilestoneShareView;
        this.f12872g = mMPAGView;
        this.f12873h = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f12870e, this.f12871f, this.f12872g, this.f12873h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f12869d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o0 o0Var = p1.f293216c;
            b bVar = new b(this.f12870e, this.f12871f, this.f12872g, this.f12873h, null);
            this.f12869d = 1;
            if (kotlinx.coroutines.l.g(o0Var, bVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
