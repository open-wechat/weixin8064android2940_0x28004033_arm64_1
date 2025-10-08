package com.tencent.matrix.resource;

import android.content.ComponentName;
import android.content.Intent;

/* loaded from: classes8.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public final ComponentName f34368a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f34369b;

    /* renamed from: c, reason: collision with root package name */
    public int f34370c;

    public k(ComponentName componentName) {
        this.f34368a = componentName;
    }

    public abstract void a(Intent intent);

    public void b(int i16) {
        if (!this.f34369b) {
            this.f34369b = true;
            this.f34370c = i16;
        } else {
            if (this.f34370c == i16) {
                return;
            }
            throw new IllegalArgumentException("Given job ID " + i16 + " is different than previous " + this.f34370c);
        }
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }
}
