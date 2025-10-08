package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.jz;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes11.dex */
public abstract class kg<D extends jz> implements jy<D>, kf<D> {

    /* renamed from: a, reason: collision with root package name */
    private ReentrantReadWriteLock f31514a = new ReentrantReadWriteLock();

    @Override // com.tencent.mapsdk.internal.kf
    public final void b(String str, D d16) {
        try {
            this.f31514a.writeLock().lock();
            a(str, (String) d16);
        } finally {
            this.f31514a.writeLock().unlock();
        }
    }

    @Override // com.tencent.mapsdk.internal.kf
    public final void j() {
        try {
            this.f31514a.writeLock().lock();
            b();
        } finally {
            this.f31514a.writeLock().unlock();
        }
    }

    @Override // com.tencent.mapsdk.internal.kf
    public final long k() {
        try {
            this.f31514a.readLock().lock();
            return c();
        } finally {
            this.f31514a.readLock().unlock();
        }
    }

    @Override // com.tencent.mapsdk.internal.kf
    public final long l() {
        try {
            this.f31514a.readLock().lock();
            return d();
        } finally {
            this.f31514a.readLock().unlock();
        }
    }

    @Override // com.tencent.mapsdk.internal.kf
    public final kf<D> m() {
        return this;
    }

    @Override // com.tencent.mapsdk.internal.kf
    public final D b(String str, Class<D> cls) {
        try {
            this.f31514a.readLock().lock();
            return a(str, cls);
        } finally {
            this.f31514a.readLock().unlock();
        }
    }

    @Override // com.tencent.mapsdk.internal.kf
    public final boolean b(String str) {
        try {
            this.f31514a.writeLock().lock();
            return a(str);
        } finally {
            this.f31514a.writeLock().unlock();
        }
    }
}
