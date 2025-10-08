package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class m6 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyMyRecordUI f138561d;

    public m6(LuckyMoneyMyRecordUI luckyMoneyMyRecordUI) {
        this.f138561d = luckyMoneyMyRecordUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        if (i16 >= 1) {
            LuckyMoneyMyRecordUI luckyMoneyMyRecordUI = this.f138561d;
            if (i16 <= luckyMoneyMyRecordUI.f137474w.getCount()) {
                tw4.e1.g(luckyMoneyMyRecordUI, luckyMoneyMyRecordUI.getResources().getString(R.string.glj), null, luckyMoneyMyRecordUI.getResources().getString(R.string.f46338t0), new l6(this, i16 - 1));
            }
        }
        return true;
    }
}
