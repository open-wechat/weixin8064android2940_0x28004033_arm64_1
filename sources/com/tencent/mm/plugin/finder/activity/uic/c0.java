package com.tencent.mm.plugin.finder.activity.uic;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePostPendingUI;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.a8;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import pp2.i9;
import pp2.qa;
import tw4.t4;
import wq4.sw0;
import yc2.h4;
import yc2.n3;

/* loaded from: classes.dex */
public final class c0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderActivityParticipateUIC f96350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sw0 f96351e;

    public c0(FinderActivityParticipateUIC finderActivityParticipateUIC, sw0 sw0Var) {
        this.f96350d = finderActivityParticipateUIC;
        this.f96351e = sw0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        n3 n3Var = null;
        sw0 sw0Var = this.f96351e;
        FinderActivityParticipateUIC finderActivityParticipateUIC = this.f96350d;
        if (itemId == 10012) {
            finderActivityParticipateUIC.T3(sw0Var);
            f60.x xVar = (f60.x) bv4.n0.c(f60.x.class);
            oh5.l[] lVarArr = new oh5.l[3];
            lVarArr[0] = new oh5.l("activity_enter_source", (String) ((oh5.n) finderActivityParticipateUIC.f96335u).getValue());
            lVarArr[1] = new oh5.l("page_activityid", ah0.v.t(sw0Var != null ? sw0Var.getLong(0) : 0L));
            lVarArr[2] = new oh5.l("view_id", "activity_post_finder");
            ((fc3.n0) xVar).ya("view_clk", null, ph5.c1.j(lVarArr), false);
            return;
        }
        if (itemId != 10013) {
            return;
        }
        ((a8) ((i9) bv4.n0.c(i9.class))).ya(4, finderActivityParticipateUIC.f96336v, finderActivityParticipateUIC.f96337w, null);
        ((yc2.h0) ((qa) bv4.n0.c(qa.class))).getClass();
        h4 h4Var = yc2.h0.f433913i;
        n3 n3Var2 = n3.f434169q;
        h4Var.getClass();
        h4Var.f433944c0 = n3Var2;
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        AppCompatActivity context = finderActivityParticipateUIC.getActivity();
        Intent intent = new Intent();
        if (sw0Var != null) {
            intent.putExtra("KEY_FINDER_EVENT", sw0Var.toByteArray());
        }
        intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_TYPE", finderActivityParticipateUIC.f96336v);
        intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_ID", finderActivityParticipateUIC.f96337w);
        ((v4) x0Var).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.FinderLiveFeatureService", "createFinderLive sourceScene:0", null);
        n3[] n3VarArrValues = n3.values();
        int length = n3VarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                break;
            }
            n3 n3Var3 = n3VarArrValues[i17];
            if (n3Var3.f434171d == 0) {
                n3Var = n3Var3;
                break;
            }
            i17++;
        }
        if (n3Var != null) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Kd(n3Var);
        }
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa.t5((pa) mVarC, context, intent, 0L, null, 0, 0, false, 124, null);
        intent.setClass(context, FinderLivePostPendingUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "createFinderLive", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/finder/live/FinderLiveFeatureService", "createFinderLive", "(Landroid/content/Context;Landroid/content/Intent;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
