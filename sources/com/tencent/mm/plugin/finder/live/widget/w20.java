package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import wq4.ok1;
import wq4.wl1;

/* loaded from: classes3.dex */
public final class w20 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ x20 f113497d;

    /* renamed from: e */
    public final /* synthetic */ qd2.p f113498e;

    /* renamed from: f */
    public final /* synthetic */ int f113499f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w20(x20 x20Var, qd2.p pVar, int i16) {
        super(1);
        this.f113497d = x20Var;
        this.f113498e = pVar;
        this.f113499f = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if ((fVar != null && fVar.f66520a == 0) && fVar.f66521b == 0) {
            ok1 ok1Var = (ok1) ((wl1) fVar.f66523d).getCustom(1);
            if (ok1Var != null) {
                x20 x20Var = this.f113497d;
                ((zd2.v0) x20Var.f113594c.P0(zd2.v0.class)).W5(ok1Var);
                ((zd2.v0) x20Var.f113594c.P0(zd2.v0.class)).q6(((wl1) fVar.f66523d).getBoolean(3));
                this.f113498e.f335615h = ok1Var;
                WxRecyclerAdapter wxRecyclerAdapter = x20Var.f113607p;
                if (wxRecyclerAdapter != null) {
                    wxRecyclerAdapter.notifyItemChanged(this.f113499f);
                }
            }
        } else {
            StringBuilder sb6 = new StringBuilder("refresh gameteam fail: ");
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
            sb6.append(' ');
            sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderLiveVisitorGameTeamWidget", sb6.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
