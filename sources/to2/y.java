package to2;

import com.tencent.mm.autogen.events.FinderLocationRefreshEvent;
import com.tencent.mm.storage.y2;
import dl.gc;
import nt0.kc;

/* loaded from: classes8.dex */
public final class y implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f366414d;

    public y(c0 c0Var) {
        this.f366414d = c0Var;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().k(this);
        kotlin.jvm.internal.d0 d0Var = new kotlin.jvm.internal.d0();
        d0Var.f292773d = f16;
        kotlin.jvm.internal.d0 d0Var2 = new kotlin.jvm.internal.d0();
        d0Var2.f292773d = f17;
        c0 c0Var = this.f366414d;
        if (z16) {
            c0Var.getClass();
            long jC = kc.c();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalLocationVM", "[storeLocation] longitude=" + f16 + " latitude=" + f17 + " time=" + jC, null);
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            y2 y2Var = y2.USERINFO_FINDER_LOCATION_STRING;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(f16);
            sb6.append(';');
            sb6.append(f17);
            r2VarD.x(y2Var, sb6.toString());
            rg0.j1.u().d().x(y2.USERINFO_FINDER_LOCATION_TIME_LONG, Long.valueOf(jC));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalLocationVM", "[onGetLocation] longitude=" + d0Var.f292773d + " latitude=" + d0Var2.f292773d, null);
            FinderLocationRefreshEvent finderLocationRefreshEvent = new FinderLocationRefreshEvent();
            gc gcVar = finderLocationRefreshEvent.f51647g;
            gcVar.getClass();
            gcVar.getClass();
            finderLocationRefreshEvent.e();
            ((i50.u) ((j50.x) bv4.n0.c(j50.x.class))).aa(2016, f16, f17, (int) d17);
        } else {
            oh5.l lVarC3 = c0Var.C3();
            d0Var.f292773d = ((Number) lVarC3.f319907d).floatValue();
            d0Var2.f292773d = ((Number) lVarC3.f319908e).floatValue();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GlobalLocationVM", "[onGetLocation] from cache. longitude=" + d0Var.f292773d + " latitude=" + d0Var2.f292773d, null);
        }
        c0 c0Var2 = this.f366414d;
        d05.e.launch$default(c0Var2, null, null, new x(c0Var2, d0Var2, d0Var, null), 3, null);
        return true;
    }
}
