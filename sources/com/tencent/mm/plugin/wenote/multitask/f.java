package com.tencent.mm.plugin.wenote.multitask;

import android.app.Activity;

/* loaded from: classes6.dex */
public final class f extends s83.i {

    /* renamed from: q, reason: collision with root package name */
    public Activity f177938q;

    public f(Activity activity) {
        super(activity);
        this.f177938q = activity;
    }

    @Override // s83.i, s83.c
    public Activity getActivity() {
        return this.f177938q;
    }

    @Override // s83.i
    public boolean p() {
        return this.f353844p;
    }

    @Override // s83.i
    public boolean q() {
        return false;
    }

    @Override // s83.i
    public void r(Activity activity) {
        this.f177938q = activity;
    }
}
