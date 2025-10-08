package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.sdk.platformtools.z2;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public abstract class z0 implements h1 {

    /* renamed from: b */
    public static final AtomicInteger f91848b = new AtomicInteger(0);

    /* renamed from: a */
    public final l0 f91849a;

    public z0(l0 l0Var) {
        this.f91849a = l0Var;
    }

    public static String f(String str) {
        StringBuilder sb6 = new StringBuilder();
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(str.getBytes()));
        sb6.append("_");
        sb6.append(System.currentTimeMillis());
        sb6.append("_");
        sb6.append(f91848b.addAndGet(1));
        return sb6.toString();
    }
}
