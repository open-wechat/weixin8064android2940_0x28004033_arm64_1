package im0;

import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import vn.i1;
import wk5.i0;

/* loaded from: classes13.dex */
public final class o extends g {
    public volatile boolean A;

    /* renamed from: x */
    public final String f270914x;

    /* renamed from: y */
    public final HandlerThread f270915y;

    /* renamed from: z */
    public boolean f270916z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(long j16, long j17, km0.a mediaExtractorWrapper, Surface surface, int i16, boolean z16, di5.l lVar) {
        super(j16, j17, mediaExtractorWrapper, surface, i16, z16);
        kotlin.jvm.internal.o.g(mediaExtractorWrapper, "mediaExtractorWrapper");
        this.f270914x = "MicroMsg.MediaCodecTransDecoderAsync";
        int i17 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("MediaCodecTransDecoderAsync_decodeThread", 5);
        this.f270915y = handlerThreadA;
        n nVar = new n(this, mediaExtractorWrapper);
        try {
            this.f270880g = mediaExtractorWrapper.f291470e;
            String strB = mediaExtractorWrapper.b();
            if (i0.n("video/dolby-vision", strB, true) && !h63.e.f()) {
                strB = "video/hevc";
            }
            this.f270879f = i1.c(strB);
            m2.j("MicroMsg.MediaCodecTransDecoderAsync", "mediaExtractorWrapper.getVideoMIME() :" + mediaExtractorWrapper.b(), null);
            if (eo.h.c(23)) {
                handlerThreadA.start();
                Handler handler = new Handler(handlerThreadA.getLooper());
                i1 i1Var = this.f270879f;
                kotlin.jvm.internal.o.d(i1Var);
                i1Var.f384831a.setCallback(nVar, handler);
            } else {
                i1 i1Var2 = this.f270879f;
                kotlin.jvm.internal.o.d(i1Var2);
                i1Var2.f384831a.setCallback(nVar);
            }
            i1 i1Var3 = this.f270879f;
            kotlin.jvm.internal.o.d(i1Var3);
            i1Var3.a(this.f270880g, surface, null, 0);
            if (lVar != null) {
                lVar.invoke(this);
            }
        } catch (Exception e16) {
            m2.n(this.f270914x, e16, "create decoder error:" + e16.getMessage(), new Object[0]);
            throw new IllegalStateException("init decoder error");
        }
    }

    @Override // im0.g
    public void c() {
        super.c();
        try {
            this.f270915y.quit();
        } catch (Exception e16) {
            m2.n(this.f270914x, e16, "releaseDecoder error:" + e16.getMessage(), new Object[0]);
        }
    }

    @Override // im0.g
    public void e() {
        try {
            i1 i1Var = this.f270879f;
            kotlin.jvm.internal.o.d(i1Var);
            i1Var.x();
        } catch (Exception e16) {
            m2.n(this.f270914x, e16, "startDecode error", new Object[0]);
        }
    }
}
