package com.tencent.maas.analytics;

import com.facebook.jni.HybridData;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes6.dex */
public class MJAssetInfoStatistics {
    private final HybridData mHybridData = initHybrid();

    private native HybridData initHybrid();

    private native void nativeAddMediaFilesFromScene(List<String> list, int i16, boolean z16);

    private native void nativeRemoveAllMediaFilesFromScene(int i16);

    private native void nativeRemoveFinalMediaFiles();

    private native void nativeRemoveMediaFilesFromScene(List<String> list, int i16);

    private native void nativeReset();

    private native ByteBuffer nativeToBinaryBuffer();

    public void a(List list, int i16, boolean z16) {
        nativeAddMediaFilesFromScene(list, i16, z16);
    }

    public void b() {
        this.mHybridData.resetNative();
    }

    public void c(int i16) {
        nativeRemoveAllMediaFilesFromScene(i16);
    }

    public void d(List list, int i16) {
        nativeRemoveMediaFilesFromScene(list, i16);
    }

    public ByteBuffer e() {
        return nativeToBinaryBuffer();
    }
}
