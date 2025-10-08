package com.tencent.mm.plugin.appbrand.launching;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BatchGetCodePkgExecutor$waitForPkgList$qualityReportListener$1 f80224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m6 f80225e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f80226f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f80227g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k3 f80228h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(BatchGetCodePkgExecutor$waitForPkgList$qualityReportListener$1 batchGetCodePkgExecutor$waitForPkgList$qualityReportListener$1, m6 m6Var, AtomicBoolean atomicBoolean, di5.p pVar, k3 k3Var) {
        super(2);
        this.f80224d = batchGetCodePkgExecutor$waitForPkgList$qualityReportListener$1;
        this.f80225e = m6Var;
        this.f80226f = atomicBoolean;
        this.f80227g = pVar;
        this.f80228h = k3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y5 err = (y5) obj;
        String str = (String) obj2;
        kotlin.jvm.internal.o.g(err, "err");
        dead();
        StringBuilder sb6 = new StringBuilder("waitForPkg ");
        m6 request = this.f80225e;
        sb6.append(request);
        sb6.append(" onError(");
        sb6.append(err);
        sb6.append(' ');
        sb6.append(str);
        sb6.append("), stack=");
        sb6.append(Log.getStackTraceString(new Throwable()));
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.BatchGetCodePkgExecutor", sb6.toString(), null);
        AtomicBoolean atomicBoolean = this.f80226f;
        if (!atomicBoolean.getAndSet(true)) {
            this.f80227g.invoke(Integer.valueOf(err.f80537d), str);
            atomicBoolean.set(true);
        }
        k3 k3Var = this.f80228h;
        if (k3Var != null) {
            kotlin.jvm.internal.o.f(request, "$request");
            k3Var.c(request);
        }
        return oh5.f0.f319900a;
    }
}
