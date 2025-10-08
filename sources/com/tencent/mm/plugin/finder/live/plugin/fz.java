package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class fz extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ oz f106684a;

    public fz(oz ozVar) {
        this.f106684a = ozVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            oz ozVar = this.f106684a;
            if (((zd2.m0) ozVar.P0(zd2.m0.class)).f443939h) {
                return;
            }
            ((zd2.m0) ozVar.P0(zd2.m0.class)).f443939h = true;
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Jd(1, 6, ph5.b1.d(new oh5.l(oa.b.SOURCE, "1")));
        }
    }
}
