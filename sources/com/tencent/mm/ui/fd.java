package com.tencent.mm.ui;

import android.view.View;

/* loaded from: classes9.dex */
public final class fd {

    /* renamed from: a, reason: collision with root package name */
    public final Object f195480a;

    /* renamed from: b, reason: collision with root package name */
    public ed f195481b;

    /* renamed from: c, reason: collision with root package name */
    public View f195482c;

    public fd(ed status) {
        kotlin.jvm.internal.o.g(status, "status");
        this.f195480a = new Object();
        this.f195481b = status;
    }

    public final void a(ed value) {
        kotlin.jvm.internal.o.g(value, "value");
        synchronized (this.f195480a) {
            this.f195481b = value;
            this.f195480a.notifyAll();
        }
    }
}
