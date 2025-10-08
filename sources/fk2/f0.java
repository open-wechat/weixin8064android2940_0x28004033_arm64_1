package fk2;

import android.app.Activity;

/* loaded from: classes2.dex */
public final class f0 extends s65.o3 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f230308a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f230309b;

    public f0(Activity activity) {
        this.f230309b = activity;
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        if (i16 == 1) {
            this.f230308a = true;
        } else {
            this.f230308a = false;
            g0.f230330a.f(this.f230309b.hashCode());
        }
    }

    @Override // s65.o3
    public void e(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        if (reason.f352588a == 2) {
            return;
        }
        if (!this.f230308a) {
            g0.f230330a.e(this.f230309b.hashCode());
        }
        this.f230308a = false;
    }
}
