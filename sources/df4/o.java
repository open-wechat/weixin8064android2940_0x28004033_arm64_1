package df4;

import androidx.lifecycle.c1;
import androidx.lifecycle.f1;

/* loaded from: classes10.dex */
public final class o implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f211038a;

    /* renamed from: b, reason: collision with root package name */
    public final int f211039b;

    public o(byte[] bArr, int i16) {
        this.f211038a = bArr;
        this.f211039b = i16;
    }

    @Override // androidx.lifecycle.f1
    public c1 a(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        return new n(this.f211038a, this.f211039b);
    }
}
