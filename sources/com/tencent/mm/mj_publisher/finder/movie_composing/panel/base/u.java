package com.tencent.mm.mj_publisher.finder.movie_composing.panel.base;

import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.ui.tools.w3;
import zo0.i0;

/* loaded from: classes12.dex */
public final class u implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f65174d;

    public u(y yVar) {
        this.f65174d = yVar;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public final void n2(int i16, boolean z16) {
        zo0.e selectedTabPage;
        y yVar = this.f65174d;
        yVar.getKeyboardHeight();
        int i17 = yVar.B;
        if (yVar.F == i16) {
            return;
        }
        yVar.F = i16;
        boolean z17 = i16 > 0;
        if (i16 > 0 && yVar.getKeyboardHeight() != i16 && i16 >= yVar.B) {
            int keyboardHeight = i16 - yVar.getKeyboardHeight();
            d2.k(yVar.getContext(), i16);
            yVar.D(yVar.getKeyboardViewHeight(), keyboardHeight);
        }
        if (yVar.E != s.f65170d) {
            yVar.getClass();
            t tVar = yVar.D;
            if (tVar != null) {
                i0 i0Var = ((zo0.u) tVar).f446493a;
                zo0.t tVar2 = (zo0.t) i0Var.f65158w;
                if (tVar2 != null && (selectedTabPage = tVar2.getSelectedTabPage()) != null && selectedTabPage == zo0.e.f446465e && !z17) {
                    k.O3(i0Var, false, 1, null);
                }
            }
        }
        yVar.E = z17 ? s.f65171e : s.f65172f;
    }
}
