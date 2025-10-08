package o95;

import com.tencent.mm.autogen.mmdata.rpt.VoipButtonStatusStruct;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f317484a = new b();

    public final void a(long j16, long j17, long j18, boolean z16, long j19, int i16, String audioDeviceType) {
        o.g(audioDeviceType, "audioDeviceType");
        VoipButtonStatusStruct voipButtonStatusStruct = new VoipButtonStatusStruct();
        voipButtonStatusStruct.f58780d = j16;
        voipButtonStatusStruct.f58781e = j17;
        voipButtonStatusStruct.f58782f = j18 == 0 ? 1L : 2L;
        voipButtonStatusStruct.p(String.valueOf(i16));
        voipButtonStatusStruct.f58783g = z16 ? 1L : 2L;
        voipButtonStatusStruct.f58786j = j19;
        voipButtonStatusStruct.f58785i = System.currentTimeMillis();
        voipButtonStatusStruct.q(audioDeviceType);
        voipButtonStatusStruct.k();
    }
}
