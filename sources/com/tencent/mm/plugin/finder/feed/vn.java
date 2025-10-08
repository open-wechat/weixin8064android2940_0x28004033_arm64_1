package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class vn implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gp f105056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f105057e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f105058f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f105059g;

    public vn(gp gpVar, BaseFinderFeed baseFinderFeed, int i16, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f105056d = gpVar;
        this.f105057e = baseFinderFeed;
        this.f105058f = i16;
        this.f105059g = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException, Resources.NotFoundException {
        Class cls;
        String str;
        g42.d dVarR;
        tw4.g4 g4Var2 = g4Var;
        gp gpVar = this.f105056d;
        boolean z16 = gpVar.f100981y;
        com.tencent.mm.plugin.finder.assist.v4 v4Var = com.tencent.mm.plugin.finder.assist.v4.f97129a;
        BaseFinderFeed baseFinderFeed = this.f105057e;
        MMActivity activity = gpVar.f100963d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f105059g;
        int i16 = this.f105058f;
        if (z16) {
            cls = com.tencent.mm.plugin.finder.viewmodel.component.jz.class;
            str = "context";
            if (g4Var.z()) {
                MMActivity mMActivity = gpVar.f100963d;
                BaseFinderFeed baseFinderFeed2 = this.f105057e;
                com.tencent.mm.plugin.finder.assist.h4 h4VarM = com.tencent.mm.plugin.finder.assist.v4.M(v4Var, mMActivity, baseFinderFeed2, 0, new tn(g4Var2, baseFinderFeed2, gpVar, i1Var), new un(g4Var2, i1Var, gpVar), 4, null);
                if (baseFinderFeed.getFeedObject().isNativeDramaFeedNotFree()) {
                    BaseFinderFeed baseFinderFeed3 = this.f105057e;
                    kotlin.jvm.internal.o.g(activity, str);
                    com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(cls);
                    v4Var.p(activity, h4VarM, g4Var, baseFinderFeed3, jzVar != null ? jzVar.f126830m : 0);
                    return;
                }
                v4Var.B(activity, g4Var2, baseFinderFeed, h4VarM);
                v4Var.C(activity, g4Var2, baseFinderFeed, h4VarM);
                v4Var.k(activity, g4Var2, baseFinderFeed);
                v4Var.E(g4Var2, h4VarM);
                v4Var.h(activity, g4Var2, baseFinderFeed, h4VarM);
                v4Var.m(activity, g4Var2, baseFinderFeed);
                v4Var.A(activity, g4Var2, baseFinderFeed);
                v4Var.D(activity, g4Var2, baseFinderFeed);
                v4Var.v(activity, g4Var2, baseFinderFeed);
                v4Var.u(activity, baseFinderFeed, g4Var2);
                v4Var.F(activity, baseFinderFeed, g4Var2);
                kotlin.jvm.internal.o.g(activity, "activity");
                al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(cls)).J3();
                lf0.g gVar = new lf0.g();
                gVar.h("ref_eid", i16 == 1 ? "forward" : "tridot");
                fk2.p5 p5Var = fk2.p5.f230556a;
                p5Var.d(al2VarJ3, "delete", false, gVar);
                p5Var.d(al2VarJ3, i16 != 1 ? "tridot" : "forward", true, new lf0.g());
            }
        } else {
            cls = com.tencent.mm.plugin.finder.viewmodel.component.jz.class;
            str = "context";
            com.tencent.mm.plugin.finder.assist.h4 h4VarM2 = com.tencent.mm.plugin.finder.assist.v4.M(v4Var, gpVar.f100963d, baseFinderFeed, 0, new rn(g4Var2, baseFinderFeed, gpVar, i1Var), new sn(g4Var2, i1Var, gpVar), 4, null);
            if (baseFinderFeed.getFeedObject().isNativeDramaFeedNotFree()) {
                MMActivity mMActivity2 = gpVar.f100963d;
                kotlin.jvm.internal.o.d(g4Var);
                BaseFinderFeed baseFinderFeed4 = this.f105057e;
                kotlin.jvm.internal.o.g(activity, str);
                com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(cls);
                v4Var.p(mMActivity2, h4VarM2, g4Var, baseFinderFeed4, jzVar2 != null ? jzVar2.f126830m : 0);
                return;
            }
            if (baseFinderFeed instanceof sf2.f1) {
                if (i16 == 1) {
                    baseFinderFeed.getFeedObject().setShareScene(7);
                } else if (i16 == 3) {
                    baseFinderFeed.getFeedObject().setShareScene(1);
                }
            }
            kotlin.jvm.internal.o.d(g4Var);
            g4Var2 = g4Var;
            v4Var.B(activity, g4Var2, baseFinderFeed, h4VarM2);
            v4Var.C(activity, g4Var2, baseFinderFeed, h4VarM2);
            v4Var.k(activity, g4Var2, baseFinderFeed);
            v4Var.E(g4Var2, h4VarM2);
            v4Var.h(activity, g4Var2, baseFinderFeed, h4VarM2);
            v4Var.m(activity, g4Var2, baseFinderFeed);
            v4Var.A(activity, g4Var2, baseFinderFeed);
            v4Var.D(activity, g4Var2, baseFinderFeed);
            v4Var.v(activity, g4Var2, baseFinderFeed);
            v4Var.u(activity, baseFinderFeed, g4Var2);
            v4Var.F(activity, baseFinderFeed, g4Var2);
        }
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        long itemId = baseFinderFeed.getItemId();
        kotlin.jvm.internal.o.g(activity, str);
        d05.z zVar = d05.z.f207384a;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar3 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(activity).a(cls);
        f3Var.Ca(itemId, jzVar3 != null ? jzVar3.f126830m : 0);
        kotlin.jvm.internal.o.g(activity, str);
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar4 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(activity).a(cls);
        if (jzVar4 != null && (dVarR = pp2.k9.R(jzVar4, 0, 1, null)) != null) {
            dVarR.a(new g42.a(16, baseFinderFeed.getItemId()));
        }
        fk2.n3 n3Var = fk2.n3.f230498a;
        kotlin.jvm.internal.o.d(g4Var);
        n3Var.a(g4Var2);
    }
}
