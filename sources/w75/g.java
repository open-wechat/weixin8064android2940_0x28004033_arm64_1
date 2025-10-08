package w75;

import com.tencent.mm.plugin.voipmp.platform.f0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.voipmp.AudioDevice;
import com.tencent.pigeon.voipmp.AudioRouteInfo;
import com.tencent.pigeon.voipmp.ILinkVoIPAudioFlutterFeature;
import com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import wk.w;
import x75.i;
import x75.j;

/* loaded from: classes13.dex */
public abstract class g implements ILinkVoIPAudioPlatformFeature {

    /* renamed from: a, reason: collision with root package name */
    public final k85.a f389608a;

    /* renamed from: b, reason: collision with root package name */
    public k85.c f389609b;

    /* renamed from: c, reason: collision with root package name */
    public k85.f f389610c;

    /* renamed from: d, reason: collision with root package name */
    public ILinkVoIPAudioFlutterFeature f389611d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f389612e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f389613f;

    public g(k85.a audioFeature) {
        o.g(audioFeature, "audioFeature");
        this.f389608a = audioFeature;
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public boolean muteMicrophone() {
        k85.f fVar = this.f389610c;
        if (fVar == null) {
            return true;
        }
        ((x75.h) fVar).a();
        return true;
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public boolean recording() {
        return this.f389612e;
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public boolean startPlay(boolean z16, long j16, long j17, long j18) {
        n85.c.f309425a.i("MicroMsg.ILinkVoIPAudioApiImpl", "startPlay() called with: speakerOn = " + z16 + ", sampleRate = " + j16 + ", channels = " + j17 + ", frameDuration = " + j18 + ", curPlayer= " + this.f389609b, new Object[0]);
        k85.c cVar = this.f389609b;
        if (cVar != null) {
            ((x75.c) cVar).a();
        }
        n85.c.f309425a.i("MicroMsg.ILinkVoIPAudioApiImpl", "checkPlayDevice: " + z16, new Object[0]);
        AudioRouteInfo audioRouteInfoQueryCurrentAudioRouteInfo = ((j) this).queryCurrentAudioRouteInfo();
        AudioDevice deviceType = audioRouteInfoQueryCurrentAudioRouteInfo.getDeviceType();
        AudioDevice audioDevice = AudioDevice.SPEAKER;
        if (deviceType == audioDevice || audioRouteInfoQueryCurrentAudioRouteInfo.getDeviceType() == AudioDevice.EARPIECE) {
            if (!z16) {
                audioDevice = AudioDevice.EARPIECE;
            }
            new AudioRouteInfo(audioDevice, "");
        } else {
            n85.c.f309425a.i("MicroMsg.ILinkVoIPAudioApiImpl", "checkPlayDevice: current device not allow to switch", new Object[0]);
        }
        ((i) this.f389608a).getClass();
        x75.c cVar2 = new x75.c(i.f421357b);
        this.f389609b = cVar2;
        cVar2.f421347d = this.f389613f;
        cVar2.b(z16, (int) j16, (int) j17, (int) j18, new a());
        return true;
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public boolean startPlayNew(boolean z16, long j16, long j17, long j18) {
        n85.c.f309425a.i("MicroMsg.ILinkVoIPAudioApiImpl", "startPlay() called with: speakerOn = " + z16 + ", sampleRate = " + j16 + ", channels = " + j17 + ", frameDuration = " + j18 + ", curPlayer= " + this.f389609b, new Object[0]);
        k85.c cVar = this.f389609b;
        if (cVar != null) {
            ((x75.c) cVar).a();
        }
        ((i) this.f389608a).getClass();
        x75.c cVar2 = new x75.c(i.f421357b);
        this.f389609b = cVar2;
        cVar2.f421347d = this.f389613f;
        cVar2.b(z16, (int) j16, (int) j17, (int) j18, new b());
        return true;
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public boolean startRecord(long j16, long j17, long j18, boolean z16) throws IllegalStateException {
        k85.f fVar;
        n85.c.f309425a.i("MicroMsg.ILinkVoIPAudioApiImpl", "startRecord, curRecorder " + this.f389610c, new Object[0]);
        k85.f fVar2 = this.f389610c;
        if (fVar2 != null) {
            x75.h hVar = (x75.h) fVar2;
            m2.j("MicroMsg.AudioRecorderImpl", "release", null);
            w wVar = hVar.f421354a;
            if (wVar != null) {
                wVar.l();
            }
            hVar.f421354a = null;
        }
        ((i) this.f389608a).getClass();
        x75.h hVar2 = new x75.h();
        this.f389610c = hVar2;
        int i16 = (int) j16;
        int i17 = (int) j17;
        int i18 = (int) j18;
        c cVar = new c();
        e eVar = new e(this);
        m2.j("MicroMsg.AudioRecorderImpl", "startRecord() called with: sampleRate = " + i16 + ", channels = " + i17 + ", frameDuration = " + i18 + ", audioDataGetter = " + cVar, null);
        w wVar2 = new w(i16, i17, 1);
        wVar2.g(i18);
        wVar2.j(true);
        wVar2.f(true);
        wVar2.f392685m = -19;
        wVar2.h(1, false);
        wVar2.i(true);
        wVar2.f392697y = new x75.g(hVar2, cVar, eVar);
        hVar2.f421354a = wVar2;
        boolean zK = wVar2.k();
        this.f389612e = zK;
        ILinkVoIPAudioFlutterFeature iLinkVoIPAudioFlutterFeature = this.f389611d;
        if (iLinkVoIPAudioFlutterFeature != null) {
            iLinkVoIPAudioFlutterFeature.onRecorderStateUpdate(zK, f.f389607d);
        }
        if (z16 && (fVar = this.f389610c) != null) {
            ((x75.h) fVar).a();
        }
        return zK;
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public boolean stopPlay() throws IllegalStateException {
        n85.c.f309425a.i("MicroMsg.ILinkVoIPAudioApiImpl", "stopPlayer, curPlayer " + this.f389609b, new Object[0]);
        k85.c cVar = this.f389609b;
        if (cVar != null) {
            ((x75.c) cVar).a();
        }
        this.f389609b = null;
        return true;
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public boolean stopRecord() {
        n85.c.f309425a.i("MicroMsg.ILinkVoIPAudioApiImpl", "stopRecord, curRecorder " + this.f389610c, new Object[0]);
        k85.f fVar = this.f389610c;
        if (fVar != null) {
            x75.h hVar = (x75.h) fVar;
            m2.j("MicroMsg.AudioRecorderImpl", "release", null);
            w wVar = hVar.f421354a;
            if (wVar != null) {
                wVar.l();
            }
            hVar.f421354a = null;
        }
        this.f389610c = null;
        this.f389612e = false;
        ILinkVoIPAudioFlutterFeature iLinkVoIPAudioFlutterFeature = this.f389611d;
        if (iLinkVoIPAudioFlutterFeature == null) {
            return true;
        }
        iLinkVoIPAudioFlutterFeature.onRecorderStateUpdate(false, f.f389607d);
        return true;
    }

    @Override // com.tencent.pigeon.voipmp.ILinkVoIPAudioPlatformFeature
    public boolean unMuteMicrophone() {
        k85.f fVar = this.f389610c;
        if (fVar != null) {
            m2.j("MicroMsg.AudioRecorderImpl", "unMuteMicrophone", null);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
            byteBufferAllocateDirect.put((byte) 1);
            byteBufferAllocateDirect.position(0);
            f0.f167272b.C(413, byteBufferAllocateDirect, 1);
            w wVar = ((x75.h) fVar).f421354a;
            if (wVar != null) {
                wVar.n(false);
            }
        }
        return true;
    }
}
