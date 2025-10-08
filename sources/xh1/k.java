package xh1;

import android.content.Intent;
import android.graphics.Point;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.y0;
import wt.h0;

/* loaded from: classes13.dex */
public final class k implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f423766a = oh5.h.a(c.f423724d);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(xh1.k r2, android.view.View r3, yh1.b r4, kotlin.coroutines.Continuation r5) {
        /*
            r2.getClass()
            boolean r3 = r5 instanceof xh1.a
            if (r3 == 0) goto L16
            r3 = r5
            xh1.a r3 = (xh1.a) r3
            int r4 = r3.f423718f
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r4 & r0
            if (r1 == 0) goto L16
            int r4 = r4 - r0
            r3.f423718f = r4
            goto L1b
        L16:
            xh1.a r3 = new xh1.a
            r3.<init>(r2, r5)
        L1b:
            java.lang.Object r2 = r3.f423716d
            uh5.a r4 = uh5.a.f373049d
            int r3 = r3.f423718f
            oh5.f0 r4 = oh5.f0.f319900a
            if (r3 == 0) goto L37
            r4 = 1
            if (r3 != r4) goto L2f
            kotlin.ResultKt.throwOnFailure(r2)
            android.view.View r2 = (android.view.View) r2
            r2 = 0
            throw r2
        L2f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
        L37:
            kotlin.ResultKt.throwOnFailure(r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: xh1.k.a(xh1.k, android.view.View, yh1.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(xh1.k r29, int r30, android.view.View r31, wt.y r32, android.animation.AnimatorListenerAdapter r33) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xh1.k.b(xh1.k, int, android.view.View, wt.y, android.animation.AnimatorListenerAdapter):void");
    }

    public void c(Intent intent, View view, yh1.b bVar, k75.a aVar) {
        wt.y yVar = new wt.y();
        yVar.f416980c = intent;
        yVar.f416981d = view;
        d(yVar, bVar, aVar);
    }

    public void d(wt.y floatBallPageAnimationInfo, yh1.b bVar, k75.a aVar) {
        kotlin.jvm.internal.o.g(floatBallPageAnimationInfo, "floatBallPageAnimationInfo");
        View view = floatBallPageAnimationInfo.f416981d;
        m2.j("MicroMsg.FloatBallPageAnimationHelper", "enterPage contentView: %s", view);
        if (view == null) {
            j(aVar);
            return;
        }
        Intent intent = floatBallPageAnimationInfo.f416980c;
        if (!m.g(intent) && !floatBallPageAnimationInfo.f416978a) {
            m2.s("MicroMsg.FloatBallPageAnimationHelper", "enterPage not enterFromFloatBallWithAnimation and ignore", null);
            j(aVar);
            return;
        }
        boolean z16 = true;
        if (!(intent != null && intent.getIntExtra("key_enter_orientation", 0) == 1) && !floatBallPageAnimationInfo.f416979b) {
            m2.s("MicroMsg.FloatBallPageAnimationHelper", "enterPage orientation not portrait and ignore", null);
            j(aVar);
        } else {
            if (bVar != null && !bVar.b()) {
                m2.s("MicroMsg.FloatBallPageAnimationHelper", "enterPage pageAnimationAdapter needEnterAnimation false", null);
                j(aVar);
                return;
            }
            if (floatBallPageAnimationInfo.f416984g == null && !floatBallPageAnimationInfo.f416985h) {
                z16 = false;
            }
            floatBallPageAnimationInfo.f416985h = z16;
            i(view, 1, floatBallPageAnimationInfo, bVar, aVar);
        }
    }

    public boolean e(Intent intent, View view, Point point, yh1.b bVar, k75.a aVar) {
        m2.j("MicroMsg.FloatBallPageAnimationHelper", "exitPage contentView: %s", view);
        if (view == null) {
            j(aVar);
            return false;
        }
        if (bVar != null && !bVar.c()) {
            m2.s("MicroMsg.FloatBallPageAnimationHelper", "exitPage pageAnimationAdapter needExitAnimation false", null);
            j(aVar);
            return false;
        }
        wt.y yVar = new wt.y();
        yVar.f416981d = view;
        yVar.f416982e = point;
        return i(view, 2, yVar, bVar, aVar);
    }

    public boolean f(wt.y floatBallPageAnimationInfo, yh1.b bVar, k75.a aVar) {
        kotlin.jvm.internal.o.g(floatBallPageAnimationInfo, "floatBallPageAnimationInfo");
        View view = floatBallPageAnimationInfo.f416981d;
        m2.j("MicroMsg.FloatBallPageAnimationHelper", "exitPage contentView: %s", view);
        if (view == null) {
            j(aVar);
            return false;
        }
        if (bVar == null || bVar.c()) {
            floatBallPageAnimationInfo.f416985h = floatBallPageAnimationInfo.f416984g != null || floatBallPageAnimationInfo.f416985h;
            return i(view, 2, floatBallPageAnimationInfo, bVar, aVar);
        }
        m2.s("MicroMsg.FloatBallPageAnimationHelper", "exitPage pageAnimationAdapter needExitAnimation false", null);
        j(aVar);
        return false;
    }

    public final Point g(View view, Point point, boolean z16) {
        zh1.x xVarH;
        if (!z16 && view.getWidth() > 0 && view.getHeight() > 0 && (xVarH = h()) != null) {
            return xVarH.O(view.getWidth(), point);
        }
        return null;
    }

    public final zh1.x h() {
        return (zh1.x) ((oh5.n) this.f423766a).getValue();
    }

    public final boolean i(View view, int i16, wt.y yVar, yh1.b bVar, k75.a aVar) {
        Point point;
        zh1.x xVarH;
        boolean z16 = yVar.f416986i;
        Point pointK = yVar.f416982e;
        if (pointK != null) {
            point = pointK;
        } else if (z16 || (xVarH = h()) == null) {
            point = null;
        } else {
            pointK = xVarH.K();
            point = pointK;
        }
        if (point == null) {
            m2.e("MicroMsg.FloatBallPageAnimationHelper", "handlePageAnimation floatBallSize invalid", null);
            j(aVar);
            return false;
        }
        Point point2 = yVar.f416983f;
        if (i16 == 1) {
            kotlinx.coroutines.l.d(y0.b(), null, null, new d(this, view, bVar, null), 3, null);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimationHelper", "handlePageAnimation", "(Landroid/view/View;ILcom/tencent/mm/feature/ball/api/FloatBallPageAnimationInfo;Lcom/tencent/mm/plugin/ball/animation/api/IFloatBallPageAnimationAdapter;Lcom/tencent/mm/view/refreshLayout/listener/MMAnimatorListenerAdapter;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ball/animation/FloatBallPageAnimationHelper", "handlePageAnimation", "(Landroid/view/View;ILcom/tencent/mm/feature/ball/api/FloatBallPageAnimationInfo;Lcom/tencent/mm/plugin/ball/animation/api/IFloatBallPageAnimationAdapter;Lcom/tencent/mm/view/refreshLayout/listener/MMAnimatorListenerAdapter;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.getViewTreeObserver().addOnGlobalLayoutListener(new g(view, point2, this, point, z16, aVar, yVar, bVar, i16));
            return true;
        }
        Point pointG = point2 == null ? g(view, point, z16) : point2;
        m2.j("MicroMsg.FloatBallPageAnimationHelper", "handlePageAnimation contentView.width: %s, floatBallPosition: %s", Integer.valueOf(view.getWidth()), pointG);
        if (pointG == null || pointG.x == -1 || pointG.y == -1) {
            m2.e("MicroMsg.FloatBallPageAnimationHelper", "handlePageAnimation floatBallPosition invalid", null);
            j(aVar);
            return false;
        }
        if (!z16) {
            ah0.v.V(new h(this));
        }
        kotlinx.coroutines.l.d(y0.b(), null, null, new j(this, view, bVar, yVar, pointG, point, i16, aVar, null), 3, null);
        return true;
    }

    public final void j(k75.a aVar) {
        if (aVar != null) {
            aVar.a(null);
        }
    }
}
