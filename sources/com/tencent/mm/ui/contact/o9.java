package com.tencent.mm.ui.contact;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class o9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f194134d;

    public o9(SelectContactUI selectContactUI) {
        this.f194134d = selectContactUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SelectContactUI selectContactUI = this.f194134d;
        if (selectContactUI.f193624t1) {
            if (selectContactUI.f193627w1 == 0) {
                selectContactUI.f193630y0.setVisibility(8);
                selectContactUI.f193618l1.setVisibility(8);
                selectContactUI.f193621q1.setVisibility(8);
                selectContactUI.f193620p1.setVisibility(0);
                selectContactUI.f193622r1.setTextColor(selectContactUI.getResources().getColor(R.color.a4h));
                selectContactUI.f193622r1.setText(R.string.igk);
                selectContactUI.f193628x0.setBackground(selectContactUI.getResources().getDrawable(R.drawable.ayn));
                return;
            }
            if (selectContactUI.A1 || selectContactUI.E1) {
                selectContactUI.f193630y0.setVisibility(8);
                selectContactUI.f193618l1.setVisibility(0);
                selectContactUI.f193621q1.setVisibility(8);
                selectContactUI.f193620p1.setVisibility(8);
                selectContactUI.f193622r1.setTextColor(selectContactUI.getResources().getColor(R.color.Brand_100));
                selectContactUI.f193622r1.setText(selectContactUI.getString(R.string.igt, Integer.toString(selectContactUI.f193627w1)));
                selectContactUI.f193628x0.setBackground(selectContactUI.getResources().getDrawable(R.drawable.ayo));
                return;
            }
            if (selectContactUI.f193632z1 || selectContactUI.D1) {
                selectContactUI.f193630y0.setVisibility(8);
                selectContactUI.f193618l1.setVisibility(8);
                selectContactUI.f193621q1.setVisibility(0);
                selectContactUI.f193620p1.setVisibility(8);
                selectContactUI.f193622r1.setTextColor(selectContactUI.getResources().getColor(R.color.Brand_100));
                selectContactUI.f193622r1.setText(selectContactUI.getString(R.string.igt, Integer.toString(selectContactUI.f193627w1)));
                selectContactUI.f193628x0.setBackground(selectContactUI.getResources().getDrawable(R.drawable.ayo));
                return;
            }
            selectContactUI.f193630y0.setVisibility(0);
            selectContactUI.f193618l1.setVisibility(8);
            selectContactUI.f193621q1.setVisibility(8);
            selectContactUI.f193620p1.setVisibility(8);
            selectContactUI.f193622r1.setTextColor(selectContactUI.getResources().getColor(R.color.Brand_100));
            selectContactUI.f193622r1.setText(selectContactUI.getString(R.string.igt, Integer.toString(selectContactUI.f193627w1)));
            selectContactUI.f193628x0.setBackground(selectContactUI.getResources().getDrawable(R.drawable.ayo));
        }
    }
}
