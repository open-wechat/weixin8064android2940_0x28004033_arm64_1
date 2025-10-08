package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BakOperatingUI f87116e;

    public r(BakOperatingUI bakOperatingUI, int i16) {
        this.f87116e = bakOperatingUI;
        this.f87115d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        BakOperatingUI bakOperatingUI = this.f87116e;
        ProgressBar progressBar = bakOperatingUI.f87070h;
        int i16 = this.f87115d;
        if (progressBar != null) {
            progressBar.setProgress(i16);
        }
        TextView textView = bakOperatingUI.f87071i;
        if (textView == null || bakOperatingUI.f87072m == null) {
            return;
        }
        textView.setText(bakOperatingUI.getString(R.string.acy) + i16 + "%");
        bakOperatingUI.f87072m.setText(bakOperatingUI.getString(R.string.ad8));
    }
}
