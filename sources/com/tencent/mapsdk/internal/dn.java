package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.cn;
import com.tencent.mapsdk.internal.cn.a;

/* loaded from: classes11.dex */
public abstract class dn<R extends cn.a> extends dl<R> {

    /* renamed from: d, reason: collision with root package name */
    public String f30660d;

    /* renamed from: e, reason: collision with root package name */
    public String f30661e;

    private void a(String str) {
        this.f30660d = str;
    }

    private void b(String str) {
        this.f30661e = str;
    }

    @Override // com.tencent.mapsdk.internal.cn
    public final String f() {
        return this.f30660d;
    }

    @Override // com.tencent.mapsdk.internal.dl, com.tencent.mapsdk.internal.cn
    public final String g() {
        return this.f30661e;
    }
}
