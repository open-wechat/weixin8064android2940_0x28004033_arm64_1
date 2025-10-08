package com.tencent.mm.ui.contact;

import android.app.Activity;

/* loaded from: classes7.dex */
public class va implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f194277d;

    public va(Activity activity) {
        this.f194277d = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f194277d.finish();
    }
}
