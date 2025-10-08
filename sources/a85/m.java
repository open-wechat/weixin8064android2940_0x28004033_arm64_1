package a85;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.Size;
import android.view.Surface;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.h3;
import kotlinx.coroutines.flow.i2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class m extends MediaCodec.Callback implements r {

    /* renamed from: a */
    public final boolean f1610a;

    /* renamed from: b */
    public final b f1611b;

    /* renamed from: c */
    public final String f1612c;

    /* renamed from: d */
    public final i2 f1613d;

    /* renamed from: e */
    public Surface f1614e;

    /* renamed from: f */
    public t f1615f;

    /* renamed from: g */
    public int f1616g;

    /* renamed from: h */
    public final c85.a f1617h;

    /* renamed from: i */
    public boolean f1618i;

    /* renamed from: j */
    public Size f1619j;

    /* renamed from: k */
    public int f1620k;

    /* renamed from: l */
    public int f1621l;

    public m(boolean z16, b codecContext) {
        kotlin.jvm.internal.o.g(codecContext, "codecContext");
        this.f1610a = z16;
        this.f1611b = codecContext;
        this.f1612c = "MicroMsg.HW.HWCodecImpl-enc" + z16 + '-' + hashCode();
        this.f1613d = h3.a(f.f1601a);
        this.f1616g = 8;
        this.f1617h = new c85.a();
        this.f1618i = true;
        this.f1619j = new Size(0, 0);
    }

    public final void a() {
        Object objM311constructorimpl;
        String tag = this.f1612c;
        kotlin.jvm.internal.o.g(tag, "tag");
        n85.c.f309425a.i(tag, "releaseCodec", new Object[0]);
        try {
            Result.Companion companion = Result.INSTANCE;
            t tVar = this.f1615f;
            if (tVar != null) {
                if (this.f1610a) {
                    this.f1614e = null;
                }
                ((u) tVar).f1626a.stop();
                ((u) tVar).f1626a.release();
            }
            this.f1615f = null;
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            n85.c.f309425a.printErrStackTrace(tag, thM314exceptionOrNullimpl, "codec call error", new Object[0]);
            String message = thM314exceptionOrNullimpl.getMessage();
            d(message != null ? message : "codec call error");
        }
        Result.m317isFailureimpl(objM311constructorimpl);
    }

    public void b() {
        String tag = this.f1612c;
        kotlin.jvm.internal.o.g(tag, "tag");
        n85.c.f309425a.i(tag, "requestIFrame", new Object[0]);
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        e(bundle);
    }

    public void c(int i16) {
        if (!this.f1610a) {
            throw new IllegalStateException("encode use only");
        }
        String tag = this.f1612c;
        kotlin.jvm.internal.o.g(tag, "tag");
        n85.c.f309425a.i(tag, "setDynFpsNum() called with: fps = " + i16, new Object[0]);
        this.f1620k = i16;
    }

    public final void d(String str) {
        String tag = this.f1612c;
        kotlin.jvm.internal.o.g(tag, "tag");
        n85.c.f309425a.e(tag, "setErrorState: " + str, new Object[0]);
        f(new e(str));
    }

    public void e(Bundle bundle) {
        Object objM311constructorimpl;
        f0 f0Var;
        try {
            Result.Companion companion = Result.INSTANCE;
            t tVar = this.f1615f;
            if (tVar != null) {
                ((u) tVar).f1626a.setParameters(bundle);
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
            String tag = this.f1612c;
            kotlin.jvm.internal.o.g(tag, "tag");
            n85.c.f309425a.printErrStackTrace(tag, thM314exceptionOrNullimpl, "codec call error", new Object[0]);
        }
        Result.m317isFailureimpl(objM311constructorimpl);
    }

    public final void f(j jVar) {
        i2 i2Var = this.f1613d;
        j jVar2 = (j) ((g3) i2Var).getValue();
        ((g3) i2Var).i(jVar);
        String tag = this.f1612c;
        kotlin.jvm.internal.o.g(tag, "tag");
        n85.c.f309425a.i(tag, "setState: set state from " + jVar2 + " to " + jVar + " success true", new Object[0]);
    }

    public void g() {
        Object objM311constructorimpl;
        Object objM311constructorimpl2;
        Object objM311constructorimpl3;
        String tag = this.f1612c;
        kotlin.jvm.internal.o.g(tag, "tag");
        n85.c.f309425a.i(tag, "startWorking: ", new Object[0]);
        b bVar = this.f1611b;
        a aVarA = bVar.f1598b.a(this.f1618i);
        if (aVarA == null) {
            d("startWorking: get initial config error");
            return;
        }
        MediaFormat mediaFormat = aVarA.f1596c;
        this.f1616g = this.f1618i ? 8 : 1;
        a();
        try {
            Result.Companion companion = Result.INSTANCE;
            t tVarA = ((c) bVar.f1597a).a(aVarA);
            f0 f0Var = f0.f319900a;
            if (tVarA == null) {
                d("startWorking: create codec error");
            } else {
                kotlin.jvm.internal.o.g(tag, "tag");
                n85.c.f309425a.i(tag, "startWorking: create codec successful", new Object[0]);
                ((u) tVarA).f1626a.setCallback(this, bVar.f1598b.b());
                Object obj = null;
                ((u) tVarA).f1626a.configure(mediaFormat, this.f1614e, (MediaCrypto) null, bVar.f1598b.c());
                String str = "startWorking: codec configured surface " + this.f1614e;
                kotlin.jvm.internal.o.g(tag, "tag");
                n85.c.f309425a.i(tag, str, new Object[0]);
                if (this.f1610a) {
                    try {
                        Surface surfaceCreateInputSurface = ((u) tVarA).f1626a.createInputSurface();
                        kotlin.jvm.internal.o.f(surfaceCreateInputSurface, "createInputSurface(...)");
                        objM311constructorimpl2 = Result.m311constructorimpl(surfaceCreateInputSurface);
                    } catch (Throwable th6) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM311constructorimpl2 = Result.m311constructorimpl(ResultKt.createFailure(th6));
                    }
                    Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl2);
                    if (thM314exceptionOrNullimpl != null) {
                        kotlin.jvm.internal.o.g(tag, "tag");
                        n85.c.f309425a.printErrStackTrace(tag, thM314exceptionOrNullimpl, "codec call error", new Object[0]);
                        String message = thM314exceptionOrNullimpl.getMessage();
                        if (message == null) {
                            message = "codec call error";
                        }
                        d(message);
                    }
                    if (!Result.m317isFailureimpl(objM311constructorimpl2)) {
                        obj = objM311constructorimpl2;
                    }
                    this.f1614e = (Surface) obj;
                    if (mediaFormat.containsKey("width") && mediaFormat.containsKey("height")) {
                        int integer = mediaFormat.getInteger("width");
                        int integer2 = mediaFormat.getInteger("height");
                        if (mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-right")) {
                            integer = (mediaFormat.getInteger("crop-right") + 1) - mediaFormat.getInteger("crop-left");
                        }
                        if (mediaFormat.containsKey("crop-top") && mediaFormat.containsKey("crop-bottom")) {
                            integer2 = (mediaFormat.getInteger("crop-bottom") + 1) - mediaFormat.getInteger("crop-top");
                        }
                        this.f1619j = new Size(integer, integer2);
                        kotlin.jvm.internal.o.g(tag, "tag");
                        n85.c.f309425a.i(tag, "startWorking: set encoder width " + integer + " height " + integer2, new Object[0]);
                    }
                    kotlin.jvm.internal.o.g(tag, "tag");
                    n85.c.f309425a.i(tag, "startWorking: encode surface created", new Object[0]);
                }
                f(new d(aVarA));
                this.f1615f = tVarA;
                try {
                    ((u) tVarA).f1626a.start();
                    objM311constructorimpl3 = Result.m311constructorimpl(f0Var);
                } catch (Throwable th7) {
                    Result.Companion companion3 = Result.INSTANCE;
                    objM311constructorimpl3 = Result.m311constructorimpl(ResultKt.createFailure(th7));
                }
                Throwable thM314exceptionOrNullimpl2 = Result.m314exceptionOrNullimpl(objM311constructorimpl3);
                if (thM314exceptionOrNullimpl2 != null) {
                    kotlin.jvm.internal.o.g(tag, "tag");
                    n85.c.f309425a.printErrStackTrace(tag, thM314exceptionOrNullimpl2, "codec call error", new Object[0]);
                    String message2 = thM314exceptionOrNullimpl2.getMessage();
                    if (message2 == null) {
                        message2 = "codec call error";
                    }
                    d(message2);
                }
                Result.m317isFailureimpl(objM311constructorimpl3);
                j jVar = (j) ((g3) this.f1613d).getValue();
                kotlin.jvm.internal.o.g(tag, "tag");
                n85.c.f309425a.i(tag, "startWorking: codec start working, curState " + jVar, new Object[0]);
                if (jVar instanceof d) {
                    f(i.f1604a);
                } else {
                    d(jVar + " not allow to start");
                }
            }
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th8) {
            Result.Companion companion4 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th8));
        }
        Throwable thM314exceptionOrNullimpl3 = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl3 != null) {
            kotlin.jvm.internal.o.g(tag, "tag");
            n85.c.f309425a.printErrStackTrace(tag, thM314exceptionOrNullimpl3, "codec call error", new Object[0]);
            String message3 = thM314exceptionOrNullimpl3.getMessage();
            d(message3 != null ? message3 : "codec call error");
        }
        Result.m317isFailureimpl(objM311constructorimpl);
    }

    public void h() {
        String tag = this.f1612c;
        kotlin.jvm.internal.o.g(tag, "tag");
        n85.c.f309425a.i(tag, "stopWorking", new Object[0]);
        a();
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec codec, MediaCodec.CodecException e16) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(e16, "e");
        String message = e16.getMessage();
        if (message == null) {
            message = "on codec error";
        }
        d(message);
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec codec, int i16) {
        Object objM311constructorimpl;
        String tag = this.f1612c;
        kotlin.jvm.internal.o.g(codec, "codec");
        try {
            Result.Companion companion = Result.INSTANCE;
            if (i16 >= 0) {
                ByteBuffer inputBuffer = codec.getInputBuffer(i16);
                if (inputBuffer == null) {
                    return;
                } else {
                    this.f1611b.f1599c.b(inputBuffer, new l(codec, i16));
                }
            } else {
                kotlin.jvm.internal.o.g(tag, "tag");
                n85.c.f309425a.i(tag, "input buffer error", new Object[0]);
            }
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            kotlin.jvm.internal.o.g(tag, "tag");
            n85.c.f309425a.printErrStackTrace(tag, thM314exceptionOrNullimpl, "codec call error", new Object[0]);
            String message = thM314exceptionOrNullimpl.getMessage();
            d(message != null ? message : "codec call error");
        }
        Result.m317isFailureimpl(objM311constructorimpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0099 A[Catch: all -> 0x00c6, TryCatch #0 {all -> 0x00c6, blocks: (B:45:0x0014, B:49:0x001f, B:52:0x0026, B:54:0x0034, B:56:0x003d, B:57:0x003f, B:59:0x0045, B:61:0x004b, B:73:0x00bf, B:62:0x0075, B:66:0x007e, B:68:0x0082, B:70:0x0091, B:71:0x0099, B:72:0x00a2), top: B:82:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    @Override // android.media.MediaCodec.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onOutputBufferAvailable(android.media.MediaCodec r10, int r11, android.media.MediaCodec.BufferInfo r12) {
        /*
            r9 = this;
            java.lang.String r0 = "tag"
            java.lang.String r1 = r9.f1612c
            java.lang.String r2 = "onOutputBufferAvailable: reqI, cur "
            java.lang.String r3 = "onOutputBufferAvailable "
            java.lang.String r4 = "codec"
            kotlin.jvm.internal.o.g(r10, r4)
            java.lang.String r4 = "info"
            kotlin.jvm.internal.o.g(r12, r4)
            r4 = 0
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Lc6
            if (r11 < 0) goto La2
            a85.b r3 = r9.f1611b
            boolean r5 = r9.f1610a
            r6 = 1
            if (r5 == 0) goto L75
            java.nio.ByteBuffer r5 = r10.getOutputBuffer(r11)     // Catch: java.lang.Throwable -> Lc6
            if (r5 != 0) goto L26
            return
        L26:
            a85.q r3 = r3.f1599c     // Catch: java.lang.Throwable -> Lc6
            r3.a(r5, r12)     // Catch: java.lang.Throwable -> Lc6
            long r7 = r12.presentationTimeUs     // Catch: java.lang.Throwable -> Lc6
            r10.releaseOutputBuffer(r11, r7)     // Catch: java.lang.Throwable -> Lc6
            int r10 = r9.f1620k     // Catch: java.lang.Throwable -> Lc6
            if (r10 <= 0) goto Lbf
            int r11 = r9.f1621l     // Catch: java.lang.Throwable -> Lc6
            int r11 = r11 + r6
            r9.f1621l = r11     // Catch: java.lang.Throwable -> Lc6
            int r11 = r12.flags     // Catch: java.lang.Throwable -> Lc6
            if (r11 != r6) goto L3f
            r9.f1621l = r4     // Catch: java.lang.Throwable -> Lc6
        L3f:
            int r11 = r9.f1621l     // Catch: java.lang.Throwable -> Lc6
            int r12 = r11 - r10
            if (r12 <= 0) goto Lbf
            int r11 = r11 - r10
            int r10 = r10 / 10
            int r11 = r11 % r10
            if (r11 != 0) goto Lbf
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc6
            r10.<init>(r2)     // Catch: java.lang.Throwable -> Lc6
            int r11 = r9.f1621l     // Catch: java.lang.Throwable -> Lc6
            r10.append(r11)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r11 = ", dynFps "
            r10.append(r11)     // Catch: java.lang.Throwable -> Lc6
            int r11 = r9.f1620k     // Catch: java.lang.Throwable -> Lc6
            r10.append(r11)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object[] r11 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lc6
            kotlin.jvm.internal.o.g(r1, r0)     // Catch: java.lang.Throwable -> Lc6
            n85.a r12 = n85.c.f309425a     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object[] r11 = new java.lang.Object[]{r11}     // Catch: java.lang.Throwable -> Lc6
            r12.i(r1, r10, r11)     // Catch: java.lang.Throwable -> Lc6
            r9.b()     // Catch: java.lang.Throwable -> Lc6
            goto Lbf
        L75:
            java.nio.ByteBuffer r2 = r10.getOutputBuffer(r11)     // Catch: java.lang.Throwable -> Lc6
            if (r2 != 0) goto L7c
            return
        L7c:
            if (r5 == 0) goto L99
            int r5 = r9.f1616g     // Catch: java.lang.Throwable -> Lc6
            if (r5 == r6) goto L99
            int r5 = r12.size     // Catch: java.lang.Throwable -> Lc6
            byte[] r5 = new byte[r5]     // Catch: java.lang.Throwable -> Lc6
            r2.get(r5)     // Catch: java.lang.Throwable -> Lc6
            c85.a r7 = r9.f1617h     // Catch: java.lang.Throwable -> Lc6
            boolean r5 = r7.a(r5)     // Catch: java.lang.Throwable -> Lc6
            if (r5 == 0) goto L99
            r9.f1618i = r4     // Catch: java.lang.Throwable -> Lc6
            a85.h r10 = a85.h.f1603a     // Catch: java.lang.Throwable -> Lc6
            r9.f(r10)     // Catch: java.lang.Throwable -> Lc6
            goto Lbf
        L99:
            a85.q r3 = r3.f1599c     // Catch: java.lang.Throwable -> Lc6
            r3.a(r2, r12)     // Catch: java.lang.Throwable -> Lc6
            r10.releaseOutputBuffer(r11, r6)     // Catch: java.lang.Throwable -> Lc6
            goto Lbf
        La2:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc6
            r12.<init>(r3)     // Catch: java.lang.Throwable -> Lc6
            r12.append(r11)     // Catch: java.lang.Throwable -> Lc6
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object[] r2 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Lc6
            kotlin.jvm.internal.o.g(r1, r0)     // Catch: java.lang.Throwable -> Lc6
            n85.a r3 = n85.c.f309425a     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.Throwable -> Lc6
            r3.w(r1, r12, r2)     // Catch: java.lang.Throwable -> Lc6
            r10.releaseOutputBuffer(r11, r4)     // Catch: java.lang.Throwable -> Lc6
        Lbf:
            oh5.f0 r10 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> Lc6
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)     // Catch: java.lang.Throwable -> Lc6
            goto Ld1
        Lc6:
            r10 = move-exception
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        Ld1:
            java.lang.Throwable r11 = kotlin.Result.m314exceptionOrNullimpl(r10)
            if (r11 == 0) goto Le7
            java.lang.Object[] r12 = new java.lang.Object[r4]
            kotlin.jvm.internal.o.g(r1, r0)
            n85.a r0 = n85.c.f309425a
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.String r2 = "codec call error"
            r0.printErrStackTrace(r1, r11, r2, r12)
        Le7:
            kotlin.Result.m317isFailureimpl(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a85.m.onOutputBufferAvailable(android.media.MediaCodec, int, android.media.MediaCodec$BufferInfo):void");
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec codec, MediaFormat format) {
        kotlin.jvm.internal.o.g(codec, "codec");
        kotlin.jvm.internal.o.g(format, "format");
        String tag = this.f1612c;
        kotlin.jvm.internal.o.g(tag, "tag");
        n85.c.f309425a.i(tag, "onOutputFormatChanged " + format, new Object[0]);
        try {
            Result.Companion companion = Result.INSTANCE;
            this.f1619j = new Size(format.getInteger("width"), format.getInteger("height"));
            Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
    }
}
