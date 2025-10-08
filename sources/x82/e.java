package x82;

import ae2.k;
import ah0.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.trtc.TRTCCloudDef;
import com.tme.karaoke.lib_singreverb.ReverbNativeBridge;
import di5.l;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.o;
import ph5.c1;
import s82.t;

/* loaded from: classes14.dex */
public final class e implements w82.a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f421462a;

    /* renamed from: b, reason: collision with root package name */
    public final ug5.a f421463b = new ug5.e(d.f421461d);

    /* renamed from: c, reason: collision with root package name */
    public ug5.c f421464c = ug5.c.reverbRecordingStudio;

    /* renamed from: d, reason: collision with root package name */
    public final a92.a f421465d = new a92.a("tme_reverb_temp.pcm");

    /* renamed from: e, reason: collision with root package name */
    public w82.b f421466e;

    @Override // w82.a
    public void a(w82.b callback) {
        o.g(callback, "callback");
        this.f421466e = callback;
    }

    @Override // w82.a
    public boolean b(k type) {
        o.g(type, "type");
        this.f421464c = d(type);
        if (!this.f421462a) {
            return false;
        }
        boolean zA = ((ug5.e) this.f421463b).a(d(type));
        m2.j("KTVReverbTMECore", "setReverbId type: " + type + " res: " + zA, null);
        return zA;
    }

    @Override // w82.a
    public void c(TRTCCloudDef.TRTCAudioFrame audioFrame) {
        int iInit;
        o.g(audioFrame, "audioFrame");
        boolean z16 = this.f421462a;
        ug5.a aVar = this.f421463b;
        if (!z16) {
            int i16 = audioFrame.sampleRate;
            int i17 = audioFrame.channel;
            ug5.e eVar = (ug5.e) aVar;
            eVar.getClass();
            ReverbNativeBridge.Companion.getClass();
            if (ReverbNativeBridge.loadRet) {
                iInit = eVar.f372936b.init(i16, i17);
                l lVar = eVar.f372935a;
                if (lVar != null) {
                    lVar.invoke(c1.j(new oh5.l(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, String.valueOf(iInit)), new oh5.l("type", "reverb")));
                }
            } else {
                iInit = -1000;
            }
            m2.j("KTVReverbTMECore", "init  res: " + iInit + " setRes: " + eVar.a(this.f421464c), null);
            this.f421462a = true;
            w82.b bVar = this.f421466e;
            if (bVar != null) {
                ((t) bVar).f353798a.f353807n = iInit;
                m2.j("KTVSongPlayManager", "onReverbInitResult: " + iInit, null);
            }
            if (iInit != 0) {
                z.a(np2.b.f313277b, "tmeReverbInitError", false, null, null, false, false, new c(iInit, audioFrame), 60, null);
            }
        }
        if (this.f421462a) {
            byte[] data = audioFrame.data;
            o.f(data, "data");
            int length = audioFrame.data.length;
            ug5.e eVar2 = (ug5.e) aVar;
            eVar2.getClass();
            ReverbNativeBridge.Companion.getClass();
            if (ReverbNativeBridge.loadRet) {
                ByteBuffer tempBuffer = eVar2.f372937c;
                if (tempBuffer == null) {
                    tempBuffer = ByteBuffer.allocateDirect(length);
                }
                eVar2.f372937c = tempBuffer;
                o.f(tempBuffer, "tempBuffer");
                int i18 = length;
                while (i18 > 0) {
                    tempBuffer.clear();
                    int iMin = Math.min(Math.min(length, tempBuffer.limit()), i18);
                    int i19 = length - i18;
                    tempBuffer.put(data, i19, iMin);
                    if (eVar2.f372936b.voicePreProcess(tempBuffer, iMin) < 0) {
                        break;
                    }
                    tempBuffer.flip();
                    tempBuffer.get(data, i19, iMin);
                    i18 -= iMin;
                }
            }
            byte[] data2 = audioFrame.data;
            o.f(data2, "data");
            int length2 = audioFrame.data.length;
            eVar2.getClass();
            ReverbNativeBridge.Companion.getClass();
            if (ReverbNativeBridge.loadRet) {
                ByteBuffer tempBuffer2 = eVar2.f372938d;
                if (tempBuffer2 == null) {
                    tempBuffer2 = ByteBuffer.allocateDirect(length2);
                }
                eVar2.f372938d = tempBuffer2;
                o.f(tempBuffer2, "tempBuffer");
                int i26 = length2;
                while (i26 > 0) {
                    tempBuffer2.clear();
                    int iMin2 = Math.min(Math.min(length2, tempBuffer2.limit()), i26);
                    int i27 = length2 - i26;
                    tempBuffer2.put(data2, i27, iMin2);
                    if (eVar2.f372936b.voicePostProcess(tempBuffer2, iMin2) < 0) {
                        break;
                    }
                    tempBuffer2.flip();
                    tempBuffer2.get(data2, i27, iMin2);
                    i26 -= iMin2;
                }
            }
            byte[] data3 = audioFrame.data;
            o.f(data3, "data");
            this.f421465d.b(data3, audioFrame.data.length);
        }
    }

    public final ug5.c d(k kVar) {
        int i16 = kVar.f2656d;
        k kVar2 = k.f2647g;
        if (i16 == 15) {
            return ug5.c.reverbSinger;
        }
        k kVar3 = k.f2647g;
        if (i16 == 9) {
            return ug5.c.reverbTheater;
        }
        k kVar4 = k.f2647g;
        if (i16 == 10) {
            return ug5.c.reverChurch;
        }
        k kVar5 = k.f2647g;
        if (i16 == 11) {
            return ug5.c.reverbConcertHall;
        }
        k kVar6 = k.f2647g;
        if (i16 == 12) {
            return ug5.c.reverbPianoRoom;
        }
        k kVar7 = k.f2647g;
        if (i16 == 13) {
            return ug5.c.reverbOriginalSound;
        }
        k kVar8 = k.f2647g;
        return i16 == 14 ? ug5.c.reverbCD : ug5.c.reverbRecordingStudio;
    }
}
