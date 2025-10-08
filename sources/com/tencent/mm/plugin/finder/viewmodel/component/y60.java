package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.ui.component.UIComponent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public final class y60 extends UIComponent implements com.tencent.mm.plugin.finder.view.r9 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f128367d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f128368e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f128369f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y60(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f128367d = oh5.h.a(v60.f128071d);
        this.f128368e = new HashMap();
        this.f128369f = oh5.h.a(w60.f128160d);
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void f2(int i16, int i17, int i18, int i19) {
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void i(int i16, int i17, int i18, int i19) {
        Runnable runnable = (Runnable) this.f128368e.remove(Integer.valueOf(i19));
        if (runnable != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderTabPreloadUIC", "onFragmentChange: tabType = " + i19 + ", remove inside preload by fragment visible", null);
            ((com.tencent.mm.sdk.platformtools.q3) ((oh5.n) this.f128367d).getValue()).removeCallbacks(runnable);
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void l(boolean z16, int i16, FinderHomeTabFragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() throws Throwable {
        HashMap map = this.f128368e;
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((com.tencent.mm.sdk.platformtools.q3) ((oh5.n) this.f128367d).getValue()).removeCallbacks((Runnable) ((Map.Entry) it.next()).getValue());
        }
        map.clear();
        if (((Boolean) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.I5).getValue()).p()).booleanValue()) {
            return;
        }
        for (cj2.i1 i1Var : ((FinderStreamTabPreloadCore) d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class)).f115630e) {
            cj2.x xVar = i1Var.f24112s;
            if (xVar.f24186b != null && xVar.f24187c == cj2.d0.f24052o) {
                i1Var.e(true, "clearAllInside");
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.view.r9
    public void onPageScrolled(int i16, float f16, int i17) {
    }
}
