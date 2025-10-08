package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* loaded from: classes9.dex */
public final class t0 implements xp4.q3 {

    /* renamed from: a */
    public final /* synthetic */ ug2.n f114998a;

    /* renamed from: b */
    public final /* synthetic */ kotlin.jvm.internal.h0 f114999b;

    /* renamed from: c */
    public final /* synthetic */ w0 f115000c;

    /* renamed from: d */
    public final /* synthetic */ ImageView f115001d;

    public t0(ug2.n nVar, kotlin.jvm.internal.h0 h0Var, w0 w0Var, ImageView imageView) {
        this.f114998a = nVar;
        this.f114999b = h0Var;
        this.f115000c = w0Var;
        this.f115001d = imageView;
    }

    public boolean a(Bitmap bitmap) {
        wt.k0 k0Var = (wt.k0) bv4.n0.c(wt.k0.class);
        s0 s0Var = new s0(this.f114998a, this.f114999b, this.f115000c, this.f115001d);
        ((vt.p0) k0Var).getClass();
        Boolean bool = ji1.w.f280213a;
        if (bitmap != null && !bitmap.isRecycled()) {
            new b5.f(bitmap).a(new ji1.z(s0Var, 0));
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallUtil", "getPrimaryColor, bitmap is null", null);
        s0Var.a(0);
        return true;
    }

    @Override // xp4.p3
    public void onFinish() {
    }

    @Override // xp4.p3
    public void onStart() {
    }
}
