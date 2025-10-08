package b23;

import android.app.Dialog;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.model.u5;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.b2;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import nt0.w1;
import rg0.j1;
import tw4.u7;

/* loaded from: classes10.dex */
public class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11321d;

    public v(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI) {
        this.f11321d = snsLuckyMoneyPrepareUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long jG0;
        long j16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = g0.INSTANCE;
        int i16 = SnsLuckyMoneyPrepareUI.f137066J;
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11321d;
        g0Var.c(11701, 4, 0, 0, Integer.valueOf(snsLuckyMoneyPrepareUI.N6()), 4);
        if (snsLuckyMoneyPrepareUI.f137068i.c() != 0) {
            u7.makeText(snsLuckyMoneyPrepareUI.getContext(), R.string.kfm, 0).show();
        } else {
            int input = snsLuckyMoneyPrepareUI.f137067h.getInput();
            double input2 = snsLuckyMoneyPrepareUI.f137068i.getInput();
            if (snsLuckyMoneyPrepareUI.A == 1) {
                long jG02 = r1.G0(input2);
                j1.i();
                j1.u().d().w(356354, Integer.valueOf(input));
                j16 = 0;
                jG0 = jG02;
            } else {
                jG0 = r1.G0(input * input2);
                long jG03 = r1.G0(input2);
                j1.i();
                j1.u().d().w(356353, Integer.valueOf(input));
                j16 = jG03;
            }
            String input3 = snsLuckyMoneyPrepareUI.f137069m.getInput();
            if (x8.K0(input3)) {
                input3 = snsLuckyMoneyPrepareUI.getString(R.string.gjq);
            }
            String str = input3;
            String stringExtra = snsLuckyMoneyPrepareUI.getIntent().getStringExtra("key_username");
            snsLuckyMoneyPrepareUI.doSceneProgress((!snsLuckyMoneyPrepareUI.E || x8.K0(stringExtra)) ? new u5(input, jG0, j16, snsLuckyMoneyPrepareUI.A, str, z4.l(), null, null, w1.s(), w1.m(), snsLuckyMoneyPrepareUI.B, "") : new u5(input, jG0, j16, snsLuckyMoneyPrepareUI.A, str, z4.l(), stringExtra, z4.m(stringExtra), w1.s(), w1.m(), snsLuckyMoneyPrepareUI.B, ""), false);
            Dialog dialog = snsLuckyMoneyPrepareUI.f137076t;
            if (dialog != null) {
                dialog.show();
            } else {
                snsLuckyMoneyPrepareUI.f137076t = b2.h(snsLuckyMoneyPrepareUI.getContext(), true, new u(this));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
