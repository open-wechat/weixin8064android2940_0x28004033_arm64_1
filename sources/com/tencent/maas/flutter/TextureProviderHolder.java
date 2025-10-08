package com.tencent.maas.flutter;

import io.clipworks.displaysys.DSProxySurface;
import sf.a;

/* loaded from: classes6.dex */
public class TextureProviderHolder {

    public static class DSProxyInfo {

        /* renamed from: a, reason: collision with root package name */
        public final long f29513a;

        /* renamed from: b, reason: collision with root package name */
        public final DSProxySurface f29514b;

        public DSProxyInfo(long j16, DSProxySurface dSProxySurface) {
            this.f29513a = j16;
            this.f29514b = dSProxySurface;
        }

        public long getId() {
            return this.f29513a;
        }

        public Object getSurfaceProxyObject() {
            return this.f29514b;
        }
    }

    public TextureProviderHolder(a aVar) {
    }

    public DSProxyInfo createSurfaceTexture(int i16, int i17, double d16) {
        throw null;
    }

    public void releaseSurfaceTexture(long j16) {
        throw null;
    }
}
