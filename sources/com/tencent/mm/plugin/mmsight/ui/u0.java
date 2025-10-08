package com.tencent.mm.plugin.mmsight.ui;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMSightTopCountdownCoverView f140632d;

    public u0(MMSightTopCountdownCoverView mMSightTopCountdownCoverView) {
        this.f140632d = mMSightTopCountdownCoverView;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMSightTopCountdownCoverView mMSightTopCountdownCoverView = this.f140632d;
        mMSightTopCountdownCoverView.f140417g.setText(String.format(Locale.US, "%02d:%02d", Long.valueOf(((mMSightTopCountdownCoverView.f140420m - 400) - mMSightTopCountdownCoverView.f140419i) / TimeUnit.MINUTES.toMillis(1L)), Long.valueOf(Math.max(Math.round((r1 % r3.toMillis(1L)) / TimeUnit.SECONDS.toMillis(1L)), 0L))));
        mMSightTopCountdownCoverView.f140414d.postDelayed(this, 1000L);
        mMSightTopCountdownCoverView.f140419i += 1000;
    }
}
