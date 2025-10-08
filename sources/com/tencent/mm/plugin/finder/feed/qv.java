package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class qv extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tw4.g4 f103005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f103006e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f103007f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ yx f103008g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f103009h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv(tw4.g4 g4Var, BaseFinderFeed baseFinderFeed, int i16, yx yxVar, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        super(1);
        this.f103005d = g4Var;
        this.f103006e = baseFinderFeed;
        this.f103007f = i16;
        this.f103008g = yxVar;
        this.f103009h = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.o it = (oh5.o) obj;
        kotlin.jvm.internal.o.g(it, "it");
        ((ArrayList) this.f103005d.f367632d).clear();
        BaseFinderFeed baseFinderFeed = this.f103006e;
        if (baseFinderFeed instanceof sf2.f1) {
            int i16 = this.f103007f;
            if (i16 == 1) {
                baseFinderFeed.getFeedObject().setShareScene(7);
            } else if (i16 == 3) {
                baseFinderFeed.getFeedObject().setShareScene(1);
            }
        }
        boolean z16 = !baseFinderFeed.getFeedObject().checkIsEnableShare(103);
        yx yxVar = this.f103008g;
        if (z16) {
            this.f103005d.j(103, (CharSequence) it.f319916e, R.raw.bottomsheet_icon_moment, 0, z16);
            dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
            yc2.r1 r1Var = yc2.r1.f434441n;
            MMActivity activity = yxVar.f105314g;
            kotlin.jvm.internal.o.g(activity, "activity");
            ((f12.a1) qaVar).lb(r1Var, baseFinderFeed, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3());
        } else {
            this.f103005d.j(103, yxVar.f105314g.getString(R.string.f47933f54), R.raw.bottomsheet_icon_moment, 0, z16);
        }
        boolean zCheckIsEnableShare = baseFinderFeed.getFeedObject().checkIsEnableShare(102);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f103009h;
        if (!zCheckIsEnableShare) {
            qo4.w1 w1Var = yxVar.f105326r;
            tw4.g4 zeroLineMenu = i1Var.M;
            kotlin.jvm.internal.o.f(zeroLineMenu, "zeroLineMenu");
            ((com.tencent.mm.pluginsdk.forward.m) w1Var).sa(i1Var, zeroLineMenu);
        }
        j42.a1.y(i1Var, yxVar.f105314g);
        return oh5.f0.f319900a;
    }
}
