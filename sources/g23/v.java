package g23;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI;
import tw4.u7;

/* loaded from: classes7.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f235220d;

    public v(c0 c0Var) {
        this.f235220d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[11];
        objArr[0] = 18;
        objArr[1] = 0;
        c0 c0Var = this.f235220d;
        objArr[2] = c0Var.f235179u;
        AppCompatActivity activity = c0Var.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        objArr[3] = luckyMoneyNewPrepareUI != null ? luckyMoneyNewPrepareUI.g7() : null;
        objArr[4] = "";
        objArr[5] = "";
        objArr[6] = c0Var.K3();
        objArr[7] = Integer.valueOf(c0Var.f235166e.size());
        objArr[8] = c0Var.f235180v;
        objArr[9] = 0;
        objArr[10] = c0Var.f235178t;
        g0Var.c(18890, objArr);
        u7.m(c0Var.getActivity(), c0Var.getActivity().getResources().getString(R.string.lha));
    }
}
