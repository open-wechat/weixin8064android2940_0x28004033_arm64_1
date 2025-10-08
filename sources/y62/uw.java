package y62;

import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.e42;
import wq4.wy6;

/* loaded from: classes3.dex */
public final class uw extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431942d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gx f431943e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e42 f431944f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw(gx gxVar, e42 e42Var, Continuation continuation) {
        super(2, continuation);
        this.f431943e = gxVar;
        this.f431944f = e42Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new uw(this.f431943e, this.f431944f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((uw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431942d;
        e42 e42Var = this.f431944f;
        gx gxVar = this.f431943e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f431942d = 1;
            if (gx.O3(gxVar, e42Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FrameBubbleContentLayout frameBubbleContentLayoutQ3 = gxVar.Q3();
        if (!(frameBubbleContentLayoutQ3 != null && frameBubbleContentLayoutQ3.getVisibility() == 0)) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.u3 u3Var = yc2.u3.V;
            lf0.g gVar = new lf0.g();
            wy6 wy6Var = (wy6) e42Var.getCustom(0);
            gVar.h("extra_report_json", wy6Var != null ? wy6Var.getString(4) : null);
            yc2.p0.Zb(p0Var, u3Var, null, null, null, null, null, 0, 0L, gVar, null, null, null, false, null, 16126, null);
            FrameBubbleContentLayout frameBubbleContentLayoutQ32 = gxVar.Q3();
            if (frameBubbleContentLayoutQ32 != null) {
                frameBubbleContentLayoutQ32.e();
            }
            FrameBubbleContentLayout frameBubbleContentLayoutQ33 = gxVar.Q3();
            if (frameBubbleContentLayoutQ33 != null) {
                frameBubbleContentLayoutQ33.d();
            }
        }
        return oh5.f0.f319900a;
    }
}
