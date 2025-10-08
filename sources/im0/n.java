package im0;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import vn.i1;

/* loaded from: classes13.dex */
public final class n extends MediaCodec.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f270912a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ km0.a f270913b;

    public n(o oVar, km0.a aVar) {
        this.f270912a = oVar;
        this.f270913b = aVar;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec codec, MediaCodec.CodecException e16) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(e16, "e");
        o oVar = this.f270912a;
        m2.e(oVar.f270914x, "onError, codec:" + codec + ", " + e16.isRecoverable() + ' ' + e16.isTransient() + ' ' + e16.getDiagnosticInfo(), null);
        if (oVar.f270892s) {
            m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxDecodeFrameFailedAsyncOnError", null);
            g0.INSTANCE.B(986L, 80L, 1L);
        }
        if (e16.isRecoverable() || e16.isTransient()) {
            return;
        }
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxDecodeFrameFailedAsyncOnErrorStop", null);
        g0.INSTANCE.B(986L, 80L, 1L);
        oVar.c();
        di5.a aVar = oVar.f270884k;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec codec, int i16) {
        kotlin.jvm.internal.o.g(codec, "codec");
        m2.j(this.f270912a.f270914x, "onInputBufferAvailable, index:" + i16, null);
        if (i16 >= 0) {
            try {
                ByteBuffer inputBuffer = codec.getInputBuffer(i16);
                kotlin.jvm.internal.o.e(inputBuffer, "null cannot be cast to non-null type java.nio.ByteBuffer");
                inputBuffer.clear();
                if (!km0.a.c(this.f270913b, inputBuffer, 0, 2, null)) {
                    m2.j(this.f270912a.f270914x, "read sample end", null);
                    this.f270912a.A = true;
                    i1 i1Var = this.f270912a.f270879f;
                    kotlin.jvm.internal.o.d(i1Var);
                    i1Var.p(i16, 0, 0, 0L, 4);
                    return;
                }
                long jA = this.f270913b.a();
                int i17 = this.f270913b.f291474i;
                m2.j(this.f270912a.f270914x, "input sampleTime:" + jA + ", sampleSize:" + i17, null);
                inputBuffer.position(0);
                i1 i1Var2 = this.f270912a.f270879f;
                kotlin.jvm.internal.o.d(i1Var2);
                i1Var2.p(i16, 0, i17, jA, 0);
            } catch (Exception e16) {
                m2.n(this.f270912a.f270914x, e16, "onInputBufferAvailable error", new Object[0]);
                if (this.f270912a.f270892s) {
                    m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxDecodeFrameFailed", null);
                    g0.INSTANCE.B(986L, 76L, 1L);
                }
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec codec, int i16, MediaCodec.BufferInfo bufferInfo) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(bufferInfo, "bufferInfo");
        m2.j(this.f270912a.f270914x, "onOutputBufferAvailable, index:" + i16 + ", bufferInfo:" + bufferInfo + " size:" + bufferInfo.size + ", isFinished:" + this.f270912a.f270888o, null);
        try {
            if (i16 < 0) {
                i1 i1Var = this.f270912a.f270879f;
                kotlin.jvm.internal.o.d(i1Var);
                i1Var.s(i16, false);
                return;
            }
            long j16 = bufferInfo.presentationTimeUs;
            m2.j(this.f270912a.f270914x, "presentationTimeUs : " + j16, null);
            o oVar = this.f270912a;
            long j17 = (long) 1000;
            if (j16 < oVar.f270874a * j17 && (bufferInfo.flags & 4) == 0) {
                i1 i1Var2 = oVar.f270879f;
                kotlin.jvm.internal.o.d(i1Var2);
                i1Var2.s(i16, false);
                m2.j(this.f270912a.f270914x, "decoder pts: " + j16 + ", not reach start: " + (this.f270912a.f270874a * j17), null);
                return;
            }
            oVar.b(i16, bufferInfo);
            o oVar2 = this.f270912a;
            long j18 = oVar2.f270875b * j17;
            if (j18 != 1 && j16 >= j18) {
                m2.e(oVar2.f270914x, "exceed endTimeMs", null);
                o oVar3 = this.f270912a;
                m2.j(oVar3.f270914x, "onDecodeEnd ", null);
                if (!oVar3.f270916z) {
                    di5.a aVar = oVar3.f270882i;
                    if (aVar != null) {
                        aVar.invoke();
                    }
                    oVar3.f270916z = true;
                }
                this.f270912a.c();
                return;
            }
            if ((bufferInfo.flags & 4) != 0 || oVar2.A) {
                m2.j(this.f270912a.f270914x, "receive eos!", null);
                o oVar4 = this.f270912a;
                m2.j(oVar4.f270914x, "onDecodeEnd ", null);
                if (!oVar4.f270916z) {
                    di5.a aVar2 = oVar4.f270882i;
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                    oVar4.f270916z = true;
                }
                this.f270912a.c();
            }
        } catch (Exception e16) {
            m2.n(this.f270912a.f270914x, e16, "onOutputBufferAvailable error", new Object[0]);
            if (this.f270912a.f270892s) {
                m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxDecodeFrameFailed", null);
                g0.INSTANCE.B(986L, 76L, 1L);
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
        di5.l lVar;
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(format, "format");
        o oVar = this.f270912a;
        oVar.f270880g = format;
        m2.j(oVar.f270914x, "decoder output format changed: " + oVar.f270880g, null);
        MediaFormat mediaFormat = oVar.f270880g;
        if (mediaFormat == null || (lVar = oVar.f270883j) == null) {
            return;
        }
        lVar.invoke(mediaFormat);
    }
}
