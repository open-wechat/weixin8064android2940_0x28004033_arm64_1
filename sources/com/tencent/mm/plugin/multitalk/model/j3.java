package com.tencent.mm.plugin.multitalk.model;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f141219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f141220e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f141221f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f141222g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f141223h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(b0 b0Var, a0 a0Var, String str, Bitmap bitmap, int i16) {
        super(0);
        this.f141219d = b0Var;
        this.f141220e = a0Var;
        this.f141221f = str;
        this.f141222g = bitmap;
        this.f141223h = i16;
    }

    @Override // di5.a
    public Object invoke() {
        this.f141219d.d();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f141220e.a(this.f141221f, this.f141222g, 90, this.f141223h);
        r83.i.f343381a.a(4, SystemClock.elapsedRealtime() - jElapsedRealtime);
        return oh5.f0.f319900a;
    }
}
