package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class rn extends s65.n0 {
    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            yc2.m2 m2Var = yc2.m2.Q;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicReportUtil", "report21054 op: 43 ", null);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(m2Var, "", -1, -1);
        }
    }
}
