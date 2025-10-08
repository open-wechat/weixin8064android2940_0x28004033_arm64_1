package com.tencent.mm.plugin.teenmode.ui;

import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.InputPanelLinearLayout;

/* loaded from: classes.dex */
public final class v5 implements y45.v {

    /* renamed from: d */
    public final /* synthetic */ Button f163260d;

    /* renamed from: e */
    public final /* synthetic */ TeenModeGuardianInfoUI f163261e;

    /* renamed from: f */
    public final /* synthetic */ InputPanelLinearLayout f163262f;

    /* renamed from: g */
    public final /* synthetic */ ScrollView f163263g;

    public v5(Button button, TeenModeGuardianInfoUI teenModeGuardianInfoUI, InputPanelLinearLayout inputPanelLinearLayout, ScrollView scrollView) {
        this.f163260d = button;
        this.f163261e = teenModeGuardianInfoUI;
        this.f163262f = inputPanelLinearLayout;
        this.f163263g = scrollView;
    }

    @Override // y45.v
    public final void C2(boolean z16, int i16) {
        Button button = this.f163260d;
        ViewGroup.LayoutParams layoutParams = button.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        ScrollView scrollView = this.f163263g;
        TeenModeGuardianInfoUI teenModeGuardianInfoUI = this.f163261e;
        InputPanelLinearLayout inputPanelLinearLayout = this.f163262f;
        if (!z16) {
            layoutParams2.bottomMargin = teenModeGuardianInfoUI.getResources().getDimensionPixelSize(R.dimen.bu);
            layoutParams2.topMargin = 0;
            button.setLayoutParams(layoutParams2);
            inputPanelLinearLayout.setPadding(inputPanelLinearLayout.getPaddingLeft(), inputPanelLinearLayout.getPaddingTop(), inputPanelLinearLayout.getPaddingRight(), 0);
            scrollView.scrollBy(0, 0);
            return;
        }
        layoutParams2.bottomMargin = teenModeGuardianInfoUI.getResources().getDimensionPixelSize(R.dimen.dn);
        layoutParams2.topMargin = teenModeGuardianInfoUI.getResources().getDimensionPixelSize(R.dimen.db);
        button.setLayoutParams(layoutParams2);
        inputPanelLinearLayout.setPadding(inputPanelLinearLayout.getPaddingLeft(), inputPanelLinearLayout.getPaddingTop(), inputPanelLinearLayout.getPaddingRight(), i16);
        int height = scrollView.getHeight();
        inputPanelLinearLayout.requestLayout();
        inputPanelLinearLayout.post(new u5(inputPanelLinearLayout, height, scrollView));
    }
}
