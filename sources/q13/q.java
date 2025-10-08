package q13;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.sb;
import com.tencent.mm.wallet_core.ui.r1;
import tw4.u7;
import wq4.gf5;

/* loaded from: classes10.dex */
public class q extends sb {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f332285e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyPrepareUI f332286f;

    public q(WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI, String str) {
        this.f332286f = wxaLuckyMoneyPrepareUI;
        this.f332285e = str;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View view) {
        WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI = this.f332286f;
        if (wxaLuckyMoneyPrepareUI.f136363i == null) {
            m2.e("MicroMsg.WxaLuckyMoneyPrepareUI", "Click PrepareBtn but, mLogic == null", null);
            return;
        }
        if (wxaLuckyMoneyPrepareUI.f136366o.c() != 0) {
            u7.makeText(wxaLuckyMoneyPrepareUI.getContext(), R.string.kfm, 0).show();
            return;
        }
        int input = wxaLuckyMoneyPrepareUI.f136365n.getInput();
        double input2 = wxaLuckyMoneyPrepareUI.f136366o.getInput();
        String input3 = wxaLuckyMoneyPrepareUI.f136367p.getInput();
        if (x8.K0(input3)) {
            input3 = this.f332285e;
            if (x8.K0(input3)) {
                input3 = wxaLuckyMoneyPrepareUI.getString(R.string.gjq);
            }
        }
        n13.i iVar = wxaLuckyMoneyPrepareUI.f136364m;
        if (iVar == n13.i.RANDOM_LUCK) {
            a aVar = wxaLuckyMoneyPrepareUI.f136363i;
            int iG0 = (int) r1.G0(input2);
            int i16 = wxaLuckyMoneyPrepareUI.f136376y;
            a0 a0Var = (a0) aVar;
            a0Var.getClass();
            m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "prepareRandomLuckyMoney() called with: moneyTotalAmount = [" + iG0 + "], packageAmount = [" + input + "], wishing = [" + input3 + "], scope = [" + i16 + "]", null);
            if (a0Var.f332248d == null) {
                return;
            }
            gf5 gf5Var = new gf5();
            gf5Var.f399860d = a0Var.f332249e;
            gf5Var.f399861e = 1;
            gf5Var.f399862f = input;
            gf5Var.f399863g = iG0;
            gf5Var.f399865i = input3;
            gf5Var.f399866m = i16;
            a0Var.b(gf5Var);
            return;
        }
        if (iVar == n13.i.FIX_NORMAL) {
            a aVar2 = wxaLuckyMoneyPrepareUI.f136363i;
            int iG02 = (int) r1.G0(input2);
            int i17 = wxaLuckyMoneyPrepareUI.f136376y;
            a0 a0Var2 = (a0) aVar2;
            a0Var2.getClass();
            m2.j("MicroMsg.WxaPrepareLuckyMoneyLogic", "prepareFixLuckyMoney() called with: packageMoneyAmount = [" + iG02 + "], packageAmount = [" + input + "], wishing = [" + input3 + "], scope = [" + i17 + "]", null);
            if (a0Var2.f332248d == null) {
                return;
            }
            gf5 gf5Var2 = new gf5();
            gf5Var2.f399860d = a0Var2.f332249e;
            gf5Var2.f399861e = 0;
            gf5Var2.f399862f = input;
            gf5Var2.f399864h = iG02;
            gf5Var2.f399865i = input3;
            gf5Var2.f399866m = i17;
            a0Var2.b(gf5Var2);
        }
    }
}
