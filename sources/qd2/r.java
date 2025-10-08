package qd2;

import android.content.Context;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.lf0;
import com.tencent.mm.plugin.finder.live.widget.k20;
import com.tencent.mm.plugin.finder.live.widget.s10;
import com.tencent.mm.plugin.finder.live.widget.t10;
import java.util.ArrayList;
import java.util.UUID;
import md2.k4;
import tw4.u7;
import wq4.az2;
import wq4.gk1;
import wq4.ok1;
import wq4.uy0;
import yc2.p0;
import yc2.q3;
import zd2.v0;

/* loaded from: classes3.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ok1 f335617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f335618e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f335619f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s f335620g;

    public r(ok1 ok1Var, s0 s0Var, p pVar, s sVar) {
        this.f335617d = ok1Var;
        this.f335618e = s0Var;
        this.f335619f = pVar;
        this.f335620g = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ok1 ok1Var;
        k20 k20Var;
        k20 k20Var2;
        uy0 uy0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/convert/GameTogetherVisitorTeamConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ok1 ok1Var2 = this.f335617d;
        Integer numValueOf = ok1Var2 != null ? Integer.valueOf(ok1Var2.getInteger(0)) : null;
        boolean zIsTeenMode = ((l44.a0) n0.c(l44.a0.class)).isTeenMode();
        p pVar = this.f335619f;
        s sVar = this.f335620g;
        if (zIsTeenMode) {
            Context context = this.f335618e.f20431e;
            u7.g(context, context.getResources().getString(R.string.e4w));
        } else if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 2)) {
            ok1 ok1Var3 = pVar.f335615h;
            if (ok1Var3 != null) {
                gk1 gk1Var = ((v0) sVar.f335621e.P0(v0.class)).f444216s2;
                lf0 lf0Var = (lf0) sVar.f335621e.W0(lf0.class);
                if (lf0Var != null && (k20Var2 = lf0Var.f107320s) != null) {
                    k20Var2.b(new s10(k20Var2, numValueOf.intValue(), ok1Var3, gk1Var, null));
                }
                aj0.c.e(sVar.f335622f, aj0.b.f3830w2, null, 2, null);
            }
        } else if (((numValueOf != null && numValueOf.intValue() == 3) || (numValueOf != null && numValueOf.intValue() == 4)) && (ok1Var = pVar.f335615h) != null) {
            lf0 lf0Var2 = (lf0) sVar.f335621e.W0(lf0.class);
            if (lf0Var2 != null && (k20Var = lf0Var2.f107320s) != null) {
                k20Var.b(new t10(k20Var, ok1Var));
            }
            aj0.c.e(sVar.f335622f, aj0.b.f3830w2, null, 2, null);
        }
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0 p0Var = (p0) mVarC;
        q3 q3Var = q3.E;
        lf0.g gVar = new lf0.g();
        gVar.o("type", 33);
        String string = gVar.toString();
        lf0.g gVar2 = new lf0.g();
        gVar2.h("click_id", UUID.randomUUID().toString());
        k4 k4Var = k4.f304092a;
        az2 az2Var = ((v0) sVar.f335621e.P0(v0.class)).V5;
        gVar2.o("game_type", k4Var.i3(az2Var != null ? az2Var.getInteger(2) : 0));
        ok1 ok1Var4 = pVar.f335615h;
        gVar2.h("appid", (ok1Var4 == null || (uy0Var = (uy0) ok1Var4.getCustom(21)) == null) ? null : uy0Var.getString(0));
        p0.Ma(p0Var, q3Var, string, 0L, null, null, gVar2.toString(), null, null, 220, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/convert/GameTogetherVisitorTeamConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
