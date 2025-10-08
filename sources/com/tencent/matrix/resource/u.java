package com.tencent.matrix.resource;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final ByteOrder f34383a;

    /* renamed from: b, reason: collision with root package name */
    public final InputStream f34384b;

    public u(ByteOrder order, InputStream stream) {
        kotlin.jvm.internal.o.g(order, "order");
        kotlin.jvm.internal.o.g(stream, "stream");
        this.f34383a = order;
        this.f34384b = stream;
    }

    public final int a() throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(this.f34383a);
        this.f34384b.read(byteBufferAllocate.array(), 0, 4);
        return byteBufferAllocate.getInt(0);
    }
}
