package com.tencent.mm.plugin.finder.feed.ui;

import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public final class mc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveSelectRoomForLuckMoneyUI f104535d;

    public mc(FinderLiveSelectRoomForLuckMoneyUI finderLiveSelectRoomForLuckMoneyUI) {
        this.f104535d = finderLiveSelectRoomForLuckMoneyUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Button button;
        FinderLiveSelectRoomForLuckMoneyUI finderLiveSelectRoomForLuckMoneyUI = this.f104535d;
        com.tencent.mm.ui.wa waVarF = ((MMActivity) finderLiveSelectRoomForLuckMoneyUI).mController.F(1);
        if (waVarF != null) {
            View view = waVarF.f197818k;
            if (view == null && (view = waVarF.f197817j) == null) {
                view = null;
            }
            if (view == null || (button = (Button) view.findViewById(R.id.f39222fp)) == null) {
                return;
            }
            AppCompatActivity context = finderLiveSelectRoomForLuckMoneyUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Object systemService = context.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            button.setTextSize(1, (displayMetrics.density * 16.0f) / context.getResources().getDisplayMetrics().density);
        }
    }
}
