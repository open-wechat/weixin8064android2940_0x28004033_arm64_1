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

/* loaded from: classes10.dex */
public class LuckyMoneyMoneyInputView extends LinearLayout implements a6 {

    /* renamed from: d, reason: collision with root package name */
    public FixedAlignRightLabelEditText f137451d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f137452e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f137453f;

    /* renamed from: g, reason: collision with root package name */
    public nj f137454g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.plugin.luckymoney.model.x0 f137455h;

    /* renamed from: i, reason: collision with root package name */
    public String f137456i;

    /* renamed from: m, reason: collision with root package name */
    public double f137457m;

    /* renamed from: n, reason: collision with root package name */
    public double f137458n;

    /* renamed from: o, reason: collision with root package name */
    public int f137459o;

    /* renamed from: p, reason: collision with root package name */
    public int f137460p;

    public LuckyMoneyMoneyInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f137459o = 0;
        b6 b6Var = new b6(this);
        this.f137455h = j13.m.ma().aa().a();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bun, (ViewGroup) this, true);
        FixedAlignRightLabelEditText fixedAlignRightLabelEditText = (FixedAlignRightLabelEditText) viewInflate.findViewById(R.id.j1d);
        this.f137451d = fixedAlignRightLabelEditText;
        fixedAlignRightLabelEditText.setTypeface(com.tencent.mm.wallet_core.ui.r1.H(context, 7));
        this.f137451d.addTextChangedListener(b6Var);
        this.f137452e = (TextView) viewInflate.findViewById(R.id.j2n);
        this.f137453f = (ImageView) viewInflate.findViewById(R.id.j2l);
        this.f137452e.setContentDescription(((Object) this.f137452e.getText()) + "0");
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void a() {
        this.f137452e.setTextColor(com.tencent.mm.plugin.luckymoney.model.z4.i(getContext()));
        this.f137451d.setTextColor(com.tencent.mm.plugin.luckymoney.model.z4.i(getContext()));
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void b() {
        this.f137452e.setTextColor(getContext().getResources().getColor(R.color.a0c));
        this.f137451d.setTextColor(getContext().getResources().getColor(R.color.a0c));
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int c() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137451d.getText().toString())) {
            return 0;
        }
        double input = getInput();
        if (input < 0.0d) {
            return 3;
        }
        double d16 = this.f137457m;
        if (input <= d16 || d16 <= 0.0d) {
            return (input >= this.f137458n || input <= 0.0d) ? 0 : 2;
        }
        return 1;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public String d(int i16) {
        int i17 = this.f137459o;
        if (i17 == 1) {
            this.f137455h = j13.m.ma().ga().a();
        } else if (i17 == 2) {
            this.f137455h = j13.m.ma().fa().a();
        } else {
            this.f137455h = j13.m.ma().aa().a();
        }
        if (i16 != 1) {
            if (i16 != 2) {
                if (i16 == 4 || i16 == 3) {
                    return getContext().getString(R.string.f48269gn2, this.f137452e.getText());
                }
                return null;
            }
            com.tencent.mm.plugin.luckymoney.model.x0 x0Var = this.f137455h;
            if (!((x0Var == null || com.tencent.mm.sdk.platformtools.x8.K0(x0Var.f136968s)) ? false : true)) {
                Context context = getContext();
                Object[] objArr = new Object[2];
                objArr[0] = com.tencent.mm.wallet_core.ui.r1.o(this.f137458n) + "";
                String str = this.f137455h.f136966q;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                objArr[1] = str != null ? str : "";
                return context.getString(R.string.gj_, objArr);
            }
            Context context2 = getContext();
            Object[] objArr2 = new Object[3];
            objArr2[0] = this.f137455h.f136968s;
            objArr2[1] = com.tencent.mm.wallet_core.ui.r1.o(this.f137458n) + "";
            String str2 = this.f137455h.f136966q;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            objArr2[2] = str2 != null ? str2 : "";
            return context2.getString(R.string.gja, objArr2);
        }
        if (this.f137460p == 1) {
            Context context3 = getContext();
            Object[] objArr3 = new Object[2];
            objArr3[0] = Math.round(this.f137457m) + "";
            String str3 = this.f137455h.f136966q;
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            objArr3[1] = str3 != null ? str3 : "";
            return context3.getString(R.string.go7, objArr3);
        }
        com.tencent.mm.plugin.luckymoney.model.x0 x0Var2 = this.f137455h;
        if (!((x0Var2 == null || com.tencent.mm.sdk.platformtools.x8.K0(x0Var2.f136968s)) ? false : true)) {
            Context context4 = getContext();
            Object[] objArr4 = new Object[2];
            objArr4[0] = Math.round(this.f137457m) + "";
            String str4 = this.f137455h.f136966q;
            boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            objArr4[1] = str4 != null ? str4 : "";
            return context4.getString(R.string.gj8, objArr4);
        }
        Context context5 = getContext();
        Object[] objArr5 = new Object[3];
        objArr5[0] = this.f137455h.f136968s;
        objArr5[1] = Math.round(this.f137457m) + "";
        String str5 = this.f137455h.f136966q;
        boolean z26 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        objArr5[2] = str5 != null ? str5 : "";
        return context5.getString(R.string.gj9, objArr5);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int e() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f137451d.getText().toString())) {
            return 4;
        }
        double dF = com.tencent.mm.sdk.platformtools.x8.F(this.f137451d.getText().toString(), -1.0d);
        if (dF <= 0.0d) {
            return 3;
        }
        double d16 = this.f137457m;
        if (dF <= d16 || d16 <= 0.0d) {
            return (dF >= this.f137458n || dF <= 0.0d) ? 0 : 2;
        }
        return 1;
    }

    public EditText getEditText() {
        return this.f137451d;
    }

    public double getInput() {
        return com.tencent.mm.sdk.platformtools.x8.F(this.f137451d.getText().toString(), 0.0d);
    }

    public int getInputViewId() {
        return getId();
    }

    public void setAmount(String str) {
        this.f137451d.setText(str);
        this.f137451d.setSelection(str.length());
    }

    public void setCurrencyUnitPrefix(String str) {
        this.f137456i = str;
        this.f137451d.setFixedLabelText(str);
    }

    public void setGroupIconIv(int i16) {
        this.f137453f.setImageResource(i16);
    }

    public void setHint(String str) {
        this.f137451d.setHint(str);
    }

    public void setMaxAmount(double d16) {
        this.f137457m = d16;
    }

    public void setMaxLen(int i16) {
        this.f137451d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i16)});
    }

    public void setMinAmount(double d16) {
        this.f137458n = d16;
    }

    public void setOnInputValidChangerListener(nj njVar) {
        this.f137454g = njVar;
    }

    public void setRtxLuckyMoney(int i16) {
        this.f137459o = i16;
    }

    public void setShowGroupIcon(boolean z16) {
        if (z16) {
            this.f137453f.setVisibility(0);
        } else {
            this.f137453f.setVisibility(8);
        }
    }

    public void setTitle(String str) {
        this.f137452e.setText(str);
    }

    public void setType(int i16) {
        this.f137460p = i16;
    }
}
