package com.tencent.mm.plugin.sight.base;

/* loaded from: classes13.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public final h a(boolean z16) {
        h hVar;
        synchronized (h.f152662c) {
            hVar = new h(SightVideoJNI.initDataBufferForHardRemux(c.b(), c.c(false, z16), true, z16));
        }
        return hVar;
    }

    public final h b(int i16, int i17, int i18, float f16, boolean z16, boolean z17, int i19, int i26, int i27, int i28, float f17, int i29) {
        int i36;
        h hVar;
        if (i28 != -1) {
            i36 = i28;
        } else {
            i36 = z16 ? 5 : 1;
        }
        synchronized (h.f152662c) {
            hVar = new h(SightVideoJNI.initDataBufferForSoftRemux(i16, i17, i18, f16, z16, i36, 8, 2, f17, i29, true, i19, i26, i27, z17, c.b()));
        }
        return hVar;
    }
}
