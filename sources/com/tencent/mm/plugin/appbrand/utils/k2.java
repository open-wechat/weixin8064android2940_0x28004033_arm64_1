package com.tencent.mm.plugin.appbrand.utils;

/* loaded from: classes8.dex */
public class k2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f85244a;

    /* renamed from: b, reason: collision with root package name */
    public long f85245b;

    /* renamed from: c, reason: collision with root package name */
    public final j2 f85246c;

    public k2(long j16, j2 j2Var) {
        this.f85244a = j16;
        this.f85246c = j2Var;
    }

    public boolean a(Object... objArr) {
        j2 j2Var;
        if ((System.currentTimeMillis() - this.f85245b < this.f85244a) || (j2Var = this.f85246c) == null) {
            return false;
        }
        boolean zOnAction = j2Var.onAction(objArr);
        if (zOnAction) {
            this.f85245b = System.currentTimeMillis();
        }
        return zOnAction;
    }
}
