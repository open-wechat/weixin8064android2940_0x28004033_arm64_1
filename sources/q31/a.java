package q31;

import com.tencent.mm.plugin.ap.WVAPJNI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f332827a = false;

    /* renamed from: b, reason: collision with root package name */
    public long f332828b = 0;

    /* renamed from: c, reason: collision with root package name */
    public short f332829c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f332830d = 0;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f332831e = null;

    public synchronized byte[] a() {
        if (!this.f332827a) {
            return null;
        }
        try {
            int iNativeMixerGetMixedPCM = WVAPJNI.nativeMixerGetMixedPCM(this.f332828b, this.f332831e, this.f332829c);
            if (iNativeMixerGetMixedPCM <= 0) {
                m2.j("MicroMsg.GameLiveAudioMixer", "[hilive] getData " + iNativeMixerGetMixedPCM, null);
            }
            return this.f332831e;
        } catch (Exception e16) {
            m2.e("MicroMsg.GameLiveAudioMixer", "[hilive] nativeMixerGetMixedPCM Exception " + e16.getMessage(), null);
            return null;
        } catch (UnsatisfiedLinkError e17) {
            m2.e("MicroMsg.GameLiveAudioMixer", "[hilive] nativeMixerGetMixedPCM UnsatisfiedLinkError " + e17.getMessage(), null);
            return null;
        }
    }

    public synchronized boolean b(int i16, short s16) {
        int iNativeInitMixerFunc;
        try {
            try {
                try {
                    if (this.f332827a) {
                        iNativeInitMixerFunc = 0;
                    } else {
                        iNativeInitMixerFunc = WVAPJNI.nativeInitMixerFunc("libvoipCodec.so");
                        this.f332828b = WVAPJNI.nativeMixerInit(128, i16, 40);
                        this.f332827a = true;
                        this.f332829c = s16;
                        int i17 = 2 * (((s16 * i16) * 40) / 1000);
                        this.f332830d = i17;
                        this.f332831e = new byte[i17];
                    }
                    m2.j("MicroMsg.GameLiveAudioMixer", "[hilive] init outputSamplerate: " + i16 + " outputChannel: " + ((int) s16) + " outputSize: " + this.f332830d + " handle: " + this.f332828b + " code: " + iNativeInitMixerFunc, null);
                } catch (UnsatisfiedLinkError e16) {
                    m2.e("MicroMsg.GameLiveAudioMixer", e16.getMessage(), null);
                    return this.f332827a;
                }
            } catch (Exception e17) {
                m2.e("MicroMsg.GameLiveAudioMixer", e17.getMessage(), null);
                return this.f332827a;
            }
        } catch (Throwable unused) {
            return this.f332827a;
        }
        return this.f332827a;
    }

    public synchronized boolean c(short s16, short s17, int i16, byte[] bArr) {
        if (!this.f332827a) {
            return false;
        }
        try {
            try {
                WVAPJNI.nativeMixerInsertRawPCM(this.f332828b, (short) (((40 * i16) / 1000) << 1), s16, s17, i16, bArr);
            } catch (UnsatisfiedLinkError e16) {
                m2.e("MicroMsg.GameLiveAudioMixer", "[hilive] nativeMixerInsertRawPCM UnsatisfiedLinkError " + e16.getMessage(), null);
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.GameLiveAudioMixer", "[hilive] nativeMixerInsertRawPCM Exception " + e17.getMessage(), null);
        }
        return true;
    }
}
