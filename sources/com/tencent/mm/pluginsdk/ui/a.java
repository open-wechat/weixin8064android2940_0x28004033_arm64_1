package com.tencent.mm.pluginsdk.ui;

import android.widget.LinearLayout;

/* loaded from: classes4.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f179597d;

    public a(AbstractVideoView abstractVideoView) {
        this.f179597d = abstractVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoView abstractVideoView = this.f179597d;
        LinearLayout linearLayout = abstractVideoView.f179446n;
        if (linearLayout == null || linearLayout.getVisibility() == 8) {
            return;
        }
        abstractVideoView.f179446n.setVisibility(8);
    }
}
