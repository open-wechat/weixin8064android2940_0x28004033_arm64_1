package com.tencent.mm.plugin.luckymoney.ui;

/* loaded from: classes10.dex */
public class l6 implements tw4.c1 {

    /* renamed from: a */
    public final /* synthetic */ int f138509a;

    /* renamed from: b */
    public final /* synthetic */ m6 f138510b;

    public l6(m6 m6Var, int i16) {
        this.f138510b = m6Var;
        this.f138509a = i16;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        m6 m6Var = this.f138510b;
        com.tencent.mm.plugin.luckymoney.model.b4 item = m6Var.f138561d.f137474w.getItem(this.f138509a);
        if (item != null) {
            LuckyMoneyMyRecordUI luckyMoneyMyRecordUI = m6Var.f138561d;
            int i17 = this.f138509a;
            luckyMoneyMyRecordUI.E = i17;
            luckyMoneyMyRecordUI.getClass();
            if (i17 < 0 || i17 > luckyMoneyMyRecordUI.f137474w.getCount()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyMyRecordUI", "param is illegal", null);
            } else {
                luckyMoneyMyRecordUI.doSceneProgress(new com.tencent.mm.plugin.luckymoney.model.o5(item.f136529t, item.f136528s, luckyMoneyMyRecordUI.f137462h, i17, "v1.0"));
            }
        }
    }
}
