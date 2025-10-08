package com.tencent.mm.plugin.appbrand.headless;

import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.s0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class d implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f73859a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f73860b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f73861c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f73862d;

    public d(String str, int i16, AtomicBoolean atomicBoolean, p pVar) {
        this.f73859a = str;
        this.f73860b = i16;
        this.f73861c = atomicBoolean;
        this.f73862d = pVar;
    }

    @Override // com.tencent.mm.ipcinvoker.s0
    public void a() {
        p pVar;
        StringBuilder sb6 = new StringBuilder("bindRemoteService onRemoteProcessDied(");
        String str = this.f73859a;
        sb6.append(str);
        sb6.append("), id:");
        sb6.append(this.f73860b);
        m2.e("MicroMsg.AppBrandHeadlessStartService", sb6.toString(), null);
        if (!this.f73861c.getAndSet(true) && (pVar = this.f73862d) != null) {
            p.b(pVar, -5, null, 2, null);
        }
        d0.i(str, this);
    }
}
