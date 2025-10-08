package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import android.widget.RelativeLayout;

/* loaded from: classes3.dex */
public class o7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f181370d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p7 f181371e;

    public o7(p7 p7Var, View view) {
        this.f181371e = p7Var;
        this.f181370d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f181370d;
        int height = (view.getResources().getDisplayMetrics().heightPixels - view.getHeight()) >>> 1;
        p7 p7Var = this.f181371e;
        int height2 = (int) ((height / 1.618d) - (p7Var.f181386d.getHeight() >>> 1));
        if (height2 >= 0) {
            if (q7.f181401a < 0) {
                q7.f181401a = com.tencent.mm.sdk.platformtools.j.d(view.getContext(), 20.0f);
            }
            if (p7Var.f181386d.getHeight() + height2 + q7.f181401a > height) {
                height2 -= ((p7Var.f181386d.getHeight() + height2) + q7.f181401a) - height;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) p7Var.f181386d.getLayoutParams();
            if (height2 <= 0 || height2 == layoutParams.bottomMargin) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("VideoSightHelper", "setting tip marginBottom " + height2, null);
            layoutParams.setMargins(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.rightMargin, height2);
            p7Var.f181386d.setLayoutParams(layoutParams);
        }
    }
}
