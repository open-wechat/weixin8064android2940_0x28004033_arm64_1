package com.tencent.mm.ui;

import android.graphics.Rect;
import android.view.ViewGroup;
import com.tencent.mm.ui.HomeUI;

/* loaded from: classes9.dex */
public class lf implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int[] f195925d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HomeUI.FitSystemWindowLayoutView f195926e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f195927f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ NewChattingTabUI f195928g;

    public lf(NewChattingTabUI newChattingTabUI, int[] iArr, HomeUI.FitSystemWindowLayoutView fitSystemWindowLayoutView, ViewGroup viewGroup) {
        this.f195928g = newChattingTabUI;
        this.f195925d = iArr;
        this.f195926e = fitSystemWindowLayoutView;
        this.f195927f = viewGroup;
    }

    @Override // java.lang.Runnable
    public void run() {
        NewChattingTabUI newChattingTabUI = this.f195928g;
        newChattingTabUI.f185436a.getSupportActionBar().j().getLocationInWindow(this.f195925d);
        int iJ = newChattingTabUI.j();
        HomeUI.FitSystemWindowLayoutView fitSystemWindowLayoutView = this.f195926e;
        if (iJ > 0) {
            ((HomeUI) newChattingTabUI.f185437b).t(fitSystemWindowLayoutView, iJ, new Rect(0, iJ, 0, 0), this.f195927f);
        } else if (eo.h.c(20)) {
            fitSystemWindowLayoutView.setOnApplyWindowInsetsListener(new kf(this));
        }
    }
}
