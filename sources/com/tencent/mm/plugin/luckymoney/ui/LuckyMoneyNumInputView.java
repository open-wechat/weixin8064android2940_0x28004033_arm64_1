package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes10.dex */
public class LuckyMoneyNumInputView extends LinearLayout implements a6 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f137834d;

    /* renamed from: e, reason: collision with root package name */
    public TenpaySecureEditText f137835e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f137836f;

    /* renamed from: g, reason: collision with root package name */
    public nj f137837g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.plugin.luckymoney.model.x0 f137838h;

    /* renamed from: i, reason: collision with root package name */
    public int f137839i;

    /* renamed from: m, reason: collision with root package name */
    public int f137840m;

    /* renamed from: n, reason: collision with root package name */
    public int f137841n;

    /* renamed from: o, reason: collision with root package name */
    public int f137842o;

    /* renamed from: p, reason: collision with root package name */
    public int f137843p;

    public LuckyMoneyNumInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f137839i = 1;
        this.f137840m = Integer.MAX_VALUE;
        this.f137841n = 1;
        this.f137842o = 0;
        this.f137843p = 0;
        mj mjVar = new mj(this);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.buw, (ViewGroup) this, true);
        this.f137834d = (TextView) viewInflate.findViewById(R.id.f42192j51);
        this.f137835e = (TenpaySecureEditText) viewInflate.findViewById(R.id.j1d);
        this.f137836f = (TextView) viewInflate.findViewById(R.id.f42193j52);
        this.f137835e.setText(this.f137839i + "");
        ((ImageView) viewInflate.findViewById(R.id.j2o)).setVisibility(0);
        this.f137835e.addTextChangedListener(mjVar);
        this.f137834d.setContentDescription(((Object) this.f137834d.getText()) + "0" + ((Object) this.f137836f.getText()));
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void a() {
        this.f137834d.setTextColor(com.tencent.mm.plugin.luckymoney.model.z4.i(getContext()));
        this.f137835e.setTextColor(com.tencent.mm.plugin.luckymoney.model.z4.i(getContext()));
        this.f137836f.setTextColor(com.tencent.mm.plugin.luckymoney.model.z4.i(getContext()));
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void b() {
        this.f137834d.setTextColor(getContext().getResources().getColor(R.color.a0c));
        this.f137835e.setTextColor(getContext().getResources().getColor(R.color.a0c));
        this.f137836f.setTextColor(getContext().getResources().getColor(R.color.a0c));
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int c() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137835e.getText().toString())) {
            return 0;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O(this.f137835e.getText().toString(), -1);
        if (iO < 0) {
            return 3;
        }
        int i16 = this.f137843p;
        if (iO > i16 && i16 > 0) {
            return 5;
        }
        int i17 = this.f137840m;
        if (iO > i17 && i17 > 0) {
            return 1;
        }
        int i18 = this.f137841n;
        return (iO >= i18 || i18 <= 0) ? 0 : 2;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public String d(int i16) {
        int i17 = this.f137842o;
        if (i17 == 1) {
            this.f137838h = j13.m.ma().ga().a();
        } else if (i17 == 2) {
            this.f137838h = j13.m.ma().fa().a();
        } else {
            this.f137838h = j13.m.ma().aa().a();
        }
        if (i16 == 1) {
            com.tencent.mm.plugin.luckymoney.model.x0 x0Var = this.f137838h;
            return (x0Var == null || com.tencent.mm.sdk.platformtools.x8.K0(x0Var.f136968s)) ? false : true ? getContext().getString(R.string.gmg, Integer.valueOf(this.f137840m), this.f137838h.f136968s) : getContext().getString(R.string.gmf, Integer.valueOf(this.f137840m));
        }
        if (i16 == 2) {
            com.tencent.mm.plugin.luckymoney.model.x0 x0Var2 = this.f137838h;
            return (x0Var2 == null || com.tencent.mm.sdk.platformtools.x8.K0(x0Var2.f136968s)) ? false : true ? getContext().getString(R.string.gme, Integer.valueOf(this.f137841n), this.f137838h.f136968s) : getContext().getString(R.string.gmd);
        }
        if (i16 == 4 || i16 == 3) {
            return getContext().getString(R.string.f48269gn2, this.f137834d.getText());
        }
        if (i16 != 5) {
            return null;
        }
        com.tencent.mm.plugin.luckymoney.model.x0 x0Var3 = this.f137838h;
        return (x0Var3 == null || com.tencent.mm.sdk.platformtools.x8.K0(x0Var3.f136968s)) ? false : true ? getContext().getString(R.string.gma, this.f137838h.f136968s) : getContext().getString(R.string.gm_);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int e() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137835e.getText().toString())) {
            return 4;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O(this.f137835e.getText().toString(), -1);
        if (iO <= 0) {
            return 3;
        }
        int i16 = this.f137840m;
        if (iO > i16 && i16 > 0) {
            return 1;
        }
        int i17 = this.f137843p;
        if (iO > i17 && i17 > 0) {
            return 5;
        }
        int i18 = this.f137841n;
        return (iO >= i18 || i18 <= 0) ? 0 : 2;
    }

    public EditText getEditText() {
        return this.f137835e;
    }

    public int getInput() {
        try {
            return Integer.parseInt(this.f137835e.getText().toString(), 10);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public int getInputViewId() {
        return getId();
    }

    public void setGroupChatNumber(int i16) {
        this.f137843p = i16;
    }

    public void setHint(String str) {
        this.f137835e.setHint(str);
    }

    public void setMaxNum(int i16) {
        this.f137840m = i16;
        int i17 = 0;
        while (i16 > 0) {
            i17++;
            i16 /= 10;
        }
        if (i17 <= 3) {
            i17 = 3;
        }
        this.f137835e.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i17)});
    }

    public void setMinNum(int i16) {
        this.f137841n = i16;
    }

    public void setNum(String str) {
        this.f137835e.setText(str);
        TenpaySecureEditText tenpaySecureEditText = this.f137835e;
        tenpaySecureEditText.setSelection(tenpaySecureEditText.getText().length());
        this.f137839i = com.tencent.mm.sdk.platformtools.x8.O(str, 0);
    }

    public void setOnInputValidChangerListener(nj njVar) {
        this.f137837g = njVar;
    }

    public void setRtxLuckyMoney(int i16) {
        this.f137842o = i16;
    }
}
