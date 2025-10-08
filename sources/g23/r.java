package g23;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes7.dex */
public final class r implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f235211d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f235212e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f235213f;

    public r(String str, boolean z16, c0 c0Var) {
        this.f235211d = str;
        this.f235212e = z16;
        this.f235213f = c0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[doGetCgiTimer] inputText: " + this.f235211d + "\uff0cinterruptRecommend : " + this.f235212e, null);
        if (!this.f235212e) {
            c0 c0Var = this.f235213f;
            String str = this.f235211d;
            c0Var.getClass();
            if (str == null || str.length() == 0) {
                m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[doRecommendCgi] inputContent is null", null);
                ((t0) t0.f344539d).B(new c(c0Var));
            } else {
                m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[doRecommendCgi] start: " + str, null);
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[11];
                objArr[0] = 13;
                objArr[1] = 0;
                objArr[2] = c0Var.f235179u;
                AppCompatActivity activity = c0Var.getActivity();
                LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
                objArr[3] = luckyMoneyNewPrepareUI != null ? luckyMoneyNewPrepareUI.g7() : null;
                objArr[4] = "";
                objArr[5] = "";
                objArr[6] = str;
                objArr[7] = Integer.valueOf(c0Var.f235166e.size());
                objArr[8] = c0Var.f235180v;
                objArr[9] = 0;
                objArr[10] = "";
                g0Var.c(18890, objArr);
                ma5.g gVarJ = new a(str, c0Var.f235179u).j();
                AppCompatActivity activity2 = c0Var.getActivity();
                gVarJ.m(activity2 instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity2 : null);
                gVarJ.K(new h(c0Var, str));
            }
        }
        return true;
    }
}
