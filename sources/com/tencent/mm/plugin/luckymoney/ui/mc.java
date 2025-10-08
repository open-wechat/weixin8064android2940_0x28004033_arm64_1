package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class mc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewPrepareUI f138570d;

    public mc(LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI) {
        this.f138570d = luckyMoneyNewPrepareUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = this.f138570d;
        TextView textView = (TextView) luckyMoneyNewPrepareUI.findViewById(R.id.j1h);
        ImageView imageView = (ImageView) luckyMoneyNewPrepareUI.findViewById(R.id.j1e);
        if (textView == null || imageView == null) {
            return;
        }
        int left = (imageView.getLeft() - is4.a.b(luckyMoneyNewPrepareUI.getContext(), 8)) - (textView.getRight() + is4.a.b(luckyMoneyNewPrepareUI.getContext(), 52));
        if (left > 0) {
            String str = LuckyMoneyNewPrepareUI.f137548r2;
            TextView textView2 = luckyMoneyNewPrepareUI.N;
            if (textView2 == null) {
                return;
            }
            textView2.setMaxWidth(left);
        }
    }
}
