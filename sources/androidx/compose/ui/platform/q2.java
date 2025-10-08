package androidx.compose.ui.platform;

import java.util.Map;

/* loaded from: classes10.dex */
public final class q2 implements s1.s {

    /* renamed from: a, reason: collision with root package name */
    public final di5.a f6375a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s1.s f6376b;

    public q2(s1.s saveableStateRegistry, di5.a onDispose) {
        kotlin.jvm.internal.o.g(saveableStateRegistry, "saveableStateRegistry");
        kotlin.jvm.internal.o.g(onDispose, "onDispose");
        this.f6375a = onDispose;
        this.f6376b = saveableStateRegistry;
    }

    @Override // s1.s
    public Map a() {
        return this.f6376b.a();
    }

    @Override // s1.s
    public boolean b(Object value) {
        kotlin.jvm.internal.o.g(value, "value");
        return this.f6376b.b(value);
    }

    @Override // s1.s
    public Object c(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        return this.f6376b.c(key);
    }

    @Override // s1.s
    public s1.r d(String key, di5.a valueProvider) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(valueProvider, "valueProvider");
        return this.f6376b.d(key, valueProvider);
    }
}
