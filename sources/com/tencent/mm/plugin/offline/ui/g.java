package com.tencent.mm.plugin.offline.ui;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.CheckBox;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class g extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBox f143817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f143818e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f143819f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Button f143820g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ OfflineAlertView f143821h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(OfflineAlertView offlineAlertView, CheckBox checkBox, View.OnClickListener onClickListener, ViewGroup viewGroup, Button button) {
        super(false);
        this.f143821h = offlineAlertView;
        this.f143817d = checkBox;
        this.f143818e = onClickListener;
        this.f143819f = viewGroup;
        this.f143820g = button;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) throws Resources.NotFoundException {
        if (this.f143817d.isChecked()) {
            this.f143818e.onClick(view);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22805, 2);
            return;
        }
        OfflineAlertView offlineAlertView = this.f143821h;
        int dimensionPixelOffset = offlineAlertView.getResources().getDimensionPixelOffset(R.dimen.f36550dv);
        float f16 = -dimensionPixelOffset;
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f143819f, "translationX", 0.0f, f16, dimensionPixelOffset, f16, 0.0f).setDuration(300L);
        duration.setInterpolator(new LinearInterpolator());
        duration.start();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22805, 1);
        this.f143820g.announceForAccessibility(offlineAlertView.getContext().getString(R.string.kke));
    }
}
