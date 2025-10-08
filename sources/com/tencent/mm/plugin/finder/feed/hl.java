package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class hl implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f101069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kl f101070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f101071f;

    public hl(BaseFinderFeed baseFinderFeed, kl klVar, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f101069d = baseFinderFeed;
        this.f101070e = klVar;
        this.f101071f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        BaseFinderFeed baseFinderFeed = this.f101069d;
        boolean zI = j42.w.i(baseFinderFeed);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f101071f;
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        kl klVar = this.f101070e;
        if (zI && klVar.b0()) {
            g4Var.b(108, R.string.f46338t0, R.raw.icons_outlined_delete);
            boolean z16 = false;
            com.tencent.mm.plugin.finder.assist.v4.t(v4Var, g4Var, klVar.f101370d, baseFinderFeed.getFeedObject().getMediaType(), 206, 205, baseFinderFeed.getFeedObject().getPrivate_flag() == 1, false, 64, null);
            v4Var.g(klVar.f101370d, g4Var, baseFinderFeed);
            v4Var.a(klVar.f101370d, g4Var, baseFinderFeed);
            v4Var.d(klVar.f101370d, baseFinderFeed, g4Var);
            sf2.r1 r1Var = baseFinderFeed instanceof sf2.r1 ? (sf2.r1) baseFinderFeed : null;
            if (r1Var != null && r1Var.N1()) {
                z16 = true;
            }
            if (z16) {
                if (j42.i0.f(baseFinderFeed.getFeedObject().getFeedObject()) && v4Var.a0(klVar.f101370d)) {
                    g4Var.g(304, klVar.f101370d.getString(R.string.gyt), R.raw.bullet_screen_lock_regular);
                } else {
                    g4Var.g(303, klVar.f101370d.getString(R.string.gyx), R.raw.bullet_screen_regular);
                }
            }
            kl.o0(klVar, baseFinderFeed, g4Var, i1Var);
            v4Var.c(klVar.f101370d, g4Var, baseFinderFeed);
        } else if (!j42.w.i(baseFinderFeed)) {
            kotlin.jvm.internal.o.d(g4Var);
            kl.o0(klVar, baseFinderFeed, g4Var, i1Var);
            v4Var.c(klVar.f101370d, g4Var, baseFinderFeed);
            if (!klVar.b0()) {
                v4Var.z(klVar.f101370d, baseFinderFeed, g4Var);
            }
            g4Var.b(101, R.string.gys, R.raw.icons_outlined_report_problem);
        }
        MMActivity mMActivity = klVar.f101370d;
        kotlin.jvm.internal.o.d(g4Var);
        v4Var.n(mMActivity, baseFinderFeed, g4Var);
        v4Var.e(klVar.f101370d, baseFinderFeed, g4Var);
        v4Var.i(klVar.f101370d, baseFinderFeed, g4Var);
        fk2.n3.f230498a.b(g4Var);
    }
}
