package com.tencent.mm.rfx.inner;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;

/* loaded from: classes13.dex */
public final class c implements i {

    /* renamed from: d */
    public MediaCodec f181755d;

    /* renamed from: e */
    public long f181756e;

    /* renamed from: f */
    public final /* synthetic */ MediaFormat f181757f;

    /* renamed from: g */
    public final /* synthetic */ RfxVideoSurface f181758g;

    /* renamed from: h */
    public final /* synthetic */ MediaCodec[] f181759h;

    public c(MediaFormat mediaFormat, RfxVideoSurface rfxVideoSurface, MediaCodec[] mediaCodecArr) {
        this.f181757f = mediaFormat;
        this.f181758g = rfxVideoSurface;
        this.f181759h = mediaCodecArr;
    }

    public void b(boolean z16) {
        if (z16 && this.f181755d != null) {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.f181756e;
            try {
                this.f181755d.stop();
            } catch (Exception unused) {
            }
            try {
                this.f181755d.release();
            } catch (Exception unused2) {
            }
            this.f181755d = null;
            this.f181758g.release();
            new RuntimeException("init decoder timeout. cost: " + jUptimeMillis + "ms");
        }
        if (!z16) {
            this.f181759h[0] = this.f181755d;
        }
        RfxHardwareDecoder.decoderThreadCount.getAndDecrement();
    }

    @Override // java.lang.Runnable
    public void run() {
        RfxVideoSurface rfxVideoSurface = this.f181758g;
        MediaFormat mediaFormat = this.f181757f;
        this.f181756e = SystemClock.uptimeMillis();
        try {
            MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(mediaFormat.getString("mime"));
            this.f181755d = mediaCodecCreateDecoderByType;
            mediaCodecCreateDecoderByType.configure(mediaFormat, rfxVideoSurface.getOutputSurface(), (MediaCrypto) null, 0);
            this.f181755d.start();
        } catch (Exception unused) {
            MediaCodec mediaCodec = this.f181755d;
            if (mediaCodec != null) {
                mediaCodec.release();
                this.f181755d = null;
                rfxVideoSurface.release();
            }
        }
    }
}
