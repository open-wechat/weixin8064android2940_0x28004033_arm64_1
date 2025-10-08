package com.tencent.mm.plugin.finder.convert;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes2.dex */
public final class yp implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f99334d;

    public yp(Context context) {
        this.f99334d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((Activity) this.f99334d).finish();
    }
}
