package to2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import wq4.z43;

/* loaded from: classes9.dex */
public final class c0 extends d05.o0 implements b32.i1 {

    /* renamed from: e */
    public z43 f366176e;

    /* renamed from: f */
    public final v f366177f;

    /* renamed from: g */
    public final y f366178g;

    /* renamed from: h */
    public float f366179h;

    /* renamed from: i */
    public float f366180i;

    /* renamed from: m */
    public final ru0.c f366181m;

    public c0() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalLocationVM", "isGetGps=" + a20.f118939a.o1(), null);
        this.f366177f = new v(-107.0f, 43.0f, 0L, 4, null);
        this.f366178g = new y(this);
        this.f366181m = new w(this);
    }

    public boolean A3() {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = a3.f181960a;
        ((g70.f) jVar).getClass();
        return pp4.u.d(context, "android.permission.ACCESS_FINE_LOCATION", false);
    }

    public final v B3() {
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((q32.a) ((oh5.n) a20.f119312yd).getValue()).p()).booleanValue()) {
            v vVar = this.f366177f;
            return new v(vVar.f366385a, vVar.f366386b, System.currentTimeMillis());
        }
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().e(this.f366181m);
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        return new v(this.f366179h, this.f366180i, ru0.p.d().f349611h);
    }

    public oh5.l C3() {
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((q32.a) ((oh5.n) a20.f119312yd).getValue()).p()).booleanValue()) {
            v vVar = this.f366177f;
            return new oh5.l(Float.valueOf(vVar.f366385a), Float.valueOf(vVar.f366386b));
        }
        Object objM = rg0.j1.u().d().m(y2.USERINFO_FINDER_LOCATION_STRING, ";");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        List listA0 = wk5.n0.a0((String) objM, new char[]{';'}, false, 0, 6, null);
        Float fE = wk5.g0.e((String) listA0.get(0));
        float fFloatValue = fE != null ? fE.floatValue() : 0.0f;
        Float fE2 = wk5.g0.e((String) listA0.get(1));
        return new oh5.l(Float.valueOf(fFloatValue), Float.valueOf(fE2 != null ? fE2.floatValue() : 0.0f));
    }

    public long D3() {
        long jT = rg0.j1.u().d().t(y2.USERINFO_FINDER_LOCATION_TIME_LONG, 0L);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalLocationVM", "[lastLocationTime] time=" + jT, null);
        return jT;
    }

    public boolean E3(boolean z16, ru0.c cVar) {
        if (!z16 && !a20.f118939a.o1()) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.GlobalLocationVM", "[requestLocation] is not enabel", null);
            return false;
        }
        if (!A3()) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.GlobalLocationVM", "[requestLocation] without perssion.", null);
            return false;
        }
        StringBuilder sb6 = new StringBuilder("[requestLocation]... ");
        boolean z17 = x8.f182599a;
        sb6.append(new c4());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalLocationVM", sb6.toString(), null);
        ah0.v.N("Finder.GlobalLocationVM#RequestLocation", new z(cVar, this));
        return true;
    }

    public void F3(MMActivity activity, boolean z16) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (!activity.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION")) {
            tw4.e1.B(activity, activity.getString(R.string.hhm), activity.getString(R.string.hht), activity.getString(R.string.g6z), activity.getString(R.string.sg), false, new a0(activity), new b0(activity));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalLocationVM", "requestLocationPermissionWithAlert", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalLocationVM", "requestLocationPermissionWithAlert checkLocationPermissionWithRequest needReasonTitle=" + z16, null);
        if (z16) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            pp4.u.a(activity, "android.permission.ACCESS_FINE_LOCATION", 79, null, null);
        } else {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            pp4.u.l(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 79);
        }
    }
}
