package kz3;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.q2;
import com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.t4;
import wq4.mv5;

/* loaded from: classes4.dex */
public final class q implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f294745d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f294746e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nz3.p f294747f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ mv5 f294748g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f294749h;

    public q(kotlin.jvm.internal.h0 h0Var, v vVar, nz3.p pVar, mv5 mv5Var, View view) {
        this.f294745d = h0Var;
        this.f294746e = vVar;
        this.f294747f = pVar;
        this.f294748g = mv5Var;
        this.f294749h = view;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$clickSelfComment$menuItemSelectedListener$1");
        int itemId = menuItem.getItemId();
        mv5 mv5Var = this.f294748g;
        nz3.p pVar = this.f294747f;
        v vVar = this.f294746e;
        if (itemId == 0) {
            kotlin.jvm.internal.h0 h0Var = this.f294745d;
            if (com.tencent.mm.sdk.platformtools.b0.f((CharSequence) h0Var.f292782d)) {
                tw4.e1.S(vVar.b(), vVar.b().getString(R.string.f46332st));
                yo3.a.INSTANCE.C8(4, pVar.f1() + ':' + mv5Var.f405210m, x8.n0((String) h0Var.f292782d));
            } else {
                tw4.e1.S(vVar.b(), vVar.b().getString(R.string.f46331ss));
            }
        } else if (itemId == 1) {
            q2 q2Var = new q2(pVar.G0(), pVar.isAd() ? 6 : 4, mv5Var);
            rg0.j1.n().f345592b.g(q2Var);
            Context context = vVar.b();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ImproveMainUIC improveMainUIC = (ImproveMainUIC) zVar.a((AppCompatActivity) context).a(ImproveMainUIC.class);
            String string = vVar.b().getString(R.string.f46545yv);
            String string2 = vVar.b().getString(R.string.j9z);
            p pVar2 = new p(q2Var);
            improveMainUIC.getClass();
            SnsMethodCalculate.markStartTimeMs("showOpDialog", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
            m2.j("MicroMsg.Improve.MainUIC", "showOpDialog: ", null);
            improveMainUIC.f158918s = tw4.e1.P(improveMainUIC.getContext(), string, string2, true, true, pVar2);
            SnsMethodCalculate.markEndTimeMs("showOpDialog", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
            int i17 = mv5Var.f405210m;
            String str = mv5Var.f405204d;
            qz3.g gVar = qz3.g.f341232a;
            SnsMethodCalculate.markStartTimeMs("relocateFeed$default", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
            gVar.a(this.f294749h, 0);
            SnsMethodCalculate.markEndTimeMs("relocateFeed$default", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveFeedRelocateUtil");
            com.tencent.mm.plugin.sns.statistics.l0.f155111l0.N(pVar.g1(), i17, str, 1);
        }
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveCommentClick$clickSelfComment$menuItemSelectedListener$1");
    }
}
