package com.tencent.mm.plugin.aa.ui;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public class f5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f68448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f68449e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68450f;

    public f5(LaunchAAUI launchAAUI, View view, View view2) {
        this.f68450f = launchAAUI;
        this.f68448d = view;
        this.f68449e = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LaunchAAUI launchAAUI = this.f68450f;
        int iB = is4.a.b(launchAAUI.getContext(), 48);
        int iB2 = is4.a.b(launchAAUI.getContext(), 64);
        int iB3 = is4.a.b(launchAAUI.getContext(), 96);
        int i16 = LaunchAAUI.K1;
        int i17 = nk.b(launchAAUI.getContext()).y;
        int[] iArr = new int[2];
        View view = this.f68448d;
        view.getLocationOnScreen(iArr);
        boolean z16 = iArr[1] + view.getHeight() > (i17 * 2) / 3;
        View view2 = this.f68449e;
        if (z16) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view2.getLayoutParams();
            layoutParams.removeRule(12);
            layoutParams.addRule(3, R.id.ofz);
            layoutParams.topMargin = iB;
            view2.setLayoutParams(layoutParams);
            return;
        }
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view2.getLayoutParams();
        layoutParams2.removeRule(3);
        layoutParams2.addRule(12);
        layoutParams2.bottomMargin = iB3;
        view2.setLayoutParams(layoutParams2);
        int[] iArr2 = new int[2];
        view2.getLocationOnScreen(iArr2);
        int i18 = iArr2[1];
        int[] iArr3 = new int[2];
        view.getLocationOnScreen(iArr3);
        if (i18 - (iArr3[1] + view.getHeight()) >= iB) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) view2.getLayoutParams();
        layoutParams2.removeRule(3);
        layoutParams3.addRule(12);
        layoutParams3.bottomMargin = iB2;
        view2.setLayoutParams(layoutParams3);
        int[] iArr4 = new int[2];
        view2.getLocationOnScreen(iArr4);
        int i19 = iArr4[1];
        int[] iArr5 = new int[2];
        view.getLocationOnScreen(iArr5);
        if (i19 - (iArr5[1] + view.getHeight()) >= iB) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) view2.getLayoutParams();
        layoutParams4.removeRule(12);
        layoutParams4.addRule(3, R.id.ofz);
        layoutParams4.topMargin = iB;
        view2.setLayoutParams(layoutParams4);
    }
}
