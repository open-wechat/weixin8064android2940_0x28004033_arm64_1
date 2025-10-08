package com.facebook.soloader;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class k0 implements i0 {

    /* renamed from: d, reason: collision with root package name */
    public final g0 f25673d;

    /* renamed from: e, reason: collision with root package name */
    public final InputStream f25674e;

    public k0(g0 g0Var, InputStream inputStream) {
        this.f25673d = g0Var;
        this.f25674e = inputStream;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25674e.close();
    }
}
