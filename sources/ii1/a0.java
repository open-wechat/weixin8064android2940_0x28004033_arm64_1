package ii1;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.plugin.ball.view.ContentFloatBallRecyclerView;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import ji1.c0;

/* loaded from: classes13.dex */
public interface a0 {
    static void a(a0 a0Var, boolean z16, int i16, Integer num, Integer num2, boolean z17, boolean z18, boolean z19, int i17, Object obj) {
        Integer num3;
        boolean z26;
        z zVar;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateByOverScrollStart");
        }
        Integer num4 = (i17 & 4) != 0 ? null : num;
        Integer num5 = (i17 & 8) != 0 ? null : num2;
        boolean z27 = (i17 & 16) != 0 ? true : z17;
        boolean z28 = (i17 & 32) != 0 ? false : z18;
        boolean z29 = (i17 & 64) != 0 ? false : z19;
        z zVar2 = (z) a0Var;
        ContentFloatBallView contentFloatBallView = zVar2.f270243f;
        if (contentFloatBallView == null) {
            return;
        }
        ContentFloatBallRecyclerView contentFloatBallRecyclerView = zVar2.f270241d;
        Object layoutManager = contentFloatBallRecyclerView != null ? contentFloatBallRecyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int itemCount = linearLayoutManager.getItemCount();
        int floatBallCurrentWidth = contentFloatBallView.getFloatBallCurrentWidth() - contentFloatBallView.getFloatBallWidth();
        float collapseScale = contentFloatBallView.getCollapseScale();
        int iN = contentFloatBallView.n(false);
        if (!z16 && z28) {
            iN += floatBallCurrentWidth;
        }
        int iN2 = contentFloatBallView.n(true);
        if (!z16 && !z28) {
            iN2 -= floatBallCurrentWidth;
        }
        int i18 = iN2;
        float floatBallWidth = ((contentFloatBallView.getFloatBallWidth() + iN) - c0.f280157i) + b.f270191e;
        if (num5 != null) {
            if (num5.intValue() > iN) {
                iN = num5.intValue();
            }
            if (num5.intValue() > floatBallWidth) {
                floatBallWidth = num5.intValue();
            }
        }
        float f16 = 1.0f;
        float fMin = Math.min(1.0f, Math.max(0.0f, ((i16 - iN) * 1.0f) / (i18 - iN)));
        float f17 = i16;
        if (f17 >= floatBallWidth) {
            float fMin2 = Math.min(1.0f, Math.max(0.0f, (f17 - floatBallWidth) / (i18 - floatBallWidth)));
            float f18 = ((collapseScale - 1.0f) * fMin2) + 1.0f;
            int i19 = 0;
            while (i19 < itemCount) {
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i19);
                View viewG = zVar2.g(viewFindViewByPosition);
                float f19 = 1.0f - fMin;
                float fD = zVar2.d(i19, z16, itemCount) + ((0 - r4) * f19);
                if (viewG != null) {
                    viewG.setPivotX(0.0f);
                    viewG.setPivotY(viewG.getHeight() / 2.0f);
                    viewG.setScaleX(f18);
                    viewG.setScaleY(f18);
                    viewG.setTranslationX(fD);
                    viewG.setTranslationY(0.0f);
                }
                zVar2.r(z16, viewFindViewByPosition, i19, itemCount, f19, z29);
                int i26 = i19;
                float f26 = f18;
                zVar2.o(z16, viewFindViewByPosition, i26, itemCount, fMin2, f26, z29);
                i19 = i26 + 1;
                itemCount = itemCount;
                zVar2 = zVar2;
                f18 = f26;
                linearLayoutManager = linearLayoutManager;
                z27 = z27;
                num4 = num4;
                f16 = 1.0f;
            }
            num3 = num4;
            float f27 = f16;
            z26 = z27;
            float f28 = f18;
            zVar = zVar2;
            zVar.t(f27 - fMin2, z29);
            if (z29) {
                zVar.n(z16, true, fMin2, f28, z28);
            } else {
                zVar.n(z16, true, 0.0f, f28, z28);
            }
        } else {
            num3 = num4;
            z26 = z27;
            zVar = zVar2;
            for (int i27 = 0; i27 < itemCount; i27++) {
                View viewFindViewByPosition2 = linearLayoutManager.findViewByPosition(i27);
                float f29 = 1.0f - fMin;
                zVar.s(zVar.g(viewFindViewByPosition2), zVar.d(i27, z16, itemCount) + ((0 - r0) * f29));
                zVar.r(z16, viewFindViewByPosition2, i27, itemCount, f29, z29);
                zVar.o(z16, viewFindViewByPosition2, i27, itemCount, 0.0f, 1.0f, z29);
            }
            zVar.t(1.0f, z29);
            zVar.n(z16, true, 0.0f, 1.0f, z28);
        }
        zVar.q(true, 1.0f - fMin);
        ContentFloatBallView contentFloatBallView2 = zVar.f270243f;
        if (contentFloatBallView2 != null) {
            ContentFloatBallView.Q(contentFloatBallView2, i16, num3, false, z26, true, false, 32, null);
        }
    }

    static void b(a0 a0Var, boolean z16, int i16, Integer num, Integer num2, boolean z17, boolean z18, boolean z19, int i17, Object obj) {
        z zVar;
        float f16;
        boolean z26;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateByOverScrollEnd");
        }
        Integer num3 = (i17 & 4) != 0 ? null : num;
        Integer num4 = (i17 & 8) != 0 ? null : num2;
        boolean z27 = (i17 & 16) != 0 ? true : z17;
        boolean z28 = (i17 & 32) != 0 ? false : z18;
        boolean z29 = (i17 & 64) != 0 ? false : z19;
        z zVar2 = (z) a0Var;
        ContentFloatBallView contentFloatBallView = zVar2.f270243f;
        if (contentFloatBallView == null) {
            return;
        }
        ContentFloatBallRecyclerView contentFloatBallRecyclerView = zVar2.f270241d;
        Object layoutManager = contentFloatBallRecyclerView != null ? contentFloatBallRecyclerView.getLayoutManager() : null;
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int itemCount = linearLayoutManager.getItemCount();
        int floatBallCurrentWidth = z28 ? contentFloatBallView.getFloatBallCurrentWidth() : contentFloatBallView.getFloatBallWidth();
        float collapseScale = contentFloatBallView.getCollapseScale();
        int iP = contentFloatBallView.p(z16, true, (int) ((Number) ((oh5.n) ContentFloatBallView.f87998p0).getValue()).floatValue(), floatBallCurrentWidth);
        int iM = contentFloatBallView.m(false);
        float fIntValue = ((-b.f270191e) - floatBallCurrentWidth) + c0.f280157i;
        if (num4 != null) {
            if (num4.intValue() <= iM) {
                iM = num4.intValue();
            }
            if (num4.intValue() <= fIntValue) {
                fIntValue = num4.intValue();
            }
        }
        float f17 = i16 - iP;
        float fMin = Math.min(1.0f, Math.max(0.0f, (f17 * 1.0f) / (iM - iP)));
        if (i16 <= fIntValue) {
            float f18 = f17 / (fIntValue - iP);
            float f19 = collapseScale + ((1.0f - collapseScale) * f18);
            int i18 = 0;
            while (i18 < itemCount) {
                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i18);
                View viewG = zVar2.g(viewFindViewByPosition);
                LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                float fD = zVar2.d(i18, z16, itemCount) + ((0 - r1) * fMin);
                if (viewG != null) {
                    viewG.setPivotX(viewG.getWidth());
                    viewG.setPivotY(viewG.getHeight() / 2.0f);
                    viewG.setScaleX(f19);
                    viewG.setScaleY(f19);
                    viewG.setTranslationX(fD);
                    z26 = false;
                    viewG.setTranslationY(0.0f);
                } else {
                    z26 = false;
                }
                zVar2.r(z16, viewFindViewByPosition, i18, itemCount, fMin, z29);
                zVar2.o(z16, viewFindViewByPosition, i18, itemCount, 1.0f - f18, f19, z29);
                i18++;
                zVar2 = zVar2;
                fMin = fMin;
                itemCount = itemCount;
                linearLayoutManager = linearLayoutManager2;
            }
            float f26 = fMin;
            zVar = zVar2;
            zVar.t(f18, z29);
            if (z29) {
                zVar.n(z16, true, 1.0f - f18, f19, z28);
            } else {
                zVar.n(z16, true, 0.0f, f19, z28);
            }
            f16 = f26;
        } else {
            float f27 = fMin;
            LinearLayoutManager linearLayoutManager3 = linearLayoutManager;
            zVar = zVar2;
            int i19 = 0;
            while (i19 < itemCount) {
                LinearLayoutManager linearLayoutManager4 = linearLayoutManager3;
                View viewFindViewByPosition2 = linearLayoutManager4.findViewByPosition(i19);
                float f28 = f27;
                zVar.s(zVar.g(viewFindViewByPosition2), zVar.d(i19, z16, itemCount) + ((0 - r0) * f28));
                zVar.r(z16, viewFindViewByPosition2, i19, itemCount, f28, z29);
                zVar.o(z16, viewFindViewByPosition2, i19, itemCount, 0.0f, 1.0f, z29);
                i19++;
                linearLayoutManager3 = linearLayoutManager4;
                f27 = f28;
            }
            zVar.t(1.0f, z29);
            zVar.n(z16, true, 0.0f, 1.0f, z28);
            f16 = f27;
        }
        zVar.q(true, f16);
        ContentFloatBallView contentFloatBallView2 = zVar.f270243f;
        if (contentFloatBallView2 != null) {
            ContentFloatBallView.Q(contentFloatBallView2, i16, num3, false, z27, true, false, 32, null);
        }
    }
}
