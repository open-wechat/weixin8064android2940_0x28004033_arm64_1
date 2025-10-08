package xo2;

import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.Calendar;
import kotlin.jvm.internal.q;
import md2.j4;
import nt0.kc;
import oh5.f0;
import rg0.j1;

/* loaded from: classes7.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTeenModeLimitVM f425728d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderTeenModeLimitVM finderTeenModeLimitVM) {
        super(0);
        this.f425728d = finderTeenModeLimitVM;
    }

    @Override // di5.a
    public Object invoke() {
        FinderTeenModeLimitVM finderTeenModeLimitVM = this.f425728d;
        if (finderTeenModeLimitVM.D3()) {
            long jC = (kc.c() - finderTeenModeLimitVM.f128537m) + finderTeenModeLimitVM.f128536i;
            j4 j4Var = j4.f304079a;
            Calendar calendar = Calendar.getInstance();
            kotlin.jvm.internal.o.f(calendar, "getInstance(...)");
            calendar.setTimeInMillis(kc.c());
            calendar.set(11, 0);
            calendar.set(13, 0);
            calendar.set(12, 0);
            calendar.set(14, 0);
            long timeInMillis = calendar.getTimeInMillis();
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_FINDER_TEEN_MODE_ENJOY_CLEAR_TIME_LONG_SYNC;
            if (timeInMillis >= r2VarD.t(y2Var, 0L)) {
                m2.j("FinderTeenModeLimitVM", "ClearEnjoyFinderTime on 0 time", null);
                long jC2 = kc.c();
                finderTeenModeLimitVM.f128537m = jC2;
                finderTeenModeLimitVM.f128536i = 0L;
                j1.u().d().x(y2.USERINFO_FINDER_TEEN_MODE_ENJOY_TIME_LONG_SYNC, Long.valueOf(finderTeenModeLimitVM.f128536i));
                j1.u().d().x(y2Var, Long.valueOf(jC2));
                j1.u().d().x(y2.USERINFO_FINDER_LAST_SHOW_TEENAGER_REST_TIME_LONG_SYNC, Long.valueOf(finderTeenModeLimitVM.f128536i));
            }
            r2 r2VarD2 = j1.u().d();
            y2 y2Var2 = y2.USERINFO_FINDER_TEEN_MODE_ENJOY_IS_CURFEW_CLOSE_BOOLEAN_SYNC;
            boolean zO = r2VarD2.o(y2Var2, false);
            m2.j("FinderTeenModeLimitVM", "checkTeemModeLimit: currentEnjoyFinderMs=" + jC + " , hasCurFewClose=" + zO, null);
            if (finderTeenModeLimitVM.E3()) {
                long jC3 = kc.c();
                long jT = j1.u().d().t(y2.USERINFO_FINDER_TEEN_MODE_ENJOY_CURFEW_CLOSE_TIME_LONG_SYNC, jC3);
                m2.j("FinderTeenModeLimitVM", "checkTeemModeLimit: isInLimitTimeRange, currentTime=" + jC3 + ", lastTime=" + jT, null);
                if (!zO || jC3 - jT >= 57600000) {
                    finderTeenModeLimitVM.F3(true);
                }
            } else if (zO) {
                j1.u().d().x(y2Var2, Boolean.FALSE);
            }
            if (jC >= g.f425724a.c() * 1000) {
                finderTeenModeLimitVM.F3(false);
            }
        } else {
            finderTeenModeLimitVM.J3();
        }
        return f0.f319900a;
    }
}
