package qe2;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class g2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ sf2.z2 f336164d;

    /* renamed from: e */
    public final /* synthetic */ j2 f336165e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f336166f;

    public g2(sf2.z2 z2Var, j2 j2Var, c75.s0 s0Var) {
        this.f336164d = z2Var;
        this.f336165e = j2Var;
        this.f336166f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, NumberFormatException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersHeaderConvert$setClaimInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).hc(yc2.g1.f433895w, "");
        sf2.z2 z2Var = this.f336164d;
        int i16 = z2Var.f355704h;
        c75.s0 s0Var = this.f336166f;
        if (i16 == 1) {
            j2.n(this.f336165e, s0Var, z2Var.f355703g);
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", z2Var.f355702f);
            oq4.l.j(s0Var.f20431e, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/FinderLotteryWinnersHeaderConvert$setClaimInfo$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
