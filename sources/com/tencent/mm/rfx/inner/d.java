package com.tencent.mm.rfx.inner;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RfxHardwareDecoder f181760d;

    public d(RfxHardwareDecoder rfxHardwareDecoder) {
        this.f181760d = rfxHardwareDecoder;
    }

    @Override // java.lang.Runnable
    public void run() {
        RfxHardwareDecoder rfxHardwareDecoder = this.f181760d;
        try {
            rfxHardwareDecoder.decoder.stop();
        } catch (Exception unused) {
        }
        try {
            rfxHardwareDecoder.decoder.release();
        } catch (Exception unused2) {
        }
        rfxHardwareDecoder.decoder = null;
        rfxHardwareDecoder.videoSurface.release();
    }
}
