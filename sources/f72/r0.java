package f72;

import android.content.Intent;
import com.tencent.mm.plugin.finder.live.controller.gamependant.GamePendantContainer;
import com.tencent.mm.sdk.platformtools.m2;
import ei0.v0;
import org.json.JSONException;
import qb2.nc;
import zd2.x0;

/* loaded from: classes.dex */
public final class r0 extends x {

    /* renamed from: d, reason: collision with root package name */
    public final String f226323d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(y62.k controller, com.tencent.mm.plugin.lite.s liteAppStore) {
        super(controller, liteAppStore);
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(liteAppStore, "liteAppStore");
        this.f226323d = "GamePendantStartChannelLive";
    }

    @Override // f72.x
    public boolean d(long j16, String str, Object obj, int i16) throws JSONException {
        vh0.p pVar;
        w wVar = x.f226337c;
        Integer numB = wVar.b(obj, "live_entry_scene");
        nc ncVar = nc.f334681a;
        v0 v0Var = nc.f334685c;
        if (!((v0Var == null || (pVar = v0Var.D) == null || !pVar.f()) ? false : true)) {
            m2.j(this.f226323d, "no float mode, ignore", null);
            return false;
        }
        if (numB != null && numB.intValue() == 3) {
            f(1, null);
        } else if (numB != null && numB.intValue() == 4) {
            f(0, null);
        } else if (numB != null && numB.intValue() == 5) {
            f(2, null);
        } else if (numB != null && numB.intValue() == 7) {
            f(3, null);
        } else if (numB != null && numB.intValue() == 9) {
            f(5, null);
        } else if (numB != null && numB.intValue() == 10) {
            f(6, null);
        } else if (numB != null && numB.intValue() == 12) {
            f(11, null);
        } else if (numB != null && numB.intValue() == 13) {
            f(14, null);
        } else if (numB != null && numB.intValue() == 14) {
            f(15, wVar.c(obj, "url"));
        } else if (numB != null && numB.intValue() == 15) {
            f(16, wVar.c(obj, "initDataFromGame"));
        }
        return false;
    }

    @Override // f72.x
    public String e() {
        return "StartChannelLive";
    }

    public final void f(int i16, String str) throws JSONException {
        zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
        long j16 = v0Var != null ? ((x0) v0Var.business(x0.class)).f444313m : 0L;
        GamePendantContainer gamePendantContainer = this.f226338a.f431058p;
        if (gamePendantContainer != null) {
            m2.j(this.f226323d, "goAnchorUIWithAction " + i16 + ", params:" + str, null);
            Intent intent = new Intent();
            intent.putExtra("KEY_PARAMS_DO_ACTION", i16);
            if (str != null) {
                intent.putExtra("KEY_PARAMS_DO_ACTION_PARAMS", str);
            }
            sd2.r.e(nc.f334691f, gamePendantContainer, false, j16, null, intent, 8, null);
        }
    }
}
