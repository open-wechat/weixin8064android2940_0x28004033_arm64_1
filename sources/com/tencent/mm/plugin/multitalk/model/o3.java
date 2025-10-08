package com.tencent.mm.plugin.multitalk.model;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f141257d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f141258e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f141259f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f141260g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f141261h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(ArrayList arrayList, String str, Bitmap bitmap, int i16, int i17) {
        super(0);
        this.f141257d = arrayList;
        this.f141258e = str;
        this.f141259f = bitmap;
        this.f141260g = i16;
        this.f141261h = i17;
    }

    @Override // di5.a
    public Object invoke() {
        for (a0 a0Var : this.f141257d) {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a0Var.a(this.f141258e, this.f141259f, this.f141260g, this.f141261h);
            r83.i.f343381a.a(3, SystemClock.elapsedRealtime() - jElapsedRealtime);
        }
        return oh5.f0.f319900a;
    }
}
