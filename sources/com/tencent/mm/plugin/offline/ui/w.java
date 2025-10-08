package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes3.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f143940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f143941e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ OfflineAlertView f143942f;

    public w(OfflineAlertView offlineAlertView, View view, View view2) {
        this.f143942f = offlineAlertView;
        this.f143940d = view;
        this.f143941e = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f143940d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineAlertView", "showFirstPostTip: qrCodeView.getHeight %s %s", Integer.valueOf(view.getHeight()), Integer.valueOf(view.getMeasuredHeight()));
        View view2 = this.f143941e;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
        int height = view.getHeight();
        OfflineAlertView offlineAlertView = this.f143942f;
        if (height > 0) {
            if (view2.getHeight() > view.getHeight()) {
                offlineAlertView.requestLayout();
            } else {
                layoutParams.height = view.getHeight();
                view2.setLayoutParams(layoutParams);
            }
        }
        z zVar = offlineAlertView.f143693h;
        if (zVar != null) {
            ((i1) zVar).a();
        }
    }
}
