package xz3;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class b implements zv3.a {

    /* renamed from: a */
    public final /* synthetic */ g f428516a;

    public b(g gVar) {
        this.f428516a = gVar;
    }

    @Override // zv3.a
    public Rect a() {
        View view;
        View view2;
        View view3;
        g gVar = this.f428516a;
        SnsMethodCalculate.markStartTimeMs("onGetAnimDiplayRect", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$animTouchRectProvider$1");
        try {
            vu3.d dVarA = gVar.A();
            int width = (dVarA == null || (view3 = dVarA.f386233x) == null) ? 0 : view3.getWidth();
            int[] iArr = new int[2];
            vu3.d dVarA2 = gVar.A();
            if (dVarA2 != null && (view2 = dVarA2.f386233x) != null) {
                view2.getLocationOnScreen(iArr);
            }
            int[] iArr2 = new int[2];
            vu3.d dVarA3 = gVar.A();
            View viewFindViewById = (dVarA3 == null || (view = dVarA3.f386233x) == null) ? null : view.findViewById(R.id.afc);
            if (viewFindViewById != null) {
                viewFindViewById.getLocationOnScreen(iArr2);
                g.x(gVar).set(0, 0, width, (iArr2[1] + viewFindViewById.getHeight()) - iArr[1]);
                m2.j(gVar.j(), "onGetAnimDiplayRect, locRoot is " + iArr[0] + ", " + iArr[1] + ", locComment is " + iArr2[0] + ", " + iArr2[1] + ", ret is " + g.x(gVar), null);
                Rect rectX = g.x(gVar);
                SnsMethodCalculate.markEndTimeMs("onGetAnimDiplayRect", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$animTouchRectProvider$1");
                return rectX;
            }
        } catch (Throwable th6) {
            m2.e(gVar.j(), "onGetAnimDiplayRect, exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("onGetAnimDiplayRect", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$animTouchRectProvider$1");
        return null;
    }

    @Override // zv3.a
    public Point b() {
        View view;
        f9 f9Var;
        g gVar = this.f428516a;
        SnsMethodCalculate.markStartTimeMs("onGetCoordOffset", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$animTouchRectProvider$1");
        try {
            vu3.d dVarA = gVar.A();
            if (((dVarA == null || (f9Var = dVarA.f386224o) == null) ? null : f9Var.f158533d) != null) {
                SnsMethodCalculate.markStartTimeMs("access$getParticleAnimContainer$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                FrameLayout frameLayout = gVar.f428530u;
                SnsMethodCalculate.markEndTimeMs("access$getParticleAnimContainer$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                if (frameLayout != null) {
                    int[] iArr = new int[2];
                    f9 f9Var2 = gVar.A().f386224o;
                    if (f9Var2 != null && (view = f9Var2.f158533d) != null) {
                        view.getLocationOnScreen(iArr);
                    }
                    int[] iArr2 = new int[2];
                    SnsMethodCalculate.markStartTimeMs("access$getParticleAnimContainer$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                    FrameLayout frameLayout2 = gVar.f428530u;
                    SnsMethodCalculate.markEndTimeMs("access$getParticleAnimContainer$p", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent");
                    if (frameLayout2 != null) {
                        frameLayout2.getLocationOnScreen(iArr2);
                    }
                    m2.j(gVar.j(), "onGetCoordOffset, contentLoc is " + iArr[0] + ", " + iArr[1] + ", animLoc is " + iArr2[0] + ", " + iArr2[1], null);
                    g.y(gVar).x = iArr[0] - iArr2[0];
                    g.y(gVar).y = iArr[1] - iArr2[1];
                }
            }
        } catch (Throwable th6) {
            m2.e(gVar.j(), "onGetCoordOffset, exp is " + th6, null);
        }
        Point pointY = g.y(gVar);
        SnsMethodCalculate.markEndTimeMs("onGetCoordOffset", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.gesture.AdBreakFrameGestureComponent$animTouchRectProvider$1");
        return pointY;
    }
}
