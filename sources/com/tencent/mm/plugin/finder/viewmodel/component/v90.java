package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.widget.TextView;

/* loaded from: classes3.dex */
public final class v90 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f128082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x90 f128083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f128084f;

    public v90(long j16, x90 x90Var, String str) {
        this.f128082d = j16;
        this.f128083e = x90Var;
        this.f128084f = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        TextView textView;
        long j16 = this.f128082d;
        x90 x90Var = this.f128083e;
        if (j16 > 0 && (textView = x90Var.f128272d) != null) {
            textView.postDelayed(x90Var.f128273e, j16);
        }
        x90Var.E3(true);
        com.tencent.mm.sdk.platformtools.m2.j("FinderWifiHintUIC", "[showHint] hint:" + this.f128084f, null);
    }
}
