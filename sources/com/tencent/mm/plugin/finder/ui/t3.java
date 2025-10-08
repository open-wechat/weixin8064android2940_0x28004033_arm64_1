package com.tencent.mm.plugin.finder.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class t3 implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f122102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f122103e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderCreateContactUI f122104f;

    public t3(TextView textView, int i16, FinderCreateContactUI finderCreateContactUI) {
        this.f122102d = textView;
        this.f122103e = i16;
        this.f122104f = finderCreateContactUI;
    }

    @Override // a45.e
    public void K5(String str) {
        String strValueOf = String.valueOf(this.f122103e);
        TextView textView = this.f122102d;
        textView.setText(strValueOf);
        textView.setTextColor(this.f122104f.getResources().getColor(R.color.BW_0_Alpha_0_3));
    }

    @Override // a45.e
    public void f1(String str) {
        int i16 = this.f122103e;
        int iB = com.tencent.mm.ui.tools.q3.b(i16, str);
        String strValueOf = String.valueOf(iB);
        TextView textView = this.f122102d;
        textView.setText(strValueOf);
        FinderCreateContactUI finderCreateContactUI = this.f122104f;
        textView.setTextColor(finderCreateContactUI.getResources().getColor(R.color.BW_0_Alpha_0_3));
        int i17 = (int) (i16 * 0.1f);
        if (i17 < 1) {
            i17 = 1;
        }
        if (iB <= i17) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(4);
        }
        a3 a3Var = FinderCreateContactUI.f120842x1;
        finderCreateContactUI.U6();
    }

    @Override // a45.e
    public void z0(String str) {
        String strValueOf = String.valueOf(com.tencent.mm.ui.tools.q3.b(this.f122103e, str));
        TextView textView = this.f122102d;
        textView.setText(strValueOf);
        textView.setVisibility(0);
        textView.setTextColor(this.f122104f.getResources().getColor(R.color.Red_100));
        FinderCreateContactUI finderCreateContactUI = this.f122104f;
        String string = finderCreateContactUI.getString(R.string.er8);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        FinderCreateContactUI.d7(finderCreateContactUI, string, null, null, 6, null);
    }
}
