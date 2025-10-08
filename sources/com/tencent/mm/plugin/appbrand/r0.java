package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes8.dex */
public final class r0 implements wt0.u {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f82660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f82661e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f82662f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f82663g;

    public r0(Context context, String str, int i16, di5.a aVar) {
        this.f82660d = context;
        this.f82661e = str;
        this.f82662f = i16;
        this.f82663g = aVar;
    }

    @Override // wt0.u
    public void b() {
        s0.f83349a.b(this.f82660d, this.f82661e, this.f82662f, null, this.f82663g);
    }

    @Override // wt0.u
    public void d() {
    }

    @Override // wt0.i0
    public String key() {
        return "";
    }

    @Override // wt0.u
    public void onBitmapLoaded(Bitmap bitmap) {
        s0.f83349a.b(this.f82660d, this.f82661e, this.f82662f, bitmap, this.f82663g);
    }
}
