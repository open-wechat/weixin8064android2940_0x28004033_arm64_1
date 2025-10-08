package com.tencent.mm.plugin.backup.bakoldlogic.bakoldpcui;

import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f87117d;

    public s(t tVar) {
        this.f87117d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f87117d;
        tVar.f87118d.showOptionMenu(false);
        ProgressBar progressBar = tVar.f87118d.f87070h;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        BakOperatingUI bakOperatingUI = tVar.f87118d;
        TextView textView = bakOperatingUI.f87072m;
        if (textView != null) {
            textView.setText(bakOperatingUI.getString(R.string.ad8));
        }
        BakOperatingUI bakOperatingUI2 = tVar.f87118d;
        TextView textView2 = bakOperatingUI2.f87073n;
        if (textView2 != null) {
            textView2.setText(bakOperatingUI2.getString(R.string.ad7));
        }
        TextView textView3 = tVar.f87118d.f87071i;
        if (textView3 != null) {
            textView3.setText(tVar.f87118d.getString(R.string.acy) + "0%");
        }
    }
}
