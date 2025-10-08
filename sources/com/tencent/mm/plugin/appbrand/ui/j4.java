package com.tencent.mm.plugin.appbrand.ui;

import android.graphics.Bitmap;
import android.os.SystemClock;

/* loaded from: classes8.dex */
public class j4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f84574d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f84575e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k4 f84576f;

    public j4(k4 k4Var, Bitmap bitmap, long j16) {
        this.f84576f = k4Var;
        this.f84574d = bitmap;
        this.f84575e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bitmap bitmap = this.f84574d;
        if (bitmap != null) {
            k4 k4Var = this.f84576f;
            k4Var.f84597b.W.setImageBitmap(bitmap);
            v4 v4Var = k4Var.f84597b;
            if (v4Var.R) {
                v4.I(v4Var);
            }
            com.tencent.mm.plugin.appbrand.game.preload.j jVarA = com.tencent.mm.plugin.appbrand.game.preload.j.a();
            long j16 = k4Var.f84596a;
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            jVarA.b(1002, (int) (SystemClock.elapsedRealtime() - j16));
            com.tencent.mm.plugin.appbrand.game.preload.j.a().b(1001, (int) this.f84575e);
        }
    }
}
