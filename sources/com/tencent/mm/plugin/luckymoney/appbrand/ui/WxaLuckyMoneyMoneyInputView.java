package com.tencent.mm.plugin.luckymoney.appbrand.ui;

import android.content.Context;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.model.x0;
import com.tencent.mm.plugin.luckymoney.model.z4;
import com.tencent.mm.plugin.luckymoney.ui.a6;
import com.tencent.mm.plugin.luckymoney.ui.nj;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.android.wechat.TenpaySecureEditText;
import ie0.a;
import j13.m;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import n13.i;
import o13.b;

/* loaded from: classes10.dex */
public class WxaLuckyMoneyMoneyInputView extends LinearLayout implements a6 {

    /* renamed from: d, reason: collision with root package name */
    public TenpaySecureEditText f136339d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f136340e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f136341f;

    /* renamed from: g, reason: collision with root package name */
    public View f136342g;

    /* renamed from: h, reason: collision with root package name */
    public nj f136343h;

    /* renamed from: i, reason: collision with root package name */
    public x0 f136344i;

    /* renamed from: m, reason: collision with root package name */
    public double f136345m;

    /* renamed from: n, reason: collision with root package name */
    public double f136346n;

    /* renamed from: o, reason: collision with root package name */
    public i f136347o;

    public WxaLuckyMoneyMoneyInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar = new b(this);
        this.f136344i = m.ma().aa().a();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d_p, (ViewGroup) this, true);
        TenpaySecureEditText tenpaySecureEditText = (TenpaySecureEditText) viewInflate.findViewById(R.id.j1d);
        this.f136339d = tenpaySecureEditText;
        tenpaySecureEditText.addTextChangedListener(bVar);
        this.f136340e = (TextView) viewInflate.findViewById(R.id.j2n);
        this.f136342g = viewInflate.findViewById(R.id.j2l);
        this.f136341f = (TextView) viewInflate.findViewById(R.id.f42152iy3);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void a() {
        this.f136340e.setTextColor(z4.i(getContext()));
        this.f136339d.setTextColor(z4.i(getContext()));
        this.f136341f.setTextColor(z4.i(getContext()));
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void b() {
        this.f136340e.setTextColor(getContext().getResources().getColor(R.color.a0c));
        this.f136339d.setTextColor(getContext().getResources().getColor(R.color.a0c));
        this.f136341f.setTextColor(getContext().getResources().getColor(R.color.a0c));
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int c() {
        if (x8.K0(this.f136339d.getText().toString())) {
            return 0;
        }
        double dF = x8.F(this.f136339d.getText().toString(), -1.0d);
        if (dF < 0.0d) {
            return 3;
        }
        double d16 = this.f136345m;
        if (dF <= d16 || d16 <= 0.0d) {
            return (dF >= this.f136346n || dF <= 0.0d) ? 0 : 2;
        }
        return 1;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public String d(int i16) {
        this.f136344i = m.ma().aa().a();
        if (i16 != 1) {
            if (i16 != 2) {
                return null;
            }
            Context context = getContext();
            Object[] objArr = new Object[2];
            objArr[0] = r1.o(this.f136346n) + "";
            String str = this.f136344i.f136966q;
            boolean z16 = x8.f182599a;
            objArr[1] = str != null ? str : "";
            return context.getString(R.string.gj_, objArr);
        }
        if (this.f136347o == i.RANDOM_LUCK) {
            Context context2 = getContext();
            Object[] objArr2 = new Object[2];
            objArr2[0] = Math.round(this.f136345m) + "";
            String str2 = this.f136344i.f136966q;
            boolean z17 = x8.f182599a;
            objArr2[1] = str2 != null ? str2 : "";
            return context2.getString(R.string.go7, objArr2);
        }
        Context context3 = getContext();
        Object[] objArr3 = new Object[2];
        objArr3[0] = Math.round(this.f136345m) + "";
        String str3 = this.f136344i.f136966q;
        boolean z18 = x8.f182599a;
        objArr3[1] = str3 != null ? str3 : "";
        return context3.getString(R.string.gj8, objArr3);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int e() {
        return c();
    }

    public double getInput() {
        return x8.F(this.f136339d.getText().toString(), 0.0d);
    }

    public int getInputViewId() {
        return getId();
    }

    public void setAmount(String str) {
        this.f136339d.setText(str);
    }

    public void setHint(String str) {
        this.f136339d.setHint(str);
    }

    public void setMaxAmount(double d16) {
        this.f136345m = d16;
    }

    public void setMaxLen(int i16) {
        this.f136339d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i16)});
    }

    public void setMinAmount(double d16) {
        this.f136346n = d16;
    }

    public void setOnInputValidChangerListener(nj njVar) {
        this.f136343h = njVar;
    }

    public void setShowGroupIcon(boolean z16) {
        if (z16) {
            View view = this.f136342g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/WxaLuckyMoneyMoneyInputView", "setShowGroupIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/luckymoney/appbrand/ui/WxaLuckyMoneyMoneyInputView", "setShowGroupIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f136342g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/appbrand/ui/WxaLuckyMoneyMoneyInputView", "setShowGroupIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        a.f(view2, "com/tencent/mm/plugin/luckymoney/appbrand/ui/WxaLuckyMoneyMoneyInputView", "setShowGroupIcon", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void setTitle(String str) {
        this.f136340e.setText(str);
    }

    public void setType(i iVar) {
        this.f136347o = iVar;
    }
}
