package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class i2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ k2 f110691d;

    public i2(k2 k2Var) {
        this.f110691d = k2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        k2 k2Var = this.f110691d;
        int i16 = k2Var.f110722e - 1;
        k2Var.f110722e = i16;
        Button button = k2Var.f110726i;
        if (button != null) {
            button.setText(i16 <= 0 ? k2Var.getResources().getString(R.string.e5q) : k2Var.getResources().getString(R.string.e5p, Integer.valueOf(k2Var.f110722e)));
        }
        if (k2Var.f110722e > 0) {
            return true;
        }
        Button button2 = k2Var.f110726i;
        if (button2 == null) {
            return false;
        }
        button2.setEnabled(true);
        return false;
    }
}
