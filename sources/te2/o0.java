package te2;

import android.content.Intent;
import android.view.MenuItem;
import dz0.na;
import dz0.pa;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class o0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f363992d;

    public o0(x0 x0Var) {
        this.f363992d = x0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws JSONException, NumberFormatException {
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent();
        tb2.e eVar = tb2.e.f363001m;
        boolean z16 = false;
        if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).Q) {
            z16 = true;
        }
        intent.putExtra("KEY_LOTTERY_HISTORY_SCENE", z16 ? 3 : 1);
        x0 x0Var = this.f363992d;
        intent.putExtra("KEY_LOTTERY_HISTORY_LIVE_ID", x0Var.f364119t);
        intent.putExtra("KEY_LOTTERY_HISTORY_OBJECT_NONCE_ID", x0Var.f364120u);
        tb2.e eVar2 = tb2.e.f363001m;
        intent.putExtra("KEY_LIVE_ANCHOR_USERNAME", eVar2 != null ? ((zd2.v0) eVar2.a(zd2.v0.class)).f444185n : null);
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa.t5((pa) mVarC, x0Var.f364106d, intent, 0L, null, 0, 0, false, 124, null);
        ((com.tencent.mm.plugin.finder.assist.j0) ((na) bv4.n0.c(na.class))).jd(x0Var.f364106d, intent, true);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433887o, "");
        return true;
    }
}
