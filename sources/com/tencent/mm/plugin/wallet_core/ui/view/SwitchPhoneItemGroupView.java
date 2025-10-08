package com.tencent.mm.plugin.wallet_core.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import xf4.r;
import xf4.s;

/* loaded from: classes10.dex */
public class SwitchPhoneItemGroupView extends LinearLayout {

    /* renamed from: d */
    public final List f170661d;

    /* renamed from: e */
    public s f170662e;

    /* renamed from: f */
    public final View.OnClickListener f170663f;

    public SwitchPhoneItemGroupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f170661d = new ArrayList();
        this.f170663f = new r(this);
    }

    public void a(SwitchPhoneItemView switchPhoneItemView, int i16) {
        addView(switchPhoneItemView, i16);
        this.f170661d.add(switchPhoneItemView);
        switchPhoneItemView.setOnClickListener(this.f170663f);
    }

    public void setOnItemSelectListener(s sVar) {
        this.f170662e = sVar;
    }

    public SwitchPhoneItemGroupView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f170661d = new ArrayList();
        this.f170663f = new r(this);
    }
}
