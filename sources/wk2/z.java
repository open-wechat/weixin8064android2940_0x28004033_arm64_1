package wk2;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class z extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f393152a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f393153b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f393154c;

    public z(i0 i0Var, List list, String str) {
        this.f393152a = i0Var;
        this.f393153b = list;
        this.f393154c = str;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            if (md2.k4.f304092a.A1()) {
                i0.a(this.f393152a, 13);
                return;
            }
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            yc2.u3 u3Var = yc2.u3.f434623t;
            ArrayList<sf2.j5> arrayList = new ArrayList();
            for (Object obj : this.f393153b) {
                if (((sf2.j5) obj) instanceof qd2.k0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            for (sf2.j5 j5Var : arrayList) {
                kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowCouponItem");
                arrayList2.add((qd2.k0) j5Var);
            }
            p0Var.gc(u3Var, arrayList2, this.f393154c);
        }
    }
}
