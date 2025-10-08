package s65;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.animation.LinearInterpolator;
import com.tencent.wxmm.v2helper;
import java.util.Stack;
import org.chromium.net.NetError;

/* loaded from: classes13.dex */
public final class m5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q5 f352562d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(q5 q5Var) {
        super(0);
        this.f352562d = q5Var;
    }

    @Override // di5.a
    public Object invoke() {
        gk.g0 g0Var;
        q5 q5Var = this.f352562d;
        qq4.q presenter = q5Var.getPresenter();
        if (presenter != null && (g0Var = (gk.g0) ((qq4.n) presenter).d(q5Var.getTargetFeatureType())) != null) {
            ul.m mVarD = g0Var.d();
            ul.t tVar = mVarD instanceof ul.t ? (ul.t) mVarD : null;
            if (tVar != null) {
                Stack stack = tVar.f373974f;
                StringBuilder sb6 = new StringBuilder("doOnRestoreLastItem: item deleted=");
                sb6.append(!stack.empty());
                String string = sb6.toString();
                String str = q5Var.f352602x;
                com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
                if (stack.empty()) {
                    gf0.f fVarG = tVar.g();
                    if (fVarG != null) {
                        com.tencent.mm.sdk.platformtools.m2.j(g0Var.P, "doRestoreInitialAnim: ", null);
                        g0Var.D(true);
                        float fB = fVarG.f237923p;
                        if (fVarG instanceof hf0.a) {
                            hf0.a aVar = (hf0.a) fVarG;
                            fB = aVar.B(aVar.f237922o);
                        }
                        int i16 = fVarG.f237921n;
                        float f16 = (0.0f - i16) % v2helper.VOIP_ENC_HEIGHT_LV1;
                        if (f16 > 180.0f) {
                            i16 += v2helper.VOIP_ENC_HEIGHT_LV1;
                        } else if (f16 < -180.0f) {
                            i16 += NetError.ERR_HTTP2_INADEQUATE_TRANSPORT_SECURITY;
                        }
                        uj.i iVar = g0Var.R;
                        iVar.f373358a = true;
                        PointF pointF = fVarG.f237920m;
                        kotlin.jvm.internal.o.f(pointF, "getPoint(...)");
                        if (fVarG.f237932y == null) {
                            PointF pointF2 = fVarG.f237920m;
                            fVarG.z(pointF2.x, pointF2.y);
                        }
                        PointF pointF3 = fVarG.f237932y;
                        kotlin.jvm.internal.o.f(pointF3, "getInitialCommitPoint(...)");
                        float f17 = fVarG.f237922o;
                        String strS = fVarG.s();
                        kotlin.jvm.internal.o.f(strS, "getEmojiId(...)");
                        float f18 = pointF.x;
                        float f19 = pointF.y;
                        float f26 = pointF3.x;
                        float f27 = pointF3.y;
                        iVar.f373365f = f26 - f18;
                        float f28 = f27 - f19;
                        float[] fArr = iVar.f373368i;
                        fArr[0] = i16;
                        fArr[1] = 0.0f;
                        float[] fArr2 = iVar.f373369j;
                        fArr2[0] = f17;
                        fArr2[1] = fB;
                        iVar.f373364e = strS;
                        if (iVar.f373358a) {
                            iVar.f373359b = true;
                            ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofFloat("deltaY", 0.0f, f28), PropertyValuesHolder.ofFloat("deltaX", 0.0f, iVar.f373365f), PropertyValuesHolder.ofFloat("scaleY", fArr2[0], fArr2[1]), PropertyValuesHolder.ofFloat("scaleX", fArr2[0], fArr2[1]), PropertyValuesHolder.ofFloat("rotation", fArr[0], fArr[1]));
                            iVar.f373363d = valueAnimatorOfPropertyValuesHolder;
                            if (valueAnimatorOfPropertyValuesHolder != null) {
                                valueAnimatorOfPropertyValuesHolder.addUpdateListener(new uj.g(iVar));
                            }
                            ValueAnimator valueAnimator = iVar.f373363d;
                            if (valueAnimator != null) {
                                valueAnimator.addListener(new uj.h(iVar));
                            }
                            ValueAnimator valueAnimator2 = iVar.f373363d;
                            if (valueAnimator2 != null) {
                                valueAnimator2.setInterpolator(new LinearInterpolator());
                            }
                            ValueAnimator valueAnimator3 = iVar.f373363d;
                            if (valueAnimator3 != null) {
                                valueAnimator3.setDuration(100L);
                            }
                            ValueAnimator valueAnimator4 = iVar.f373363d;
                            if (valueAnimator4 != null) {
                                valueAnimator4.start();
                            }
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j(str, "doOnRestoreLastItem: error. no item", null);
                    }
                } else {
                    gf0.f fVar = (gf0.f) stack.pop();
                    if (fVar != null) {
                        hf0.a aVar2 = fVar instanceof hf0.a ? (hf0.a) fVar : null;
                        if (aVar2 != null) {
                            if (aVar2.f237932y == null) {
                                PointF pointF4 = aVar2.f237920m;
                                aVar2.z(pointF4.x, pointF4.y);
                            }
                            PointF pointF5 = aVar2.f237932y;
                            float f29 = pointF5.x;
                            if (pointF5 == null) {
                                PointF pointF6 = aVar2.f237920m;
                                aVar2.z(pointF6.x, pointF6.y);
                            }
                            aVar2.x(f29, aVar2.f237932y.y);
                            float fB2 = aVar2.B(aVar2.f237922o);
                            aVar2.f237922o = fB2;
                            if (fB2 < aVar2.f237928u) {
                                aVar2.f237928u = fB2;
                            }
                            aVar2.f237921n = 0;
                            aVar2.f237929v = false;
                            aVar2.E = false;
                        }
                        tVar.add(fVar);
                    }
                    ((qq4.n) g0Var.f247721a).f339129a.getBaseBoardView().invalidate();
                }
            }
        }
        q5.e(q5Var, nt0.p2.f314405r, false, 2, null);
        return oh5.f0.f319900a;
    }
}
