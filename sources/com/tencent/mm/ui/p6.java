package com.tencent.mm.ui;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class p6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f196345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f7 f196346e;

    public p6(f7 f7Var, long j16) {
        this.f196346e = f7Var;
        this.f196345d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMFragmentActivity mMFragmentActivity = this.f196346e.f195460a;
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(mMFragmentActivity);
        b4Var.f198353c = mMFragmentActivity.getString(R.string.nbn, Long.valueOf(this.f196345d));
        b4Var.c();
    }
}
