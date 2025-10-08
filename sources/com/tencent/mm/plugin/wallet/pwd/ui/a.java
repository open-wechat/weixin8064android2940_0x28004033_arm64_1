package com.tencent.mm.plugin.wallet.pwd.ui;

import android.R;
import android.view.View;
import android.widget.RelativeLayout;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f168954d;

    /* renamed from: e */
    public final /* synthetic */ RadioBelowSummarytAndIconPreference f168955e;

    public a(RadioBelowSummarytAndIconPreference radioBelowSummarytAndIconPreference, View view) {
        this.f168955e = radioBelowSummarytAndIconPreference;
        this.f168954d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        RadioBelowSummarytAndIconPreference radioBelowSummarytAndIconPreference = this.f168955e;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) radioBelowSummarytAndIconPreference.N.getLayoutParams();
        layoutParams.leftMargin = this.f168954d.findViewById(R.id.summary).getWidth();
        radioBelowSummarytAndIconPreference.N.setLayoutParams(layoutParams);
    }
}
