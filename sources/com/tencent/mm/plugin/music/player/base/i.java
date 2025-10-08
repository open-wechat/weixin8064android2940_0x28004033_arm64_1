package com.tencent.mm.plugin.music.player.base;

import com.tencent.mm.sdk.platformtools.x3;
import iv0.r;

/* loaded from: classes9.dex */
public abstract class i {

    /* renamed from: a */
    public n f141845a;

    /* renamed from: b */
    public r f141846b;

    /* renamed from: c */
    public final o f141847c = new o();

    public abstract int a();

    public abstract int b();

    public abstract String c();

    public abstract boolean d();

    public abstract boolean e();

    public void f(boolean z16) {
        if (this.f141845a != null) {
            x3.h(new h(this, z16));
        }
    }

    public abstract void g();

    public abstract void h();

    public abstract void i(long j16);

    public abstract void j(String str);

    public abstract void k();
}
