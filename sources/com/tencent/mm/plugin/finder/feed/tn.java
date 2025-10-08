package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class tn extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.g4 f103236d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f103237e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gp f103238f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f103239g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn(tw4.g4 g4Var, BaseFinderFeed baseFinderFeed, gp gpVar, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        super(1);
        this.f103236d = g4Var;
        this.f103237e = baseFinderFeed;
        this.f103238f = gpVar;
        this.f103239g = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.o it = (oh5.o) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ((ArrayList) this.f103236d.f367632d).clear();
        BaseFinderFeed baseFinderFeed = this.f103237e;
        boolean z16 = !baseFinderFeed.getFeedObject().checkIsEnableShare(103);
        gp gpVar = this.f103238f;
        if (z16) {
            this.f103236d.j(103, (CharSequence) it.f319916e, R.raw.bottomsheet_icon_moment, 0, z16);
        } else {
            this.f103236d.j(103, gpVar.f100963d.getString(R.string.f47933f54), R.raw.bottomsheet_icon_moment, 0, z16);
        }
        boolean zCheckIsEnableShare = baseFinderFeed.getFeedObject().checkIsEnableShare(102);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f103239g;
        if (!zCheckIsEnableShare) {
            qo4.w1 w1Var = gpVar.A;
            tw4.g4 zeroLineMenu = i1Var.M;
            kotlin.jvm.internal.o.f(zeroLineMenu, "zeroLineMenu");
            ((com.tencent.mm.pluginsdk.forward.m) w1Var).sa(i1Var, zeroLineMenu);
        }
        gp.k(gpVar, i1Var);
        return oh5.f0.f319900a;
    }
}
