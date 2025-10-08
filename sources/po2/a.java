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
public final class a implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f329191a;

    /* renamed from: b, reason: collision with root package name */
    public final int f329192b;

    public a(boolean z16, int i16, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 1) != 0 ? true : z16;
        i16 = (i17 & 2) != 0 ? 0 : i16;
        this.f329191a = z16;
        this.f329192b = i16;
    }

    @Override // po2.b0
    public void a(FinderTabLayout finderTabLayout) {
        int i16;
        int i17;
        if (finderTabLayout != null) {
            int childCount = finderTabLayout.f125059g.getChildCount();
            boolean z16 = true;
            if (childCount < 2 || childCount % 2 != 0 || !this.f329191a) {
                pg pgVarA = qg.a(a3.f181960a);
                System.nanoTime();
                if (!oj.y() && !oj.Q() && !oj.A()) {
                    z16 = false;
                }
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                int i18 = pgVarA.f196354a;
                if (!z16 && i18 > (i16 = pgVarA.f196355b)) {
                    i18 = i16;
                }
                int[] iArr = {0, 0};
                finderTabLayout.getLocationOnScreen(iArr);
                c(finderTabLayout, ((i18 / 2) - (iArr[0] + (finderTabLayout.getWidth() / 2))) + this.f329192b);
                return;
            }
            int i19 = childCount / 2;
            c cVarB = b(finderTabLayout, i19 - 1);
            c cVarB2 = b(finderTabLayout, i19);
            View viewM = cVarB != null ? cVarB.m() : null;
            View viewO = cVarB2 != null ? cVarB2.o() : null;
            if (viewM == null || viewO == null) {
                return;
            }
            int[] iArr2 = {0, 0};
            viewM.getLocationOnScreen(iArr2);
            int[] iArr3 = {0, 0};
            viewO.getLocationOnScreen(iArr3);
            int width = ((iArr2[0] + viewM.getWidth()) + iArr3[0]) / 2;
            pg pgVarA2 = qg.a(a3.f181960a);
            System.nanoTime();
            boolean z17 = oj.y() || oj.Q() || oj.A();
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            int i26 = pgVarA2.f196354a;
            if (!z17 && i26 > (i17 = pgVarA2.f196355b)) {
                i26 = i17;
            }
            c(finderTabLayout, (i26 / 2) - width);
        }
    }

    public final c b(FinderTabLayout finderTabLayout, int i16) {
        View view;
        View childAt = finderTabLayout.f125059g.getChildAt(i16);
        w wVar = childAt instanceof w ? (w) childAt : null;
        Object tag = (wVar == null || (view = wVar.f329259g) == null) ? null : view.getTag();
        if (tag instanceof c) {
            return (c) tag;
        }
        return null;
    }

    public final void c(FinderTabLayout finderTabLayout, int i16) {
        f0 f0Var;
        ViewGroup.LayoutParams layoutParams = finderTabLayout.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            m2.j("Finder.CenterAlignStrategy", "marginStart: " + marginLayoutParams.getMarginStart() + " delta:" + i16 + ' ', null);
            marginLayoutParams.setMarginStart(marginLayoutParams.getMarginStart() + i16);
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
