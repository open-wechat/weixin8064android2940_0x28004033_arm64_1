package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public final class i8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164062d;

    public i8(TextStatusEditActivity textStatusEditActivity) {
        this.f164062d = textStatusEditActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextStatusEditActivity textStatusEditActivity = this.f164062d;
        oj.o0(textStatusEditActivity.Z6().getPaint(), 0.8f);
        textStatusEditActivity.Z6().setHint(R.string.jv_);
    }
}
