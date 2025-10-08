package com.tencent.mm.plugin.appbrand;

import android.os.SystemClock;
import android.view.View;

/* loaded from: classes8.dex */
public class r6 implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ ts4.a f82675d;

    /* renamed from: e */
    public final /* synthetic */ long f82676e;

    /* renamed from: f */
    public final /* synthetic */ q6 f82677f;

    public r6(q6 q6Var, ts4.a aVar, long j16) {
        this.f82677f = q6Var;
        this.f82675d = aVar;
        this.f82676e = j16;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        q6 q6Var = this.f82677f;
        q6Var.f82641b.f70478r.removeOnLayoutChangeListener(this);
        if (this.f82675d.b()) {
            k6 k6Var = q6Var.f82641b;
            String string = view.toString();
            q6Var.getClass();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            k6Var.c("ContentView first laid out %s, %s complete cost:%d", string, "GameWaitForFirstViewLayout", Long.valueOf(SystemClock.elapsedRealtime() - this.f82676e));
        }
    }
}
