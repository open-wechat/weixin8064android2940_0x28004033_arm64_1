package com.tencent.mm.plugin.offline.ui;

import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f143948d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f143949e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f143950f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ OfflineAlertView f143951g;

    public x(OfflineAlertView offlineAlertView, TextView textView, ImageView imageView, ImageView imageView2) {
        this.f143951g = offlineAlertView;
        this.f143948d = textView;
        this.f143949e = imageView;
        this.f143950f = imageView2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f143948d.getLineCount() > 1) {
            OfflineAlertView offlineAlertView = this.f143951g;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(is4.a.h(offlineAlertView.getContext(), R.dimen.f36506cn), is4.a.h(offlineAlertView.getContext(), R.dimen.f36506cn));
            int iB = is4.a.b(offlineAlertView.getContext(), 2);
            layoutParams.gravity = 48;
            layoutParams.topMargin = iB;
            this.f143949e.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(is4.a.h(offlineAlertView.getContext(), R.dimen.f36550dv), is4.a.h(offlineAlertView.getContext(), R.dimen.f36506cn));
            layoutParams2.gravity = 48;
            layoutParams2.topMargin = iB;
            this.f143950f.setLayoutParams(layoutParams2);
        }
    }
}
