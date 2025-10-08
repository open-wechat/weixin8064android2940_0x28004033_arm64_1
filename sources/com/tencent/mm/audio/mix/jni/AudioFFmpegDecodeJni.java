package com.tencent.mm.audio.mix.jni;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.audio.mix.decode.IDecodeCallback;
import ie0.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class AudioFFmpegDecodeJni {
    private byte _hellAccFlag_;
    protected long nativeCtx = 0;

    public static class StreamMetaInfo {
        public long audioBitrate;
        public int audioChannel;
        public String audioCodecId;
        public String audioCodecTag;
        public int audioFormat;
        public long audioSampleRate;
        public int codecId;
        public int colorSpace;
        public double duration;
        public int height;
        public int level;
        public int profile;
        public String profileName;
        public long videoBitrate;
        public String videoCodecId;
        public String videoCodecTag;
        public int width;
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("xffmpeg");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/audio/mix/jni/AudioFFmpegDecodeJni", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/audio/mix/jni/AudioFFmpegDecodeJni", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("AudioFFmpegDecode");
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        a.d(obj2, arrayList2.toArray(), "com/tencent/mm/audio/mix/jni/AudioFFmpegDecodeJni", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList2.get(0));
        a.f(obj2, "com/tencent/mm/audio/mix/jni/AudioFFmpegDecodeJni", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static native int decode(int i16, int i17, int i18, String str, IDecodeCallback iDecodeCallback);

    public static native StreamMetaInfo parseMetaInfo(byte[] bArr, int i16);

    public native int clearResample(String str);

    public native int initResample(String str, int i16, int i17, int i18, int i19);

    public native ByteBuffer resamplePcm(String str, int i16, int i17, byte[] bArr, int i18, ByteBuffer byteBuffer);
}
