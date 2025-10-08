package i15;

import android.os.Bundle;
import android.os.ResultReceiver;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final ResultReceiver f266276a;

    public b(ResultReceiver receiver) {
        o.g(receiver, "receiver");
        this.f266276a = receiver;
    }

    @Override // i15.a
    public void a() {
        this.f266276a.send(2, null);
    }

    @Override // i15.a
    public void b(int i16, int i17) {
        Bundle bundle = new Bundle();
        bundle.putInt("key_curHeight", i16);
        bundle.putInt("key_baseHeight", i17);
        this.f266276a.send(5, bundle);
    }

    @Override // i15.a
    public void c() {
        this.f266276a.send(3, null);
    }

    @Override // i15.a
    public void d() {
        this.f266276a.send(4, null);
    }

    @Override // i15.a
    public void e() {
        this.f266276a.send(1, null);
    }
}
