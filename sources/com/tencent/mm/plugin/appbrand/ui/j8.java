package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class j8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f84580d;

    public j8(Activity activity) {
        this.f84580d = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, R.string.f45998is, 1).show();
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        intent.putExtra("animation_pop_in", true);
        intent.putExtra("Intro_Switch", true);
        Activity activity = this.f84580d;
        oq4.l.u(activity, ".ui.LauncherUI", intent, null);
        l8.b(activity);
    }
}
