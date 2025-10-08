package com.tencent.youtu.ytagreflectlivecheck.jni;

import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.Timeval;

/* loaded from: classes13.dex */
public class JNIUtils {
    private static final String TAG = "LightLiveCheck";

    public static Timeval getTimeval(long j16) {
        return new Timeval(j16 / 1000, (int) ((j16 * 1000) % 1000000));
    }
}
