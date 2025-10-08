package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import org.json.JSONException;
import wq4.ok1;
import wq4.wl1;

/* loaded from: classes3.dex */
public final class j20 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ k20 f112150d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j20(k20 k20Var) {
        super(1);
        this.f112150d = k20Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean z16 = false;
        if ((fVar != null && fVar.f66520a == 0) && fVar.f66521b == 0) {
            k20 k20Var = this.f112150d;
            com.tencent.mm.ui.widget.dialog.v1 v1Var = k20Var.f112276o;
            if (v1Var != null && !v1Var.f()) {
                z16 = true;
            }
            if (z16 || k20Var.H || k20Var.I) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVisitorGameTeamWidget", "refresh game team fail", null);
            } else {
                ok1 ok1Var = (ok1) ((wl1) fVar.f66523d).getCustom(1);
                if (ok1Var != null) {
                    com.tencent.mm.plugin.finder.live.plugin.i iVar = k20Var.f112264c;
                    ((zd2.v0) iVar.P0(zd2.v0.class)).W5(ok1Var);
                    ((zd2.v0) iVar.P0(zd2.v0.class)).q6(((wl1) fVar.f66523d).getBoolean(3));
                    k20Var.q(ok1Var);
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
