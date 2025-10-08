package com.tencent.mm.plugin.lite.logic;

import com.tencent.mm.autogen.events.GetA8KeyRedirectEvent;

/* loaded from: classes6.dex */
public class o0 implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ boolean f135373a;

    /* renamed from: b */
    public final /* synthetic */ GetA8KeyRedirectEvent f135374b;

    /* renamed from: c */
    public final /* synthetic */ p0 f135375c;

    public o0(p0 p0Var, boolean z16, GetA8KeyRedirectEvent getA8KeyRedirectEvent) {
        this.f135375c = p0Var;
        this.f135373a = z16;
        this.f135374b = getA8KeyRedirectEvent;
    }

    @Override // i40.f0
    public void fail() {
        if (this.f135373a) {
            return;
        }
        p0.b(this.f135375c, this.f135374b);
    }

    @Override // i40.f0
    public void success() {
        if (this.f135373a) {
            return;
        }
        p0.b(this.f135375c, this.f135374b);
    }
}
