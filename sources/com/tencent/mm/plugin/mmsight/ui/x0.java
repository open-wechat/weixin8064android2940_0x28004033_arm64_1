package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes13.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f140645d;

    public x0(z0 z0Var) {
        this.f140645d = z0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z0 z0Var = this.f140645d;
        a2 a2Var = z0Var.f140656a.f140575d;
        MMActivity mMActivity = a2Var.f140477j;
        a2Var.f140482o = tw4.e1.P(mMActivity, null, mMActivity.getString(R.string.gw_), true, false, null);
        z0Var.f140656a.f140575d.f140475h.pause();
        a2.b(z0Var.f140656a.f140575d, null);
    }
}
