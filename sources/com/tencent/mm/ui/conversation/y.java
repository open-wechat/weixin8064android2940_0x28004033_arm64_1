package com.tencent.mm.ui.conversation;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.HomeUI;

/* loaded from: classes9.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f195303d;

    /* renamed from: e */
    public final /* synthetic */ int[] f195304e;

    /* renamed from: f */
    public final /* synthetic */ HomeUI.FitSystemWindowLayoutView f195305f;

    /* renamed from: g */
    public final /* synthetic */ ViewGroup f195306g;

    /* renamed from: h */
    public final /* synthetic */ BaseConversationUI f195307h;

    public y(BaseConversationUI baseConversationUI, View view, int[] iArr, HomeUI.FitSystemWindowLayoutView fitSystemWindowLayoutView, ViewGroup viewGroup) {
        this.f195307h = baseConversationUI;
        this.f195303d = view;
        this.f195304e = iArr;
        this.f195305f = fitSystemWindowLayoutView;
        this.f195306g = viewGroup;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f195303d;
        int[] iArr = this.f195304e;
        view.getLocationInWindow(iArr);
        int i16 = iArr[1];
        HomeUI.FitSystemWindowLayoutView fitSystemWindowLayoutView = this.f195305f;
        if (i16 > 0) {
            this.f195307h.M6(fitSystemWindowLayoutView, i16, new Rect(0, i16, 0, 0), this.f195306g);
        } else if (eo.h.c(20)) {
            fitSystemWindowLayoutView.setOnApplyWindowInsetsListener(new x(this));
        }
    }
}
