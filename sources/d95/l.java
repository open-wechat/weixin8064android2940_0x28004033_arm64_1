package d95;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.Size;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class l extends MediaCodec.Callback implements q {

    /* renamed from: a */
    public final boolean f209328a;

    /* renamed from: b */
    public final b f209329b;

    /* renamed from: c */
    public final String f209330c;

    /* renamed from: d */
    public final i2 f209331d;

    /* renamed from: e */
    public Surface f209332e;

    /* renamed from: f */
    public r f209333f;

    /* renamed from: g */
    public int f209334g;

    /* renamed from: h */
    public final f95.a f209335h;

    /* renamed from: i */
    public boolean f209336i;

    /* renamed from: j */
    public Size f209337j;

    /* renamed from: k */
    public int f209338k;

    /* renamed from: l */
    public int f209339l;

    public l(boolean z16, b codecContext) {
        kotlin.jvm.internal.o.g(codecContext, "codecContext");
        this.f209328a = z16;
        this.f209329b = codecContext;
        this.f209330c = "MicroMsg.HW.HWCodecImpl-enc" + z16 + '-' + hashCode();
        this.f209331d = h3.a(f.f209322a);
        this.f209334g = 8;
        this.f209335h = new f95.a();
        this.f209336i = true;
        this.f209337j = new Size(0, 0);
    }

    public final void a() {
        Object objM311constructorimpl;
        String str = this.f209330c;
        m2.j(str, "releaseCodec", null);
        try {
            Result.Companion companion = Result.INSTANCE;
            r rVar = this.f209333f;
            if (rVar != null) {
                if (this.f209328a) {
                    this.f209332e = null;
                }
                ((s) rVar).f209342a.stop();
                ((s) rVar).f209342a.release();
            }
            this.f209333f = null;
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n(str, thM314exceptionOrNullimpl, "codec call error", new Object[0]);
            String message = thM314exceptionOrNullimpl.getMessage();
            c(message != null ? message : "codec call error");
        }
        Result.m317isFailureimpl(objM311constructorimpl);
    }

    public void b(int i16) {
        if (!this.f209328a) {
            throw new IllegalStateException("encode use only");
        }
        m2.j(this.f209330c, "setDynFpsNum() called with: fps = " + i16, null);
        this.f209338k = i16;
    }

    public final void c(String str) {
        m2.e(this.f209330c, "setErrorState: " + str, null);
        e(new e(str));
    }

    public void d(Bundle bundle) {
        Object objM311constructorimpl;
        f0 f0Var;
        try {
            Result.Companion companion = Result.INSTANCE;
            r rVar = this.f209333f;
            if (rVar != null) {
                ((s) rVar).f209342a.setParameters(bundle);
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n(this.f209330c, thM314exceptionOrNullimpl, "codec call error", new Object[0]);
        }
        Result.m317isFailureimpl(objM311constructorimpl);
    }

    public final void e(j jVar) {
        i2 i2Var = this.f209331d;
        j jVar2 = (j) ((g3) i2Var).getValue();
        ((g3) i2Var).i(jVar);
        m2.j(this.f209330c, "setState: set state from " + jVar2 + " to " + jVar + " success true", null);
    }

    public void f() {
        Object objM311constructorimpl;
        Object objM311constructorimpl2;
        Object objM311constructorimpl3;
        String str = this.f209330c;
        m2.j(str, "startWorking: ", null);
        b bVar = this.f209329b;
        a aVarA = bVar.f209319b.a(this.f209336i);
        if (aVarA == null) {
            c("startWorking: get initial config error");
            return;
        }
        MediaFormat mediaFormat = aVarA.f209317c;
        this.f209334g = this.f209336i ? 8 : 1;
        a();
        try {
            Result.Companion companion = Result.INSTANCE;
            r rVarA = ((c) bVar.f209318a).a(aVarA);
            f0 f0Var = f0.f319900a;
            if (rVarA == null) {
                c("startWorking: create codec error");
            } else {
                m2.j(str, "startWorking: create codec successful", null);
                ((s) rVarA).f209342a.setCallback(this, bVar.f209319b.b());
                ((s) rVarA).f209342a.configure(mediaFormat, this.f209332e, (MediaCrypto) null, bVar.f209319b.c());
                m2.j(str, "startWorking: codec configured surface " + this.f209332e, null);
                if (this.f209328a) {
                    try {
                        Surface surfaceCreateInputSurface = ((s) rVarA).f209342a.createInputSurface();
                        kotlin.jvm.internal.o.f(surfaceCreateInputSurface, "createInputSurface(...)");
                        objM311constructorimpl2 = Result.m311constructorimpl(surfaceCreateInputSurface);
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM311constructorimpl2 = Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                    Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl2);
                    if (thM314exceptionOrNullimpl != null) {
                        m2.n(str, thM314exceptionOrNullimpl, "codec call error", new Object[0]);
                        String message = thM314exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "codec call error";
                        }
                        c(message);
                    }
                    if (Result.m317isFailureimpl(objM311constructorimpl2)) {
                        objM311constructorimpl2 = null;
                    }
                    this.f209332e = (Surface) objM311constructorimpl2;
                    if (mediaFormat.containsKey("width") && mediaFormat.containsKey("height")) {
                        int integer = mediaFormat.getInteger("width");
                        int integer2 = mediaFormat.getInteger("height");
                        if (mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-right")) {
                            integer = (mediaFormat.getInteger("crop-right") + 1) - mediaFormat.getInteger("crop-left");
                        }
                        if (mediaFormat.containsKey("crop-top") && mediaFormat.containsKey("crop-bottom")) {
                            integer2 = (mediaFormat.getInteger("crop-bottom") + 1) - mediaFormat.getInteger("crop-top");
                        }
                        this.f209337j = new Size(integer, integer2);
                        m2.j(str, "startWorking: set encoder width " + integer + " height " + integer2, null);
                    }
                    m2.j(str, "startWorking: encode surface created", null);
                }
                e(new d(aVarA));
                this.f209333f = rVarA;
                try {
                    ((s) rVarA).f209342a.start();
                    objM311constructorimpl3 = Result.m311constructorimpl(f0Var);
                } catch (Throwable th7) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM311constructorimpl3 = Result.m311constructorimpl(ResultKt.createFailure(th7));
                }
                Throwable thM314exceptionOrNullimpl2 = Result.m314exceptionOrNullimpl(objM311constructorimpl3);
                if (thM314exceptionOrNullimpl2 != null) {
                    m2.n(str, thM314exceptionOrNullimpl2, "codec call error", new Object[0]);
                    String message2 = thM314exceptionOrNullimpl2.getMessage();
                    if (message2 == null) {
                        message2 = "codec call error";
                    }
                    c(message2);
                }
                Result.m317isFailureimpl(objM311constructorimpl3);
                j jVar = (j) ((g3) this.f209331d).getValue();
                m2.j(str, "startWorking: codec start working, curState " + jVar, null);
                if (jVar instanceof d) {
                    e(i.f209325a);
                } else {
                    c(jVar + " not allow to start");
                }
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th8) {
            Result.Companion companion4 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th8));
        }
        Throwable thM314exceptionOrNullimpl3 = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl3 != null) {
            m2.n(str, thM314exceptionOrNullimpl3, "codec call error", new Object[0]);
            String message3 = thM314exceptionOrNullimpl3.getMessage();
            c(message3 != null ? message3 : "codec call error");
        }
        Result.m317isFailureimpl(objM311constructorimpl);
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec codec, MediaCodec.CodecException e16) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(e16, "e");
        String message = e16.getMessage();
        if (message == null) {
            message = "on codec error";
        }
        c(message);
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec codec, int i16) {
        Object objM311constructorimpl;
        String str = this.f209330c;
        kotlin.jvm.internal.o.g(codec, "codec");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (i16 >= 0) {
                ByteBuffer inputBuffer = codec.getInputBuffer(i16);
                if (inputBuffer == null) {
                    return;
                } else {
                    this.f209329b.f209320c.b(inputBuffer, new k(codec, i16));
                }
            } else {
                m2.j(str, "input buffer error", null);
            }
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n(str, thM314exceptionOrNullimpl, "codec call error", new Object[0]);
            String message = thM314exceptionOrNullimpl.getMessage();
            c(message != null ? message : "codec call error");
        }
        Result.m317isFailureimpl(objM311constructorimpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x009b A[Catch: all -> 0x00bd, TryCatch #0 {all -> 0x00bd, blocks: (B:46:0x0011, B:51:0x001d, B:54:0x0024, B:56:0x0032, B:58:0x003b, B:59:0x003d, B:61:0x0042, B:63:0x0047, B:75:0x00b6, B:64:0x0077, B:68:0x0080, B:70:0x0084, B:72:0x0093, B:73:0x009b, B:74:0x00a4), top: B:84:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ce  */
    @Override // android.media.MediaCodec.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onOutputBufferAvailable(android.media.MediaCodec r10, int r11, android.media.MediaCodec.BufferInfo r12) {
        /*
            r9 = this;
            java.lang.String r0 = r9.f209330c
            java.lang.String r1 = "onOutputBufferAvailable: reqI, cur "
            java.lang.String r2 = "onOutputBufferAvailable "
            java.lang.String r3 = "codec"
            kotlin.jvm.internal.o.g(r10, r3)
            java.lang.String r3 = "info"
            kotlin.jvm.internal.o.g(r12, r3)
            r3 = 0
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            r4 = 0
            if (r11 < 0) goto La4
            d95.b r2 = r9.f209329b
            boolean r5 = r9.f209328a
            r6 = 1
            if (r5 == 0) goto L77
            java.nio.ByteBuffer r5 = r10.getOutputBuffer(r11)     // Catch: java.lang.Throwable -> Lbd
            if (r5 != 0) goto L24
            return
        L24:
            d95.p r2 = r2.f209320c     // Catch: java.lang.Throwable -> Lbd
            r2.a(r5, r12)     // Catch: java.lang.Throwable -> Lbd
            long r7 = r12.presentationTimeUs     // Catch: java.lang.Throwable -> Lbd
            r10.releaseOutputBuffer(r11, r7)     // Catch: java.lang.Throwable -> Lbd
            int r10 = r9.f209338k     // Catch: java.lang.Throwable -> Lbd
            if (r10 <= 0) goto Lb6
            int r11 = r9.f209339l     // Catch: java.lang.Throwable -> Lbd
            int r11 = r11 + r6
            r9.f209339l = r11     // Catch: java.lang.Throwable -> Lbd
            int r11 = r12.flags     // Catch: java.lang.Throwable -> Lbd
            if (r11 != r6) goto L3d
            r9.f209339l = r3     // Catch: java.lang.Throwable -> Lbd
        L3d:
            int r11 = r9.f209339l     // Catch: java.lang.Throwable -> Lbd
            int r11 = r11 - r10
            if (r11 <= 0) goto Lb6
            int r10 = r10 / 10
            int r11 = r11 % r10
            if (r11 != 0) goto Lb6
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbd
            r10.<init>(r1)     // Catch: java.lang.Throwable -> Lbd
            int r11 = r9.f209339l     // Catch: java.lang.Throwable -> Lbd
            r10.append(r11)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r11 = ", dynFps "
            r10.append(r11)     // Catch: java.lang.Throwable -> Lbd
            int r11 = r9.f209338k     // Catch: java.lang.Throwable -> Lbd
            r10.append(r11)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> Lbd
            com.tencent.mm.sdk.platformtools.m2.j(r0, r10, r4)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r10 = "requestIFrame"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r10, r4)     // Catch: java.lang.Throwable -> Lbd
            android.os.Bundle r10 = new android.os.Bundle     // Catch: java.lang.Throwable -> Lbd
            r10.<init>()     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r11 = "request-sync"
            r10.putInt(r11, r3)     // Catch: java.lang.Throwable -> Lbd
            r9.d(r10)     // Catch: java.lang.Throwable -> Lbd
            goto Lb6
        L77:
            java.nio.ByteBuffer r1 = r10.getOutputBuffer(r11)     // Catch: java.lang.Throwable -> Lbd
            if (r1 != 0) goto L7e
            return
        L7e:
            if (r5 == 0) goto L9b
            int r4 = r9.f209334g     // Catch: java.lang.Throwable -> Lbd
            if (r4 == r6) goto L9b
            int r4 = r12.size     // Catch: java.lang.Throwable -> Lbd
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> Lbd
            r1.get(r4)     // Catch: java.lang.Throwable -> Lbd
            f95.a r5 = r9.f209335h     // Catch: java.lang.Throwable -> Lbd
            boolean r4 = r5.a(r4)     // Catch: java.lang.Throwable -> Lbd
            if (r4 == 0) goto L9b
            r9.f209336i = r3     // Catch: java.lang.Throwable -> Lbd
            d95.h r10 = d95.h.f209324a     // Catch: java.lang.Throwable -> Lbd
            r9.e(r10)     // Catch: java.lang.Throwable -> Lbd
            goto Lb6
        L9b:
            d95.p r2 = r2.f209320c     // Catch: java.lang.Throwable -> Lbd
            r2.a(r1, r12)     // Catch: java.lang.Throwable -> Lbd
            r10.releaseOutputBuffer(r11, r6)     // Catch: java.lang.Throwable -> Lbd
            goto Lb6
        La4:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbd
            r12.<init>(r2)     // Catch: java.lang.Throwable -> Lbd
            r12.append(r11)     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> Lbd
            com.tencent.mm.sdk.platformtools.m2.s(r0, r12, r4)     // Catch: java.lang.Throwable -> Lbd
            r10.releaseOutputBuffer(r11, r3)     // Catch: java.lang.Throwable -> Lbd
        Lb6:
            oh5.f0 r10 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> Lbd
            goto Lc8
        Lbd:
            r10 = move-exception
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        Lc8:
            java.lang.Throwable r11 = kotlin.Result.m314exceptionOrNullimpl(r10)
            if (r11 == 0) goto Ld5
            java.lang.String r12 = "codec call error"
            java.lang.Object[] r1 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r11, r12, r1)
        Ld5:
            kotlin.Result.m317isFailureimpl(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d95.l.onOutputBufferAvailable(android.media.MediaCodec, int, android.media.MediaCodec$BufferInfo):void");
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(format, "format");
        m2.j(this.f209330c, "onOutputFormatChanged " + format, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            this.f209337j = new Size(format.getInteger("width"), format.getInteger("height"));
            Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }
}
