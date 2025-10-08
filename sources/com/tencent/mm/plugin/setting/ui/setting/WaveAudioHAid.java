package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.cso.CsoLoader;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class WaveAudioHAid {
    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("voipCodec");
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/WaveAudioHAid", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/mm/plugin/setting/ui/setting/WaveAudioHAid", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    public static native long CreateInst();

    public static native void DestroyInst(long j16);

    public static native int EstAmbSoundLevel(long j16, byte[] bArr, int i16, int i17, int i18);

    public static native int Init(long j16, int i16, int i17, int i18, int i19, int i26);

    public static native boolean IsAmbSoundTooNoisy(long j16, float f16);

    public static native int Process(long j16, byte[] bArr, byte[] bArr2, int i16);
}
