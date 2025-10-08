package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.RedEnvSendWithEmoticonClickStruct;

/* loaded from: classes10.dex */
public final class za extends com.tencent.mm.ui.sb {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f139092e;

    public za(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f139092e = luckyMoneyNewPrepareUI;
    }

    @Override // com.tencent.mm.ui.sb
    public void a(View v16) {
        EditText editText;
        EditText editText2;
        kotlin.jvm.internal.o.g(v16, "v");
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f139092e;
        AppCompatActivity context = luckyMoneyNewPrepareUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((g23.c0) d05.z.f207384a.a(context).a(g23.c0.class)).C3();
        i13.k.f266230a.a(9);
        luckyMoneyNewPrepareUI.F1 = new RedEnvSendWithEmoticonClickStruct();
        RedEnvSendWithEmoticonClickStruct redEnvSendWithEmoticonClickStruct = luckyMoneyNewPrepareUI.F1;
        if (redEnvSendWithEmoticonClickStruct != null) {
            redEnvSendWithEmoticonClickStruct.f57017d = 6L;
        }
        if (redEnvSendWithEmoticonClickStruct != null) {
            redEnvSendWithEmoticonClickStruct.k();
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[5];
        objArr[0] = 8;
        objArr[1] = Integer.valueOf(luckyMoneyNewPrepareUI.X1);
        objArr[2] = Float.valueOf(luckyMoneyNewPrepareUI.W1);
        LuckyMoneyMoneyInputView luckyMoneyMoneyInputView = luckyMoneyNewPrepareUI.f137567i;
        objArr[3] = (luckyMoneyMoneyInputView == null || (editText2 = luckyMoneyMoneyInputView.getEditText()) == null) ? null : editText2.getText();
        LuckyMoneyNumInputView luckyMoneyNumInputView = luckyMoneyNewPrepareUI.f137565h;
        objArr[4] = (luckyMoneyNumInputView == null || (editText = luckyMoneyNumInputView.getEditText()) == null) ? null : editText.getText();
        g0Var.c(25925, objArr);
        if (!((mq4.p) bv4.n0.c(mq4.p.class)).canOpenKindaCashier(luckyMoneyNewPrepareUI)) {
            String str = LuckyMoneyNewPrepareUI.f137548r2;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyNewPrepareUI", "can not request hb while authen", null);
            g0Var.y(965, 55);
        } else {
            z5 z5Var = luckyMoneyNewPrepareUI.T;
            if ((z5Var.f139085b || z5Var.b()) ? false : true) {
                luckyMoneyNewPrepareUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewPrepareUI", "doPrePareBtnClick()", null);
                luckyMoneyNewPrepareUI.U6(0);
            }
        }
    }
}
