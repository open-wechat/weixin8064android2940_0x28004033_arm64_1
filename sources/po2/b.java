package po2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.view.tabcomp.FinderTabLayout;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import oh5.f0;

/* loaded from: classes2.dex */
public final class b implements b0 {
    public b(int i16) {
    }

    @Override // po2.b0
    public void a(FinderTabLayout finderTabLayout) {
        View viewL;
        f0 f0Var;
        int i16;
        View view;
        if (finderTabLayout != null) {
            t tVar = finderTabLayout.f125059g;
            boolean z16 = true;
            if (tVar.getChildCount() > 1) {
                View childAt = tVar.getChildAt(1);
                w wVar = childAt instanceof w ? (w) childAt : null;
                Object tag = (wVar == null || (view = wVar.f329259g) == null) ? null : view.getTag();
                c cVar = tag instanceof c ? (c) tag : null;
                if (cVar == null || (viewL = cVar.l()) == null) {
                    return;
                }
                pg pgVarA = qg.a(a3.f181960a);
                System.nanoTime();
                if (!oj.y() && !oj.Q() && !oj.A()) {
                    z16 = false;
                }
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                int i17 = pgVarA.f196354a;
                if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
                    i17 = i16;
                }
                int[] iArr = {0, 0};
                viewL.getLocationOnScreen(iArr);
                int width = (i17 / 2) - (iArr[0] + (viewL.getWidth() / 2));
                ViewGroup.LayoutParams layoutParams = finderTabLayout.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    m2.j("Finder.CenterAlignStrategy", "marginStart: " + marginLayoutParams.getMarginStart() + " delta:" + width + ' ', null);
                    marginLayoutParams.setMarginStart(marginLayoutParams.getMarginStart() + width);
                    finderTabLayout.setLayoutParams(marginLayoutParams);
                    f0Var = f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.s("Finder.CenterAlignStrategy", "tabLayoutParams null!", null);
                }
            }
        }
    }
}
