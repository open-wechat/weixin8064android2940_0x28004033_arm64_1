package com.tencent.mm.plugin.multitalk.model;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f141230d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f141231e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f141232f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f141233g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f141234h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(b0 b0Var, a0 a0Var, String str, Bitmap bitmap, int i16) {
        super(0);
        this.f141230d = b0Var;
        this.f141231e = a0Var;
        this.f141232f = str;
        this.f141233g = bitmap;
        this.f141234h = i16;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f141230d;
        if (b0Var != null) {
            b0Var.d();
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f141231e.a(this.f141232f, this.f141233g, 90, this.f141234h);
        r83.i.f343381a.a(4, SystemClock.elapsedRealtime() - jElapsedRealtime);
        return oh5.f0.f319900a;
    }
}
