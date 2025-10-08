package gu4;

import android.content.Context;
import androidx.lifecycle.l1;
import androidx.lifecycle.m1;

/* loaded from: classes9.dex */
public abstract class k0 extends bv4.w implements bv4.x, m1 {

    /* renamed from: d, reason: collision with root package name */
    public final String f256201d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean[] f256202e;

    /* renamed from: f, reason: collision with root package name */
    public final d05.q f256203f;

    public k0(String uicClassName) {
        kotlin.jvm.internal.o.g(uicClassName, "uicClassName");
        this.f256201d = uicClassName;
        this.f256202e = new Boolean[]{Boolean.FALSE};
        this.f256203f = new d05.q();
    }

    public final void aa() {
        if (this.f256202e[0].booleanValue()) {
            return;
        }
        synchronized (this.f256202e) {
            if (!this.f256202e[0].booleanValue()) {
                this.f256203f.b(this.f256201d);
                this.f256202e[0] = Boolean.TRUE;
            }
        }
    }

    @Override // androidx.lifecycle.m1
    public l1 getViewModelStore() {
        return this.f256203f.f207366f;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (this.f256202e[0].booleanValue()) {
            synchronized (this.f256202e) {
                if (this.f256202e[0].booleanValue()) {
                    this.f256203f.c();
                    this.f256202e[0] = Boolean.FALSE;
                }
            }
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        aa();
    }
}
