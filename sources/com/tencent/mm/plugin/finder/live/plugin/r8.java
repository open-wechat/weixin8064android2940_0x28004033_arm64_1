package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class r8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w8 f108069d;

    public r8(w8 w8Var) {
        this.f108069d = w8Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorPausePlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        w8 w8Var = this.f108069d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(w8Var.f108820q, "reset pause click too fast!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorPausePlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        w8Var.getClass();
        aj0.b bVar = aj0.b.f3745c4;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_ANCHOR_PAUSE_RECOVERY", true);
        w8Var.f108819p.statusChange(bVar, bundle);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Qb(2, w8Var.f108822s);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorPausePlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
