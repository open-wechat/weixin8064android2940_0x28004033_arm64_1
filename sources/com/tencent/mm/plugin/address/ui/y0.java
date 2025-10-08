package com.tencent.mm.plugin.address.ui;

import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.address.model.RcptItem;
import com.tencent.mm.ui.oj;

/* loaded from: classes10.dex */
public final class y0 implements ViewPager.OnPageChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f70273d;

    public y0(m1 m1Var) {
        this.f70273d = m1Var;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectAddressDialog", "onPageSelected", null);
        m1 m1Var = this.f70273d;
        TextView[] textViewArr = {(TextView) ((oh5.n) m1Var.f70215x).getValue(), (TextView) ((oh5.n) m1Var.f70216y).getValue(), (TextView) ((oh5.n) m1Var.f70217z).getValue(), (TextView) ((oh5.n) m1Var.A).getValue()};
        int i17 = 0;
        int i18 = 0;
        while (i17 < 4) {
            TextView textView = textViewArr[i17];
            int i19 = i18 + 1;
            RcptItem rcptItem = i18 >= m1Var.D.size() ? null : (RcptItem) m1Var.D.get(i18);
            if (rcptItem != null) {
                if (textView != null) {
                    textView.setText(rcptItem.f70006d);
                }
                if (textView != null) {
                    textView.setTextColor(m1Var.getContext().getResources().getColor(R.color.a0c));
                }
            } else {
                if (textView != null) {
                    CharSequence hint = textView.getHint();
                    textView.setText(hint != null ? hint.toString() : null);
                }
                if (textView != null) {
                    textView.setTextColor(m1Var.getContext().getResources().getColor(R.color.f36062tk));
                }
            }
            if (textView != null) {
                textView.setVisibility(m1Var.C > i18 ? 0 : 4);
            }
            if (i16 == i18) {
                if (textView != null) {
                    oj.o0(textView.getPaint(), 0.8f);
                }
            } else if (textView != null) {
                oj.q0(textView.getPaint());
            }
            i17++;
            i18 = i19;
        }
    }
}
