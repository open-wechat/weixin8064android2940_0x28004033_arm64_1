package rl5;

import bm5.h0;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes14.dex */
public final class j implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final String f346891d;

    /* renamed from: e, reason: collision with root package name */
    public final long f346892e;

    /* renamed from: f, reason: collision with root package name */
    public final h0[] f346893f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f346894g;

    public j(k kVar, String str, long j16, h0[] h0VarArr, long[] jArr) {
        this.f346894g = kVar;
        this.f346891d = str;
        this.f346892e = j16;
        this.f346893f = h0VarArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        for (h0 h0Var : this.f346893f) {
            ql5.e.c(h0Var);
        }
    }
}
