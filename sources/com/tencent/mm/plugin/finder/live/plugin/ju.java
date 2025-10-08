package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import java.util.Random;

/* loaded from: classes3.dex */
public final class ju implements fy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f107108a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f107109b;

    public ju(Bitmap bitmap, boolean z16) {
        this.f107108a = bitmap;
        this.f107109b = z16;
    }

    @Override // fy0.f
    public final gy0.b a(Random random) {
        return new ej0.a(this.f107108a, this.f107109b ? 0.5f : 1.0f);
    }
}
