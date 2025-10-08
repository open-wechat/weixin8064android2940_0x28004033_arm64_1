package ep0;

import android.view.ViewGroup;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f222632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f222633e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f222634f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(g0 g0Var, ClipSegment clipSegment, Continuation continuation) {
        super(2, continuation);
        this.f222633e = g0Var;
        this.f222634f = clipSegment;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f222633e, this.f222634f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f222632d;
        g0 g0Var = this.f222633e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = g0Var.N;
            if (q2Var != null) {
                this.f222632d = 1;
                if (((b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                g0Var.f4(g0Var.l4());
                float f16 = g0Var.f222592J;
                ViewGroup viewGroupP4 = g0Var.p4();
                long jO4 = g0Var.o4();
                float f17 = 1;
                float f18 = f16 * f17;
                ClipSegment clipSegment = this.f222634f;
                float f19 = f18 / clipSegment.q1().getSize().f29312x;
                float f26 = f18 / clipSegment.q1().getSize().f29313y;
                float f27 = 2;
                float f28 = ((f17 - clipSegment.q1().getSize().f29312x) / f27) - clipSegment.q1().getOrigin().f29312x;
                float f29 = ((f17 - clipSegment.q1().getSize().f29313y) / f27) - clipSegment.q1().getOrigin().f29313y;
                viewGroupP4.setScaleX(f19);
                viewGroupP4.setScaleY(f26);
                viewGroupP4.setTranslationX(z1.k.d(jO4) * f19 * f28);
                viewGroupP4.setTranslationY(z1.k.b(jO4) * f26 * f29);
                g0Var.s4();
                g0Var.e4();
                jq0.p pVarG4 = g0Var.g4();
                pVarG4.f282081c = jq0.o.f282077d;
                ((jq0.l) pVarG4.f282088a).a();
                jq0.b bVarH4 = g0Var.h4();
                bVarH4.f282031i = jq0.a.f282021d;
                ((jq0.l) bVarH4.f282088a).a();
                m2.j("CropMaterialReferenceDrawer", "beginTrackingCropArea: ", null);
                g0Var.i4().l4().setText(js4.m.a(g0Var.getContext()).getString(R.string.mtn));
                g0Var.i4().l4().setVisibility(0);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f222632d = 2;
        if (j1.b(200L, this) == aVar) {
            return aVar;
        }
        g0Var.f4(g0Var.l4());
        float f162 = g0Var.f222592J;
        ViewGroup viewGroupP42 = g0Var.p4();
        long jO42 = g0Var.o4();
        float f172 = 1;
        float f182 = f162 * f172;
        ClipSegment clipSegment2 = this.f222634f;
        float f192 = f182 / clipSegment2.q1().getSize().f29312x;
        float f262 = f182 / clipSegment2.q1().getSize().f29313y;
        float f272 = 2;
        float f282 = ((f172 - clipSegment2.q1().getSize().f29312x) / f272) - clipSegment2.q1().getOrigin().f29312x;
        float f292 = ((f172 - clipSegment2.q1().getSize().f29313y) / f272) - clipSegment2.q1().getOrigin().f29313y;
        viewGroupP42.setScaleX(f192);
        viewGroupP42.setScaleY(f262);
        viewGroupP42.setTranslationX(z1.k.d(jO42) * f192 * f282);
        viewGroupP42.setTranslationY(z1.k.b(jO42) * f262 * f292);
        g0Var.s4();
        g0Var.e4();
        jq0.p pVarG42 = g0Var.g4();
        pVarG42.f282081c = jq0.o.f282077d;
        ((jq0.l) pVarG42.f282088a).a();
        jq0.b bVarH42 = g0Var.h4();
        bVarH42.f282031i = jq0.a.f282021d;
        ((jq0.l) bVarH42.f282088a).a();
        m2.j("CropMaterialReferenceDrawer", "beginTrackingCropArea: ", null);
        g0Var.i4().l4().setText(js4.m.a(g0Var.getContext()).getString(R.string.mtn));
        g0Var.i4().l4().setVisibility(0);
        return oh5.f0.f319900a;
    }
}
