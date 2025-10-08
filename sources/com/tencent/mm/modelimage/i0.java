package com.tencent.mm.modelimage;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i8 f66938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f66939e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f66940f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f66941g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f66942h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f66943i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ o0 f66944m;

    public i0(o0 o0Var, i8 i8Var, String str, float f16, boolean z16, int i16, String str2) {
        this.f66944m = o0Var;
        this.f66938d = i8Var;
        this.f66939e = str;
        this.f66940f = f16;
        this.f66941g = z16;
        this.f66942h = i16;
        this.f66943i = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f66944m.s0(this.f66938d, this.f66939e, true, this.f66940f, true, false, this.f66941g, this.f66942h);
        if (o0.f67010v == -1) {
            boolean zEquals = "1".equals(qy1.d.g().j("clicfg_c2c_image_checkrefresh_check_diff", "1", false, true));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgInfoStorage", "checkrefreshCheckDiff, check = " + zEquals, null);
            o0.f67010v = zEquals ? 1 : 0;
        }
        this.f66944m.f67018m.d(new h0(this));
    }

    public String toString() {
        return super.toString() + "|loadImageBackground";
    }
}
