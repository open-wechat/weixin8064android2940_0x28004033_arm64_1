package org.tensorflow.lite;

import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes11.dex */
public final class d implements AutoCloseable {

    /* renamed from: d */
    public NativeInterpreterWrapper f321677d;

    public d(ByteBuffer byteBuffer) {
        this.f321677d = new NativeInterpreterWrapper(byteBuffer, null);
    }

    public final void a() {
        if (this.f321677d == null) {
            throw new IllegalStateException("Internal error: The Interpreter has already been closed.");
        }
    }

    public Tensor b(int i16) {
        a();
        return this.f321677d.a(i16);
    }

    public int c() {
        a();
        return this.f321677d.f321658h.length;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        NativeInterpreterWrapper nativeInterpreterWrapper = this.f321677d;
        if (nativeInterpreterWrapper != null) {
            nativeInterpreterWrapper.close();
            this.f321677d = null;
        }
    }

    public Tensor f(int i16) {
        a();
        return this.f321677d.b(i16);
    }

    public void finalize() throws Throwable {
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public int i() {
        a();
        return this.f321677d.f321659i.length;
    }

    public void j(Object[] objArr, Map map) {
        a();
        this.f321677d.c(objArr, map);
    }
}
