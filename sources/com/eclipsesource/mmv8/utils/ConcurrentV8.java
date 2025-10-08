package com.eclipsesource.mmv8.utils;

import com.eclipsesource.mmv8.V8;

/* loaded from: classes8.dex */
public final class ConcurrentV8 {

    /* renamed from: v8, reason: collision with root package name */
    private V8 f25627v8;

    public ConcurrentV8() {
        this.f25627v8 = null;
        V8 v8CreateV8Runtime = V8.createV8Runtime();
        this.f25627v8 = v8CreateV8Runtime;
        v8CreateV8Runtime.getLocker().release();
    }

    public V8 getV8() {
        return this.f25627v8;
    }

    public void release() {
        V8 v86 = this.f25627v8;
        if (v86 == null || v86.isReleased()) {
            return;
        }
        run(new V8Runnable() { // from class: com.eclipsesource.mmv8.utils.ConcurrentV8.1
            @Override // com.eclipsesource.mmv8.utils.V8Runnable
            public void run(V8 v87) {
                if (v87 == null || v87.isReleased()) {
                    return;
                }
                v87.release();
            }
        });
    }

    public synchronized void run(V8Runnable v8Runnable) {
        try {
            this.f25627v8.getLocker().acquire();
            v8Runnable.run(this.f25627v8);
        } finally {
            V8 v86 = this.f25627v8;
            if (v86 != null && v86.getLocker() != null && this.f25627v8.getLocker().hasLock()) {
                this.f25627v8.getLocker().release();
            }
        }
    }
}
