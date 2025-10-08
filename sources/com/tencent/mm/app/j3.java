package com.tencent.mm.app;

import com.google.android.gms.common.Scopes;

/* loaded from: classes11.dex */
public final class j3 extends d3 {

    /* renamed from: k, reason: collision with root package name */
    public final c3 f50872k;

    /* renamed from: l, reason: collision with root package name */
    public final c3 f50873l;

    /* renamed from: m, reason: collision with root package name */
    public final c3 f50874m;

    /* renamed from: n, reason: collision with root package name */
    public final c3 f50875n;

    /* renamed from: o, reason: collision with root package name */
    public final c3 f50876o;

    public j3() {
        super("user.info");
        this.f50872k = new c3(this.f50694j, "uin", false, false, null, null, null);
        this.f50873l = new c3(this.f50694j, "wxid", false, false, null, null, null);
        this.f50874m = new c3(this.f50694j, "uid", false, false, null, null, null);
        this.f50875n = new c3(this.f50694j, Scopes.PROFILE, false, false, null, null, null);
        this.f50876o = new c3(this.f50694j, "info", false, false, null, null, null);
    }
}
