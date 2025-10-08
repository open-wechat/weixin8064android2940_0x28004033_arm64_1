package com.tencent.mm.plugin.luckymoney.appbrand.ui.view;

import a45.f;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.luckymoney.ui.a6;
import com.tencent.mm.plugin.luckymoney.ui.nj;
import com.tencent.mm.ui.widget.MMEditText;
import s13.a;

/* loaded from: classes10.dex */
public class WxaLuckyMoneyTextInputView extends LinearLayout implements a6 {

    /* renamed from: d, reason: collision with root package name */
    public MMEditText f136393d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f136394e;

    /* renamed from: f, reason: collision with root package name */
    public nj f136395f;

    public WxaLuckyMoneyTextInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d_s, (ViewGroup) this, true);
        this.f136393d = (MMEditText) viewInflate.findViewById(R.id.j6x);
        this.f136394e = (TextView) viewInflate.findViewById(R.id.j6z);
        this.f136393d.setOnFocusChangeListener(new a(this));
        f fVarB = f.b(this.f136393d);
        fVarB.f1004f = 0;
        fVarB.f1003e = 24;
        fVarB.f999a = false;
        fVarB.d(null);
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void a() {
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public void b() {
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public String d(int i16) {
        return null;
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.a6
    public int e() {
        return 0;
    }

    public String getInput() {
        return this.f136393d.getText().toString();
    }

    public int getInputViewId() {
        return getId();
    }

    public void setHintText(String str) {
        this.f136393d.setHint(str);
    }

    public void setOnInputValidChangerListener(nj njVar) {
        this.f136395f = njVar;
    }

    public void setTitle(String str) {
        this.f136394e.setText(str);
    }
}
