package vl1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public long f384263a = System.currentTimeMillis();

    public final void a(String tag, String message) {
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(message, "message");
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j(tag, "(" + (jCurrentTimeMillis - this.f384263a) + " ms) " + message, null);
        this.f384263a = jCurrentTimeMillis;
    }
}
