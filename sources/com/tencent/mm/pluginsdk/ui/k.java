package com.tencent.mm.pluginsdk.ui;

import android.widget.ProgressBar;

/* loaded from: classes4.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f180444d;

    public k(AbstractVideoView abstractVideoView) {
        this.f180444d = abstractVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoView abstractVideoView = this.f180444d;
        if (abstractVideoView.M) {
            abstractVideoView.M = false;
            h1 h1Var = abstractVideoView.f179452t;
            if (h1Var != null) {
                h1Var.g2(abstractVideoView.getSessionId(), abstractVideoView.getMediaId(), true);
            }
            ProgressBar progressBar = abstractVideoView.f179445m;
            if (progressBar == null || progressBar.getVisibility() == 8) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(abstractVideoView.f179440e, "%s hide loading", abstractVideoView.N());
            abstractVideoView.f179445m.setVisibility(8);
        }
    }
}
