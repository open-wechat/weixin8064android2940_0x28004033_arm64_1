package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f143832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f143833e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ OfflineAlertView f143834f;

    public i(OfflineAlertView offlineAlertView, View view, View view2) {
        this.f143834f = offlineAlertView;
        this.f143832d = view;
        this.f143833e = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f143832d;
        Integer numValueOf = Integer.valueOf(view.getHeight());
        View view2 = this.f143833e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineAlertView", "showEmptyCodeAlert: qrCodeView.getHeight%s %s", numValueOf, Integer.valueOf(view2.getMeasuredHeight()));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
        if (view2.getMeasuredHeight() > view.getHeight()) {
            layoutParams.height = view2.getMeasuredHeight();
            view2.setLayoutParams(layoutParams);
        } else if (view.getHeight() > 0) {
            layoutParams.height = view.getHeight();
            view2.setLayoutParams(layoutParams);
        }
        z zVar = this.f143834f.f143693h;
        if (zVar != null) {
            ((i1) zVar).a();
        }
    }
}
