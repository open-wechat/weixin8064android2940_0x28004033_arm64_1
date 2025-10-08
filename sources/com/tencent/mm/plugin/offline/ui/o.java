package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f143884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f143885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ OfflineAlertView f143886f;

    public o(OfflineAlertView offlineAlertView, View view, View view2) {
        this.f143886f = offlineAlertView;
        this.f143884d = view;
        this.f143885e = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f143884d;
        Integer numValueOf = Integer.valueOf(view.getHeight());
        View view2 = this.f143885e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineAlertView", "qrCodeView.getHeight%s %s", numValueOf, Integer.valueOf(view2.getMeasuredHeight()));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
        if (view2.getMeasuredHeight() > view.getHeight()) {
            layoutParams.height = view2.getMeasuredHeight();
            view2.setLayoutParams(layoutParams);
        } else if (view.getHeight() > 0) {
            layoutParams.height = view.getHeight();
            view2.setLayoutParams(layoutParams);
        }
        z zVar = this.f143886f.f143693h;
        if (zVar != null) {
            ((i1) zVar).a();
        }
    }
}
