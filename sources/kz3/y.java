package kz3;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.r6;
import com.tencent.mm.plugin.sns.model.s6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import mh4.l2;
import sb0.e3;
import sb0.w2;

/* loaded from: classes4.dex */
public final class y extends com.tencent.mm.plugin.sns.ui.listener.h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f294767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f294768e;

    public y(z zVar, Context context) {
        this.f294767d = zVar;
        this.f294768e = context;
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public void a(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo) {
        SnsMethodCalculate.markStartTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveContentTranslateClick$descMenuListener$1");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        z zVar = this.f294767d;
        nz3.p pVarC = zVar.c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveContentTranslateClick$descMenuListener$1");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("isNoCopy", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        boolean zBooleanValue = ((Boolean) ((oh5.n) pVarC.O1).getValue()).booleanValue();
        SnsMethodCalculate.markEndTimeMs("isNoCopy", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        Context context = this.f294768e;
        if (!zBooleanValue) {
            menu.add(0, 0, 0, context.getString(R.string.f46330sr));
        }
        oq4.l.g("favorite");
        menu.add(0, 1, 0, context.getString(R.string.hjg));
        SnsMethodCalculate.markStartTimeMs("setIsTranslateView", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        m2.j("MicroMsg.SnsMenuActionReporter", "setIsTranslateView >> true", null);
        gx3.v0.f256927c = true;
        SnsMethodCalculate.markEndTimeMs("setIsTranslateView", "com.tencent.mm.plugin.sns.report.SnsMenuActionReporter");
        if (!pVarC.isAd()) {
            SnsMethodCalculate.markStartTimeMs("isTranslatedPost", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveContentTranslateClick");
            nz3.p pVarC2 = zVar.c();
            r6 r6VarF = s6.f(pVarC2 != null ? pVarC2.i1() : null);
            boolean z16 = (r6VarF == null || !r6VarF.f154889d || r6VarF.f154890e || (r6VarF.f154891f & 2) == 0) ? false : true;
            SnsMethodCalculate.markEndTimeMs("isTranslatedPost", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveContentTranslateClick");
            if (z16) {
                s6.d(menu, true);
            } else {
                s6.c(menu, true);
            }
        }
        s6.b(menu, true);
        com.tencent.mm.plugin.sns.abtest.a.b(menu, pVarC.g1());
        ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        if (!l2.l()) {
            menu.add(0, 27, 0, context.getString(R.string.f47173cg4));
            String str = pVarC.m1().ContentDesc;
            boolean z17 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            tb0.z0 z0Var = (tb0.z0) bv4.n0.c(tb0.z0.class);
            ((o10.u) ((q10.q) bv4.n0.c(q10.q.class))).getClass();
            String strK = es2.n.k(77);
            String strF1 = pVarC.f1();
            long length = str.length();
            ((w2) z0Var).getClass();
            mh4.e3.d(1, strK, 77, 0, "", "", strF1, "", 3, "", 0L, length, 5, "", "", -1, 0);
        }
        SnsMethodCalculate.markEndTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveContentTranslateClick$descMenuListener$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveContentTranslateClick$descMenuListener$1");
        kotlin.jvm.internal.o.g(view, "view");
        z zVar = this.f294767d;
        nz3.p pVarC = zVar.c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveContentTranslateClick$descMenuListener$1");
            return false;
        }
        zVar.e().c(view, pVarC.c1(), pVarC.m1());
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveContentTranslateClick$descMenuListener$1");
        return true;
    }
}
