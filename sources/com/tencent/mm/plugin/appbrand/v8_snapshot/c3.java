package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f85442d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ICommLibReader f85443e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(AtomicInteger atomicInteger, ICommLibReader iCommLibReader) {
        super(0);
        this.f85442d = atomicInteger;
        this.f85443e = iCommLibReader;
    }

    @Override // di5.a
    public Object invoke() {
        int iDecrementAndGet = this.f85442d.decrementAndGet();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotServiceImpl", "done#onCommLibUsingVersionUpdate, theCreatingCount: " + iDecrementAndGet, null);
        if (iDecrementAndGet <= 0) {
            ((rd5.t0) rd5.t0.f344539d).q(new b3(this.f85443e), "MicroMsg.WxaCommLibV8SnapshotServiceImpl");
        }
        return oh5.f0.f319900a;
    }
}
