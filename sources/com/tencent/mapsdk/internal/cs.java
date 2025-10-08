package com.tencent.mapsdk.internal;

import com.tencent.map.tools.net.http.HttpProxyRule;
import java.util.List;

/* loaded from: classes11.dex */
public final class cs implements cr {

    /* renamed from: a, reason: collision with root package name */
    public boolean f30596a;

    /* renamed from: b, reason: collision with root package name */
    public List<HttpProxyRule> f30597b;

    private void a(boolean z16) {
        this.f30596a = z16;
    }

    @Override // com.tencent.mapsdk.internal.cr
    public final List<HttpProxyRule> b() {
        return this.f30597b;
    }

    private void a(List<HttpProxyRule> list) {
        this.f30597b = list;
    }

    private void a(cq cqVar) {
        this.f30596a = cqVar.f30594a;
        this.f30597b = cqVar.f30595b;
    }

    @Override // com.tencent.mapsdk.internal.cr
    public final boolean a() {
        return this.f30596a;
    }
}
