package com.tencent.mm.plugin.offline.ui;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f143918d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f143919e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f143920f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f143921g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ OfflineAlertView f143922h;

    public t(OfflineAlertView offlineAlertView, Runnable runnable, Runnable runnable2, View view, View view2) {
        this.f143922h = offlineAlertView;
        this.f143918d = runnable;
        this.f143919e = runnable2;
        this.f143920f = view;
        this.f143921g = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        OfflineAlertView offlineAlertView = this.f143922h;
        TextView textView = (TextView) offlineAlertView.f143690e.findViewById(R.id.h5h);
        if (textView != null) {
            textView.setOnClickListener(new q(this));
        }
        TextView textView2 = (TextView) offlineAlertView.f143690e.findViewById(R.id.nxl);
        if (textView2 != null) {
            com.tencent.mm.wallet_core.ui.r1.y0(textView2, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.krt), 0, textView2.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new r(this), true), offlineAlertView.f143690e.getContext());
        }
        View view = this.f143920f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineAlertView", "qrCodeView.getHeight%s %s", Integer.valueOf(view.getHeight()), Integer.valueOf(view.getMeasuredHeight()));
        View view2 = this.f143921g;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view2.getLayoutParams();
        if (view2.getMeasuredHeight() > view.getHeight()) {
            layoutParams.height = view2.getMeasuredHeight();
            view2.setLayoutParams(layoutParams);
        } else if (view.getHeight() > 0) {
            layoutParams.height = view.getHeight();
            view2.setLayoutParams(layoutParams);
        }
        offlineAlertView.f143692g = false;
        z zVar = offlineAlertView.f143693h;
        if (zVar != null) {
            ((i1) zVar).a();
        }
    }
}
