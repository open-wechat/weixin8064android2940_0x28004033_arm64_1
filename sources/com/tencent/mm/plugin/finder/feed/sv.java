package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class sv implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f103178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f103179e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f103180f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f103181g;

    public sv(yx yxVar, BaseFinderFeed baseFinderFeed, int i16, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f103178d = yxVar;
        this.f103179e = baseFinderFeed;
        this.f103180f = i16;
        this.f103181g = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        g42.d dVarR;
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        yx yxVar = this.f103178d;
        MMActivity mMActivity = yxVar.f105314g;
        BaseFinderFeed baseFinderFeed = this.f103179e;
        int i16 = this.f103180f;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f103181g;
        com.tencent.mm.plugin.finder.assist.h4 h4VarM = com.tencent.mm.plugin.finder.assist.v4.M(v4Var, mMActivity, baseFinderFeed, 0, new qv(g4Var, baseFinderFeed, i16, yxVar, i1Var), new rv(g4Var, i1Var, yxVar), 4, null);
        BaseFinderFeed baseFinderFeed2 = this.f103179e;
        if (baseFinderFeed2.getFeedObject().isNativeDramaFeedNotFree()) {
            MMActivity mMActivity2 = yxVar.f105314g;
            kotlin.jvm.internal.o.d(g4Var);
            BaseFinderFeed baseFinderFeed3 = this.f103179e;
            MMActivity context = yxVar.f105314g;
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            v4Var.p(mMActivity2, h4VarM, g4Var, baseFinderFeed3, jzVar != null ? jzVar.f126830m : 0);
            return;
        }
        boolean z16 = baseFinderFeed2 instanceof sf2.f1;
        if (z16) {
            int i17 = this.f103180f;
            if (i17 == 1) {
                baseFinderFeed2.getFeedObject().setShareScene(7);
            } else if (i17 == 3) {
                baseFinderFeed2.getFeedObject().setShareScene(1);
            }
        }
        if (!h4VarM.f96722i) {
            if (z16 && ((sf2.f1) baseFinderFeed2).f355340h) {
                com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "showLongClickForwardGuide", null);
                int color = yxVar.f105314g.getResources().getColor(R.color.f35342m);
                tw4.h4 h4Var = new tw4.h4(g4Var.f367634f, 102, 0);
                h4Var.f367656i = h4VarM.f96718e;
                h4Var.d(R.raw.finder_icons_filled_share, color);
                h4Var.f367662r = h4VarM.f96714a;
                h4Var.D = Boolean.TRUE;
                ((ArrayList) g4Var.f367632d).add(h4Var);
            } else {
                MMActivity mMActivity3 = yxVar.f105314g;
                kotlin.jvm.internal.o.d(g4Var);
                v4Var.B(mMActivity3, g4Var, baseFinderFeed2, h4VarM);
            }
            dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
            yc2.r1 r1Var = yc2.r1.f434439m;
            MMActivity activity = yxVar.f105314g;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((f12.a1) qaVar).lb(r1Var, baseFinderFeed2, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
        }
        MMActivity mMActivity4 = yxVar.f105314g;
        kotlin.jvm.internal.o.d(g4Var);
        v4Var.C(mMActivity4, g4Var, baseFinderFeed2, h4VarM);
        MMActivity context2 = yxVar.f105314g;
        v4Var.k(context2, g4Var, baseFinderFeed2);
        v4Var.E(g4Var, h4VarM);
        v4Var.h(context2, g4Var, baseFinderFeed2, h4VarM);
        v4Var.m(context2, g4Var, baseFinderFeed2);
        v4Var.A(context2, g4Var, baseFinderFeed2);
        v4Var.D(context2, g4Var, baseFinderFeed2);
        v4Var.v(context2, g4Var, baseFinderFeed2);
        v4Var.u(context2, baseFinderFeed2, g4Var);
        v4Var.F(context2, baseFinderFeed2, g4Var);
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar = d05.z.f207384a;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(context2).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar2 != null) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ca(baseFinderFeed2.getItemId(), jzVar2.f126830m);
        }
        kotlin.jvm.internal.o.g(context2, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar3 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(context2).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        if (jzVar3 != null && (dVarR = pp2.k9.R(jzVar3, 0, 1, null)) != null) {
            dVarR.a(new g42.a(16, baseFinderFeed2.getItemId()));
        }
        fk2.n3.f230498a.a(g4Var);
    }
}
