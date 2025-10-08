package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class r4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f84752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v4 f84753e;

    public r4(v4 v4Var, int i16) {
        this.f84753e = v4Var;
        this.f84752d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        StringBuilder sb6 = new StringBuilder("onDataTransferState  state=");
        int i16 = this.f84752d;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandGameUILoadingSplash", sb6.toString(), null);
        if (i16 == 3) {
            v4 v4Var = this.f84753e;
            if (!v4Var.L) {
                v4Var.M = this;
            } else {
                v4Var.K.setVisibility(0);
                v4Var.K.setText(R.string.a0d);
            }
        }
    }
}
