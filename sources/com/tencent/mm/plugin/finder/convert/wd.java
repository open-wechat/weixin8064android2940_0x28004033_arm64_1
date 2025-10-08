package com.tencent.mm.plugin.finder.convert;

import android.os.SystemClock;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class wd implements fo2.n {

    /* renamed from: d */
    public final /* synthetic */ ee f99177d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f99178e;

    /* renamed from: f */
    public final /* synthetic */ sf2.c1 f99179f;

    /* renamed from: g */
    public final /* synthetic */ FinderMediaLayout f99180g;

    public wd(ee eeVar, c75.s0 s0Var, sf2.c1 c1Var, FinderMediaLayout finderMediaLayout) {
        this.f99177d = eeVar;
        this.f99178e = s0Var;
        this.f99179f = c1Var;
        this.f99180g = finderMediaLayout;
    }

    @Override // s65.k3
    public void a(int i16, boolean z16, boolean z17) {
        StringBuilder sb6 = new StringBuilder("[onPageChange] pre2Pos:");
        ee eeVar = this.f99177d;
        sb6.append(eeVar.V);
        sb6.append(" prePos:");
        sb6.append(eeVar.U);
        sb6.append(" lastReportPos:");
        sb6.append(eeVar.T);
        sb6.append(" position:");
        sb6.append(i16);
        sb6.append(" isAuto:");
        sb6.append(z17);
        sb6.append(" preExpType:");
        sb6.append(eeVar.W);
        sb6.append(" preTime:");
        sb6.append(eeVar.X);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullImageConvert", sb6.toString(), null);
        boolean z18 = eeVar.Y;
        c75.s0 s0Var = this.f99178e;
        if (z18) {
            Object obj = s0Var.f20435i;
            BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            if (baseFinderFeed != null && (baseFinderFeed instanceof sf2.c1)) {
                sf2.d1 d1Var = ((sf2.c1) baseFinderFeed).f355286e;
                int i17 = d1Var.f355309d;
                if (i17 <= 0) {
                    i17 = 1;
                }
                int i18 = eeVar.U;
                if (i18 < 0) {
                    i18 = ((i16 + i17) - 1) % i17;
                }
                if (z17) {
                    Integer numValueOf = Integer.valueOf(i18);
                    HashMap map = d1Var.f355307b;
                    map.put(numValueOf, Integer.valueOf(((Number) map.getOrDefault(Integer.valueOf(i18), 0)).intValue() + 1));
                } else {
                    Integer numValueOf2 = Integer.valueOf(i18);
                    HashMap map2 = d1Var.f355308c;
                    map2.put(numValueOf2, Integer.valueOf(((Number) map2.getOrDefault(Integer.valueOf(i18), 0)).intValue() + 1));
                }
                Integer numValueOf3 = Integer.valueOf(i16);
                HashMap map3 = d1Var.f355306a;
                map3.put(numValueOf3, Integer.valueOf(((Number) map3.getOrDefault(Integer.valueOf(i16), 0)).intValue() + 1));
            }
        }
        ee eeVar2 = this.f99177d;
        if (i16 != eeVar2.T) {
            int i19 = z17 ? 1 : 2;
            c75.s0 s0Var2 = this.f99178e;
            sf2.c1 c1Var = this.f99179f;
            FinderMediaLayout mediaLayout = this.f99180g;
            kotlin.jvm.internal.o.f(mediaLayout, "$mediaLayout");
            eeVar2.J1(s0Var2, c1Var, mediaLayout, i19, i16, eeVar.U);
            kotlin.jvm.internal.o.f(mediaLayout, "$mediaLayout");
            eeVar.K1(s0Var, this.f99179f, mediaLayout);
            eeVar.X = SystemClock.elapsedRealtime();
            eeVar.V = eeVar.U;
            eeVar.U = i16;
            eeVar.W = i19;
            eeVar.T = i16;
        }
    }
}
