package xc4;

import com.tencent.mm.autogen.events.VoicePrintNoiseDetectResultEvent;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class x implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f422462d;

    public x(y yVar) {
        this.f422462d = yVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        y yVar = this.f422462d;
        yVar.f422465c += 100;
        yVar.f422466d += (yVar.f422463a.d() * 100) / 100;
        if (yVar.f422465c < 3000) {
            return true;
        }
        yVar.f422463a.stopRecord();
        yVar.f422464b.d();
        int i16 = yVar.f422466d / 30;
        yVar.f422466d = i16;
        boolean z16 = i16 >= 30;
        VoicePrintNoiseDetectResultEvent voicePrintNoiseDetectResultEvent = new VoicePrintNoiseDetectResultEvent();
        voicePrintNoiseDetectResultEvent.f52278g.f213803a = z16;
        voicePrintNoiseDetectResultEvent.e();
        return false;
    }
}
