package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f87113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BakOperatingUI f87114e;

    public q(BakOperatingUI bakOperatingUI, int i16) {
        this.f87114e = bakOperatingUI;
        this.f87113d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        BakOperatingUI bakOperatingUI = this.f87114e;
        ProgressBar progressBar = bakOperatingUI.f87070h;
        int i18 = this.f87113d;
        if (progressBar != null) {
            progressBar.setProgress(i18);
        }
        TextView textView = bakOperatingUI.f87071i;
        if (textView != null) {
            if (6 == bakOperatingUI.f87068f) {
                i16 = R.string.f46675ad0;
                i17 = R.string.ada;
            } else {
                i16 = R.string.acu;
                i17 = R.string.f46679ad4;
            }
            textView.setText(bakOperatingUI.getString(i16) + i18 + "%");
            bakOperatingUI.f87072m.setText(bakOperatingUI.getString(i17));
        }
    }
}
