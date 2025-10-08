package com.tencent.mm.pluginsdk.ui;

import android.widget.LinearLayout;

/* loaded from: classes4.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f180475d;

    public l(AbstractVideoView abstractVideoView) {
        this.f180475d = abstractVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoView abstractVideoView = this.f180475d;
        LinearLayout linearLayout = abstractVideoView.f179446n;
        if (linearLayout == null || linearLayout.getVisibility() == 0) {
            return;
        }
        abstractVideoView.f179446n.setVisibility(0);
    }
}
