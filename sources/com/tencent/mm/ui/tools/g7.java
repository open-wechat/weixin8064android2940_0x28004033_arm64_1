package com.tencent.mm.ui.tools;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes12.dex */
public class g7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f197138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f197139e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k7 f197140f;

    public g7(k7 k7Var, FragmentActivity fragmentActivity, boolean z16) {
        this.f197140f = k7Var;
        this.f197138d = fragmentActivity;
        this.f197139e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        FragmentActivity fragmentActivity = this.f197138d;
        if (fragmentActivity == null || fragmentActivity.isFinishing()) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f197140f.f197208a, "want to expand search view, but activity status error", null);
        } else if (this.f197139e) {
            fragmentActivity.supportInvalidateOptionsMenu();
        }
    }
}
