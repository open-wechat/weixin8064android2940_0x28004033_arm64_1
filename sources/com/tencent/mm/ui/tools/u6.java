package com.tencent.mm.ui.tools;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes12.dex */
public class u6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f197444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f197445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k7 f197446f;

    public u6(k7 k7Var, FragmentActivity fragmentActivity, boolean z16) {
        this.f197446f = k7Var;
        this.f197444d = fragmentActivity;
        this.f197445e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        FragmentActivity fragmentActivity = this.f197444d;
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f197446f.f197208a, "want to collapse search view, but activity status error", null);
        } else if (this.f197445e) {
            fragmentActivity.supportInvalidateOptionsMenu();
        }
    }
}
