package com.tencent.mm.plugin.nearby.ui;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f143322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f143323e;

    public j(r3 r3Var, q3 q3Var) {
        this.f143322d = r3Var;
        this.f143323e = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r3 r3Var = this.f143322d;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f143323e.sendEmptyMessage(0);
        }
    }
}
