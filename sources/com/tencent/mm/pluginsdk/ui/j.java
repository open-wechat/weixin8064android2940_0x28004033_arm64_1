package com.tencent.mm.pluginsdk.ui;

import android.widget.ProgressBar;

/* loaded from: classes4.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractVideoView f180439d;

    public j(AbstractVideoView abstractVideoView) {
        this.f180439d = abstractVideoView;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractVideoView abstractVideoView = this.f180439d;
        abstractVideoView.M = true;
        ProgressBar progressBar = abstractVideoView.f179445m;
        if (progressBar != null && progressBar.getVisibility() != 0) {
            com.tencent.mm.sdk.platformtools.m2.j(abstractVideoView.f179440e, "%s show loading", abstractVideoView.N());
            abstractVideoView.f179445m.setVisibility(0);
        }
        h1 h1Var = abstractVideoView.f179452t;
        if (h1Var != null) {
            h1Var.H5(abstractVideoView.getSessionId(), abstractVideoView.getMediaId(), Boolean.FALSE);
        }
    }
}
