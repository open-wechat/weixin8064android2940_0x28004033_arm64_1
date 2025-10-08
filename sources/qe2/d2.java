package qe2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderLiveLotteryListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.na;
import dz0.pa;
import java.util.ArrayList;
import org.json.JSONException;
import pp2.k9;
import tw4.u7;
import wq4.qr1;

/* loaded from: classes.dex */
public final class d2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.y2 f336121d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f336122e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f2 f336123f;

    public d2(sf2.y2 y2Var, c75.s0 s0Var, f2 f2Var) {
        this.f336121d = y2Var;
        this.f336122e = s0Var;
        this.f336123f = f2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, NumberFormatException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (((Number) a20.f118939a.v().p()).intValue() <= 0) {
            u7.makeText(view.getContext(), view.getContext().getResources().getString(R.string.cn9), 0).show();
            ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        sf2.y2 y2Var = this.f336121d;
        String string = y2Var.f355685d.getString(0);
        fk2.p pVar = fk2.p.f230534a;
        fk2.k kVar = fk2.p.f230540g;
        c75.s0 s0Var = this.f336122e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        if (string == null) {
            string = "";
        }
        kVar.c(strE, string, "");
        na naVar = (na) bv4.n0.c(na.class);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        qr1 qr1Var = y2Var.f355685d;
        f2 f2Var = this.f336123f;
        BaseFeedLoader baseFeedLoader = f2Var.f336153e.f115637d;
        kotlin.jvm.internal.o.e(baseFeedLoader, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderLiveLotteryListLoader");
        String str = ((FinderLiveLotteryListLoader) baseFeedLoader).f101625d;
        BaseFeedLoader baseFeedLoader2 = f2Var.f336153e.f115637d;
        kotlin.jvm.internal.o.e(baseFeedLoader2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.feed.model.FinderLiveLotteryListLoader");
        long j16 = ((FinderLiveLotteryListLoader) baseFeedLoader2).f101627f;
        pa paVar = (pa) bv4.n0.c(pa.class);
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        k9 k9VarWc = ((dz0.d2) paVar).Wc(context3);
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).Ca(context2, 1, qr1Var, str, j16, k9VarWc != null ? ((jz) k9VarWc).J3() : null, true);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433889q, "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
