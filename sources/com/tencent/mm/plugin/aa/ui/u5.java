package com.tencent.mm.plugin.aa.ui;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes10.dex */
public class u5 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f68616d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SpannableStringBuilder f68617e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SpannableStringBuilder f68618f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(PaylistAAUI paylistAAUI, TextView textView, SpannableStringBuilder spannableStringBuilder, SpannableStringBuilder spannableStringBuilder2) {
        super(false);
        this.f68616d = textView;
        this.f68617e = spannableStringBuilder;
        this.f68618f = spannableStringBuilder2;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        boolean zIsSelected = view.isSelected();
        TextView textView = this.f68616d;
        if (zIsSelected) {
            textView.setText(this.f68617e);
            textView.setSelected(false);
        } else {
            textView.setText(this.f68618f);
            textView.setSelected(true);
        }
    }
}
