package t42;

import android.view.View;
import com.tencent.mm.plugin.finder.view.manager.ad.AdStackLayoutManager;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes2.dex */
public final class u7 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ AdStackLayoutManager f361294a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f361295b;

    /* renamed from: c */
    public final /* synthetic */ y7 f361296c;

    /* renamed from: d */
    public final /* synthetic */ y42.l0 f361297d;

    public u7(AdStackLayoutManager adStackLayoutManager, ArrayList arrayList, y7 y7Var, y42.l0 l0Var) {
        this.f361294a = adStackLayoutManager;
        this.f361295b = arrayList;
        this.f361296c = y7Var;
        this.f361297d = l0Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            int iO = this.f361294a.o() % this.f361295b.size();
            com.tencent.mm.sdk.platformtools.m2.j(this.f361296c.f361389v, "onViewExposed: currentShowIndex=" + iO, null);
            y42.l0 l0Var = this.f361297d;
            int i16 = 0;
            for (Object obj : l0Var.T) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                HashMap map = l0Var.U;
                Integer numValueOf = Integer.valueOf(i16);
                if (map.get(numValueOf) == null) {
                    map.put(numValueOf, 0);
                }
                if (i16 == iO) {
                    HashMap map2 = l0Var.U;
                    Integer num = (Integer) map2.get(Integer.valueOf(i16));
                    if (num != null && num.intValue() == 0) {
                        map2.put(Integer.valueOf(i16), 1);
                    }
                }
                HashMap map3 = l0Var.V;
                Integer numValueOf2 = Integer.valueOf(i16);
                if (map3.get(numValueOf2) == null) {
                    map3.put(numValueOf2, 0);
                }
                HashMap map4 = l0Var.W;
                Integer numValueOf3 = Integer.valueOf(i16);
                if (map4.get(numValueOf3) == null) {
                    map4.put(numValueOf3, 0);
                }
                HashMap map5 = l0Var.X;
                Integer numValueOf4 = Integer.valueOf(i16);
                if (map5.get(numValueOf4) == null) {
                    map5.put(numValueOf4, 0);
                }
                i16 = i17;
            }
        }
    }
}
