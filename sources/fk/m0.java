package fk;

import com.eclipsesource.mmv8.InSandboxByteBuffer;
import com.eclipsesource.mmv8.SharedV8ArrayBuffer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final q0 f230040a;

    /* renamed from: b, reason: collision with root package name */
    public final InSandboxByteBuffer f230041b;

    /* renamed from: c, reason: collision with root package name */
    public final ByteBuffer f230042c;

    /* renamed from: d, reason: collision with root package name */
    public SharedV8ArrayBuffer f230043d;

    public m0(int i16, q0 q0Var) {
        this.f230040a = q0Var;
        InSandboxByteBuffer inSandboxByteBufferAllocate = InSandboxByteBuffer.allocate(i16);
        this.f230041b = inSandboxByteBufferAllocate;
        this.f230042c = inSandboxByteBufferAllocate.asByteBuffer();
        this.f230043d = null;
    }
}
