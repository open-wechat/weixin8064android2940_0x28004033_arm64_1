package b95;

import android.media.ImageReader;
import android.os.Bundle;
import android.os.Handler;
import android.util.Size;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes13.dex */
public final class v implements Closeable {

    /* renamed from: d */
    public final boolean f13635d;

    /* renamed from: e */
    public final boolean f13636e;

    /* renamed from: f */
    public final boolean f13637f;

    /* renamed from: g */
    public final x f13638g;

    /* renamed from: h */
    public final c95.c f13639h;

    /* renamed from: i */
    public final k95.k f13640i;

    /* renamed from: m */
    public final h95.h f13641m;

    /* renamed from: n */
    public final List f13642n;

    /* renamed from: o */
    public final di5.l f13643o;

    /* renamed from: p */
    public final int f13644p;

    /* renamed from: q */
    public final q[] f13645q;

    /* renamed from: r */
    public final k[] f13646r;

    /* renamed from: s */
    public final k95.h[] f13647s;

    /* renamed from: t */
    public final int f13648t;

    /* renamed from: u */
    public final ByteBuffer f13649u;

    /* renamed from: v */
    public final x0 f13650v;

    /* renamed from: w */
    public boolean f13651w;

    /* renamed from: x */
    public long f13652x;

    public v(boolean z16, boolean z17, boolean z18, x hwCodecManager, c95.c engineOp, k95.k renderTargetHolder, h95.h handlerDispatcher, List list, di5.l qosSizeChange) {
        kotlin.jvm.internal.o.g(hwCodecManager, "hwCodecManager");
        kotlin.jvm.internal.o.g(engineOp, "engineOp");
        kotlin.jvm.internal.o.g(renderTargetHolder, "renderTargetHolder");
        kotlin.jvm.internal.o.g(handlerDispatcher, "handlerDispatcher");
        kotlin.jvm.internal.o.g(qosSizeChange, "qosSizeChange");
        this.f13635d = z16;
        this.f13636e = z17;
        this.f13637f = z18;
        this.f13638g = hwCodecManager;
        this.f13639h = engineOp;
        this.f13640i = renderTargetHolder;
        this.f13641m = handlerDispatcher;
        this.f13642n = list;
        this.f13643o = qosSizeChange;
        this.f13644p = 2;
        q[] qVarArr = new q[2];
        for (int i16 = 0; i16 < 2; i16++) {
            qVarArr[i16] = n.f13621b;
        }
        this.f13645q = qVarArr;
        int i17 = this.f13644p;
        k[] kVarArr = new k[i17];
        for (int i18 = 0; i18 < i17; i18++) {
            kVarArr[i18] = new k(0, 0, false, false, false);
        }
        this.f13646r = kVarArr;
        int i19 = this.f13644p;
        k95.h[] hVarArr = new k95.h[i19];
        for (int i26 = 0; i26 < i19; i26++) {
            hVarArr[i26] = null;
        }
        this.f13647s = hVarArr;
        this.f13648t = this.f13635d ? 78 : 61;
        this.f13649u = ByteBuffer.allocateDirect(12);
        this.f13650v = y0.a(this.f13641m.plus(r3.a(null, 1, null)));
        this.f13651w = this.f13642n == null;
    }

    public final void a(short s16, int i16) {
        m2.s("MicroMsg.ILinkVoIP.EncoderManager", "closeCodec() called with: targetCodec = " + ((int) s16) + ", codecFlag = " + i16, null);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(6);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN).clear();
        byteBufferAllocateDirect.putShort((short) i16).putShort(s16).putShort((short) 0);
        this.f13639h.b(39, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
    }

    public final void b(int i16, q qVar) throws IOException {
        int i17 = 2;
        if (!this.f13651w) {
            this.f13651w = true;
            m2.j("MicroMsg.ILinkVoIP.EncoderManager", "before setLocalQoS: ", null);
            List<a> list = this.f13642n;
            if (list != null) {
                m2.j("MicroMsg.ILinkVoIP.EncoderManager", "after setLocalQoS: ", null);
                c95.c engineOp = this.f13639h;
                kotlin.jvm.internal.o.g(engineOp, "engineOp");
                for (a config : list) {
                    kotlin.jvm.internal.o.g(config, "config");
                    m2.j("MicroMsg.ILinkVoIP.EncoderQoSConfigHelper", "configCodec: " + config, null);
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(12);
                    byteBufferAllocateDirect.order(ByteOrder.BIG_ENDIAN);
                    byteBufferAllocateDirect.position(i17);
                    ByteBuffer byteBufferPut = byteBufferAllocateDirect.put(config.f13535a).put(config.f13536b).put(config.f13537c).put(config.f13538d).put(config.f13539e).put(config.f13540f);
                    int i18 = config.f13541g;
                    byteBufferPut.put((byte) (i18 & 65535)).put((byte) ((i18 >> 8) & 65535)).put((byte) ((i18 >> 16) & 65535)).put((byte) ((i18 >> 24) & 65535));
                    engineOp.b(98, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
                    if (byteBufferAllocateDirect.get(0) == 0) {
                        m2.e("MicroMsg.ILinkVoIP.EncoderQoSConfigHelper", "configCodec: config error " + config, null);
                    }
                    i17 = 2;
                }
            }
        }
        if (!(qVar instanceof p)) {
            if (qVar instanceof l) {
                i(i16);
                c(i16, false);
                return;
            } else if (qVar instanceof m) {
                i(i16);
                c(i16, true);
                return;
            } else {
                if (qVar instanceof n) {
                    i(i16);
                    return;
                }
                return;
            }
        }
        i(i16);
        d95.u uVar = ((p) qVar).f13622b;
        m2.j("MicroMsg.ILinkVoIP.EncoderManager", "configSWEncoder() called with: wayIndex = " + i16, null);
        k95.c cVar = new k95.c(new u(this));
        int i19 = uVar.f209347a;
        StringBuilder sb6 = new StringBuilder("init ");
        sb6.append(i19);
        sb6.append(' ');
        int i26 = uVar.f209348b;
        sb6.append(i26);
        m2.j("MicroMsg.MVR.ImageReaderWrapper", sb6.toString(), null);
        if (cVar.f287876e != null) {
            m2.j("MicroMsg.MVR.ImageReaderWrapper", "already has an instance, release first", null);
            cVar.close();
        }
        cVar.f287876e = ImageReader.newInstance(i19, i26, 1, 2);
        cVar.f287877f = new Size(i19, i26);
        ImageReader imageReader = cVar.f287876e;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(new k95.b(cVar), null);
        }
        k95.h[] hVarArr = this.f13647s;
        k95.h hVar = hVarArr[i16];
        Closeable closeable = hVar instanceof Closeable ? (Closeable) hVar : null;
        if (closeable != null) {
            closeable.close();
        }
        hVarArr[i16] = cVar;
        this.f13640i.a((i16 << 16) | 536870912, cVar);
        this.f13646r[i16].f13618c = true;
    }

    public final void c(int i16, boolean z16) throws IOException {
        m2.j("MicroMsg.ILinkVoIP.EncoderManager", "configHWEncoder() called with: wayIndex = " + i16 + ", hevc = " + z16, null);
        f95.b bVar = new f95.b(z16, (Handler) ((oh5.n) this.f13641m.f260215g).getValue(), new t(this, i16));
        ((a95.c) this.f13638g).getClass();
        c95.c engineOp = this.f13639h;
        kotlin.jvm.internal.o.g(engineOp, "engineOp");
        d95.l lVar = new d95.l(true, new d95.b(a95.c.f1842b, bVar, new f95.e(engineOp, bVar.f227556a, i16)));
        x0 x0Var = this.f13650v;
        kotlinx.coroutines.l.d(x0Var, null, null, new s(lVar, i16, z16, this, null), 3, null);
        k95.f fVar = new k95.f(x0Var, lVar);
        m2.j("MicroMsg.MediaCodecEncoderWrapper", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        ((d95.l) fVar.f287883e).f();
        q2 q2Var = fVar.f287885g;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        fVar.f287885g = kotlinx.coroutines.l.d(fVar.f287882d, null, null, new k95.e(fVar, null), 3, null);
        k95.h[] hVarArr = this.f13647s;
        k95.h hVar = hVarArr[i16];
        Closeable closeable = hVar instanceof Closeable ? (Closeable) hVar : null;
        if (closeable != null) {
            closeable.close();
        }
        hVarArr[i16] = fVar;
        this.f13640i.a((i16 << 16) | 536870912, fVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m2.j("MicroMsg.ILinkVoIP.EncoderManager", "close", null);
        int length = this.f13647s.length;
        for (int i16 = 0; i16 < length; i16++) {
            i(i16);
        }
        q[] qVarArr = this.f13645q;
        int length2 = qVarArr.length;
        for (int i17 = 0; i17 < length2; i17++) {
            qVarArr[i17] = n.f13621b;
        }
        this.f13651w = false;
    }

    public final void f(boolean z16, int i16, d95.u uVar) throws IOException {
        d95.q qVar;
        Object objM311constructorimpl;
        k95.f fVar;
        d95.q qVar2;
        d95.q qVar3;
        d95.q qVar4;
        boolean z17 = uVar.f209353g;
        byte b16 = uVar.f209352f;
        if (!z17 || (!(z16 && this.f13637f) && (z16 || !this.f13636e))) {
            if (z17) {
                if (z16) {
                    m2.e("MicroMsg.ILinkVoIP.EncoderManager", "close hevc codec for way idx " + i16, null);
                    a((short) b16, 2);
                    return;
                }
                if (z16) {
                    return;
                }
                m2.e("MicroMsg.ILinkVoIP.EncoderManager", "close avc codec for way idx " + i16, null);
                a((short) b16, 2);
                return;
            }
            return;
        }
        k[] kVarArr = this.f13646r;
        k kVar = kVarArr[i16];
        if (kVar.f13617b > 2 || kVar.f13616a > 2) {
            StringBuilder sb6 = new StringBuilder("close local encoder ");
            short s16 = b16;
            sb6.append((int) s16);
            sb6.append(" for way idx ");
            sb6.append(i16);
            m2.e("MicroMsg.ILinkVoIP.EncoderManager", sb6.toString(), null);
            a(s16, 2);
            return;
        }
        q[] qVarArr = this.f13645q;
        if ((z16 && !(qVarArr[i16] instanceof m)) || ((!z16 && !(qVarArr[i16] instanceof l)) || kVar.f13620e)) {
            m2.j("MicroMsg.ILinkVoIP.EncoderManager", "hwLogic: newParams " + uVar + ", needRecreate " + kVarArr[i16].f13620e, null);
            kVarArr[i16].f13620e = false;
            q mVar = z16 ? new m(uVar) : new l(uVar);
            qVarArr[i16] = mVar;
            b(i16, mVar);
        }
        if (uVar.f209354h) {
            qVarArr[i16].f13623a = false;
            return;
        }
        q qVar5 = qVarArr[i16];
        boolean z18 = true;
        qVar5.f13623a = true;
        boolean z19 = uVar.f209355i;
        k95.h[] hVarArr = this.f13647s;
        if (z19) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            m2.j("MicroMsg.ILinkVoIP.EncoderManager", i16 + " request I frame, mPrevMakeIMs: " + this.f13652x + ", lMakeIMs: " + jCurrentTimeMillis, null);
            if (jCurrentTimeMillis - this.f13652x >= 500) {
                m2.j("MicroMsg.ILinkVoIP.EncoderManager", i16 + " request I frame", null);
                k95.h hVar = hVarArr[i16];
                k95.f fVar2 = hVar instanceof k95.f ? (k95.f) hVar : null;
                if (fVar2 != null && (qVar4 = fVar2.f287883e) != null) {
                    d95.l lVar = (d95.l) qVar4;
                    m2.j(lVar.f209330c, "requestIFrame", null);
                    Bundle bundle = new Bundle();
                    bundle.putInt("request-sync", 0);
                    lVar.d(bundle);
                }
                this.f13652x = jCurrentTimeMillis;
            }
        }
        if (qVar5 instanceof o) {
            d95.u uVar2 = ((o) qVar5).f13622b;
            if (uVar2.f209347a == uVar.f209347a && uVar2.f209348b == uVar.f209348b) {
                z18 = false;
            }
            byte b17 = uVar.f209351e;
            if (!z18 && !kVarArr[i16].f13619d) {
                short s17 = uVar2.f209349c;
                short s18 = uVar.f209349c;
                if (s17 == s18) {
                    if (uVar2.f209351e != b17) {
                        k95.h hVar2 = hVarArr[i16];
                        fVar = hVar2 instanceof k95.f ? (k95.f) hVar2 : null;
                        if (fVar == null || (qVar2 = fVar.f287883e) == null) {
                            return;
                        }
                        ((d95.l) qVar2).b(b17 & 255);
                        return;
                    }
                    return;
                }
                m2.j("MicroMsg.ILinkVoIP.EncoderManager", i16 + " hwLogic: bitrate change newParams " + uVar, null);
                qVarArr[i16] = z16 ? new m(uVar) : new l(uVar);
                k95.h hVar3 = hVarArr[i16];
                fVar = hVar3 instanceof k95.f ? (k95.f) hVar3 : null;
                if (fVar == null || (qVar3 = fVar.f287883e) == null) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("video-bitrate", s18 * 1000);
                d95.l lVar2 = (d95.l) qVar3;
                lVar2.d(bundle2);
                lVar2.b(b17 & 255);
                return;
            }
            this.f13643o.invoke(uVar);
            m2.j("MicroMsg.ILinkVoIP.EncoderManager", i16 + " hwLogic: size change newParams " + uVar + ", needReset: " + kVarArr[i16].f13619d, null);
            kVarArr[i16].f13619d = false;
            qVarArr[i16] = z16 ? new m(uVar) : new l(uVar);
            k95.h hVar4 = hVarArr[i16];
            k95.f fVar3 = hVar4 instanceof k95.f ? (k95.f) hVar4 : null;
            if (fVar3 == null || (qVar = fVar3.f287883e) == null) {
                return;
            }
            d95.l lVar3 = (d95.l) qVar;
            String str = lVar3.f209330c;
            m2.j(str, "resetCodec", null);
            lVar3.e(d95.g.f209323a);
            try {
                Result.Companion companion = Result.INSTANCE;
                d95.r rVar = lVar3.f209333f;
                if (rVar != null) {
                    ((d95.s) rVar).f209342a.stop();
                    lVar3.f209332e = null;
                    ((d95.s) rVar).f209342a.reset();
                }
                lVar3.e(d95.f.f209322a);
                objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                m2.n(str, thM314exceptionOrNullimpl, "codec call error", new Object[0]);
                String message = thM314exceptionOrNullimpl.getMessage();
                lVar3.c(message != null ? message : "codec call error");
            }
            Result.m317isFailureimpl(objM311constructorimpl);
            lVar3.f();
            lVar3.b(b17 & 255);
        }
    }

    public final void i(int i16) throws IOException {
        m2.s("MicroMsg.ILinkVoIP.EncoderManager", "releaseCurrentCodec() called with: wayIndex = " + i16, null);
        k95.h[] hVarArr = this.f13647s;
        k95.h hVar = hVarArr[i16];
        if (hVar != null) {
            this.f13640i.c((i16 << 16) | 536870912, hVar);
        }
        k95.h hVar2 = hVarArr[i16];
        Closeable closeable = hVar2 instanceof Closeable ? (Closeable) hVar2 : null;
        if (closeable != null) {
            closeable.close();
        }
        hVarArr[i16] = null;
    }

    public final void j(int i16, d95.u uVar) throws IOException {
        q[] qVarArr = this.f13645q;
        if (!(qVarArr[i16] instanceof p)) {
            p pVar = new p(uVar);
            qVarArr[i16] = pVar;
            b(i16, pVar);
        }
        q qVar = qVarArr[i16];
        boolean z16 = true;
        qVar.f13623a = !uVar.f209354h;
        if (qVar instanceof o) {
            d95.u uVar2 = ((o) qVar).f13622b;
            if (uVar2.f209347a == uVar.f209347a && uVar2.f209348b == uVar.f209348b) {
                z16 = false;
            }
            if (z16) {
                this.f13643o.invoke(uVar);
                p pVar2 = new p(uVar);
                qVarArr[i16] = pVar2;
                b(i16, pVar2);
            }
        }
    }
}
