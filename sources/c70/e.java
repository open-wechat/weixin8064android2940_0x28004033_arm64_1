package c70;

import java.util.List;

/* loaded from: classes10.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f19834a;

    /* renamed from: b, reason: collision with root package name */
    public int f19835b;

    public e(d callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f19834a = this;
    }

    public final int a() {
        int i16;
        synchronized (this.f19834a) {
            i16 = this.f19835b;
        }
        return i16;
    }

    public abstract boolean b(List list);
}
