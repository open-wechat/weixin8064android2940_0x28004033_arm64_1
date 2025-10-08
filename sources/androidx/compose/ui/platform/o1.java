package androidx.compose.ui.platform;

import android.view.ViewConfiguration;

/* loaded from: classes12.dex */
public final class o1 implements q4 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f6361a;

    public o1(ViewConfiguration viewConfiguration) {
        kotlin.jvm.internal.o.g(viewConfiguration, "viewConfiguration");
        this.f6361a = viewConfiguration;
    }

    @Override // androidx.compose.ui.platform.q4
    public long a() {
        return 40L;
    }

    @Override // androidx.compose.ui.platform.q4
    public float b() {
        return this.f6361a.getScaledTouchSlop();
    }

    @Override // androidx.compose.ui.platform.q4
    public long c() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // androidx.compose.ui.platform.q4
    public long d() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // androidx.compose.ui.platform.q4
    public long e() {
        float f16 = 48;
        return i3.i.b(f16, f16);
    }
}
