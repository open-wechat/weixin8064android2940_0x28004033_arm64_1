package com.tencent.mm.plugin.profile.logic;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.KeyValuePreference;
import com.tencent.mm.ui.lk;
import mx0.e0;
import vu0.a;

/* loaded from: classes7.dex */
public class OpenIMPreference extends KeyValuePreference {

    /* renamed from: l1, reason: collision with root package name */
    public final String f144843l1;

    /* renamed from: p1, reason: collision with root package name */
    public e0 f144844p1;

    /* renamed from: q1, reason: collision with root package name */
    public boolean f144845q1;

    public OpenIMPreference(Context context) {
        super(context);
        this.f144843l1 = "MicroMsg.OpenIMPreference";
        this.f144844p1 = null;
        this.f144845q1 = false;
    }

    @Override // com.tencent.mm.ui.base.preference.KeyValuePreference, com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        e0 e0Var = this.f144844p1;
        if (e0Var == null) {
            m2.s(this.f144843l1, "onBindView detail null", null);
            return;
        }
        TextView textView = this.K;
        if (textView != null) {
            int i16 = e0Var.f307432d;
            if (i16 == 2 || i16 == 3) {
                textView.setTextColor(a3.f181964e.getColorStateList(R.color.a0x));
            }
        }
        if (this.X == null || TextUtils.isEmpty(this.f144844p1.f307429a)) {
            return;
        }
        this.X.setVisibility(0);
        a.b().g(this.f144844p1.f307429a, this.X);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.X.getLayoutParams();
        int i17 = this.f144844p1.f307434f;
        layoutParams.width = i17 > 0 ? lk.a(this.f186180d, i17) : lk.a(this.f186180d, 16);
        int i18 = this.f144844p1.f307435g;
        layoutParams.height = i18 > 0 ? lk.a(this.f186180d, i18) : lk.a(this.f186180d, 16);
        this.X.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.ui.base.preference.KeyValuePreference, com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        this.P = true;
        if (!this.f144845q1) {
            return super.G(viewGroup);
        }
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.bzl, viewGroup2);
        return viewG;
    }

    public OpenIMPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f144843l1 = "MicroMsg.OpenIMPreference";
        this.f144844p1 = null;
        this.f144845q1 = false;
    }

    public OpenIMPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f144843l1 = "MicroMsg.OpenIMPreference";
        this.f144844p1 = null;
        this.f144845q1 = false;
    }
}
