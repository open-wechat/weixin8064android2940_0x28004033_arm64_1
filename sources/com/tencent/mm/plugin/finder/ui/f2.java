package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.view.CollapsibleTextView;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;

/* loaded from: classes7.dex */
public final class f2 implements com.tencent.mm.ui.base.preference.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CheckBoxPreference f121441a;

    public f2(CheckBoxPreference checkBoxPreference) {
        this.f121441a = checkBoxPreference;
    }

    @Override // com.tencent.mm.ui.base.preference.d
    public final void a(View view) {
        com.tencent.mm.plugin.finder.view.w wVar = CollapsibleTextView.f123041x;
        TextView textView = this.f121441a.T;
        kotlin.jvm.internal.o.f(textView, "getSummaryTextView(...)");
        wVar.a(textView);
    }
}
