package u75;

import android.media.ImageReader;
import android.os.Bundle;
import android.os.Handler;
import android.util.Size;
import com.tencent.midas.data.APMidasPluginInfo;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes13.dex */
public final class v implements Closeable {

    /* renamed from: d */
    public final boolean f371213d;

    /* renamed from: e */
    public final boolean f371214e;

    /* renamed from: f */
    public final boolean f371215f;

    /* renamed from: g */
    public final t0 f371216g;

    /* renamed from: h */
    public final y75.c f371217h;

    /* renamed from: i */
    public final h85.j f371218i;

    /* renamed from: m */
    public final e85.h f371219m;

    /* renamed from: n */
    public final List f371220n;

    /* renamed from: o */
    public final di5.l f371221o;

    /* renamed from: p */
    public final int f371222p;

    /* renamed from: q */
    public final q[] f371223q;

    /* renamed from: r */
    public final k[] f371224r;

    /* renamed from: s */
    public final h85.h[] f371225s;

    /* renamed from: t */
    public final int f371226t;

    /* renamed from: u */
    public final ByteBuffer f371227u;

    /* renamed from: v */
    public final kotlinx.coroutines.x0 f371228v;

    /* renamed from: w */
    public boolean f371229w;

    /* renamed from: x */
    public long f371230x;

    public v(boolean z16, boolean z17, boolean z18, t0 hwCodecManager, y75.c engineOp, h85.j renderTargetHolder, e85.h handlerDispatcher, List list, di5.l qosSizeChange) {
        kotlin.jvm.internal.o.g(hwCodecManager, "hwCodecManager");
        kotlin.jvm.internal.o.g(engineOp, "engineOp");
        kotlin.jvm.internal.o.g(renderTargetHolder, "renderTargetHolder");
        kotlin.jvm.internal.o.g(handlerDispatcher, "handlerDispatcher");
        kotlin.jvm.internal.o.g(qosSizeChange, "qosSizeChange");
        this.f371213d = z16;
        this.f371214e = z17;
        this.f371215f = z18;
        this.f371216g = hwCodecManager;
        this.f371217h = engineOp;
        this.f371218i = renderTargetHolder;
        this.f371219m = handlerDispatcher;
        this.f371220n = list;
        this.f371221o = qosSizeChange;
        this.f371222p = 2;
        q[] qVarArr = new q[2];
        for (int i16 = 0; i16 < 2; i16++) {
            qVarArr[i16] = n.f371060b;
        }
        this.f371223q = qVarArr;
        int i17 = this.f371222p;
        k[] kVarArr = new k[i17];
        for (int i18 = 0; i18 < i17; i18++) {
            kVarArr[i18] = new k(0, 0, false, false, false);
        }
        this.f371224r = kVarArr;
        int i19 = this.f371222p;
        h85.h[] hVarArr = new h85.h[i19];
        for (int i26 = 0; i26 < i19; i26++) {
            hVarArr[i26] = null;
        }
        this.f371225s = hVarArr;
        this.f371226t = this.f371213d ? 78 : 61;
        this.f371227u = ByteBuffer.allocateDirect(12);
        this.f371228v = kotlinx.coroutines.y0.a(this.f371219m.plus(kotlinx.coroutines.r3.a(null, 1, null)));
        this.f371229w = this.f371220n == null;
    }

    public final void a(short s16, int i16) {
        n85.c.f309425a.w("MicroMsg.ILinkVoIP.EncoderManager", "closeCodec() called with: targetCodec = " + ((int) s16) + ", codecFlag = " + i16, new Object[0]);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(6);
        byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN).clear();
        byteBufferAllocateDirect.putShort((short) i16).putShort(s16).putShort((short) 0);
        int iCapacity = byteBufferAllocateDirect.capacity();
        y75.c cVar = this.f371217h;
        cVar.getClass();
        cVar.f432804c.C(39, byteBufferAllocateDirect, iCapacity);
    }

    public final void b(int i16, q qVar) throws IOException {
        if (!this.f371229w) {
            this.f371229w = true;
            n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderManager", "before setLocalQoS: ", new Object[0]);
            List<a> list = this.f371220n;
            if (list != null) {
                n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderManager", "after setLocalQoS: ", new Object[0]);
                y75.c engineOp = this.f371217h;
                kotlin.jvm.internal.o.g(engineOp, "engineOp");
                for (a config : list) {
                    kotlin.jvm.internal.o.g(config, "config");
                    n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderQoSConfigHelper", "configCodec: " + config, new Object[0]);
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(12);
                    byteBufferAllocateDirect.order(ByteOrder.BIG_ENDIAN);
                    byteBufferAllocateDirect.position(2);
                    ByteBuffer byteBufferPut = byteBufferAllocateDirect.put(config.f370832a).put(config.f370833b).put(config.f370834c).put(config.f370835d).put(config.f370836e).put(config.f370837f);
                    int i17 = config.f370838g;
                    byteBufferPut.put((byte) (i17 & 65535)).put((byte) ((i17 >> 8) & 65535)).put((byte) ((i17 >> 16) & 65535)).put((byte) ((i17 >> 24) & 65535));
                    engineOp.f432804c.C(98, byteBufferAllocateDirect, byteBufferAllocateDirect.capacity());
                    if (byteBufferAllocateDirect.get(0) == 0) {
                        n85.c.f309425a.e("MicroMsg.ILinkVoIP.EncoderQoSConfigHelper", "configCodec: config error " + config, new Object[0]);
                    }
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
        a85.v vVar = ((p) qVar).f371067b;
        n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderManager", "configSWEncoder() called with: wayIndex = " + i16, new Object[0]);
        h85.c cVar = new h85.c(new u(this));
        int i18 = vVar.f1630a;
        StringBuilder sb6 = new StringBuilder("init ");
        sb6.append(i18);
        sb6.append(' ');
        int i19 = vVar.f1631b;
        sb6.append(i19);
        n85.c.f309425a.i("MicroMsg.MVR.ImageReaderWrapper", sb6.toString(), new Object[0]);
        if (cVar.f259925e != null) {
            n85.c.f309425a.i("MicroMsg.MVR.ImageReaderWrapper", "already has an instance, release first", new Object[0]);
            cVar.close();
        }
        cVar.f259925e = ImageReader.newInstance(i18, i19, 1, 2);
        cVar.f259926f = new Size(i18, i19);
        ImageReader imageReader = cVar.f259925e;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(new h85.b(cVar), null);
        }
        h85.h[] hVarArr = this.f371225s;
        h85.h hVar = hVarArr[i16];
        Closeable closeable = hVar instanceof Closeable ? (Closeable) hVar : null;
        if (closeable != null) {
            closeable.close();
        }
        hVarArr[i16] = cVar;
        this.f371218i.a((i16 << 16) | 536870912, cVar);
        this.f371224r[i16].f371028c = true;
    }

    public final void c(int i16, boolean z16) throws IOException {
        n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderManager", "configHWEncoder() called with: wayIndex = " + i16 + ", hevc = " + z16, new Object[0]);
        c85.b bVar = new c85.b(z16, (Handler) ((oh5.n) this.f371219m.f219813g).getValue(), new t(this, i16));
        ((a85.s) this.f371216g).getClass();
        y75.c engineOp = this.f371217h;
        kotlin.jvm.internal.o.g(engineOp, "engineOp");
        a85.m mVar = new a85.m(true, new a85.b(a85.s.f1625b, bVar, new c85.c(engineOp, bVar.f20906a, i16)));
        kotlinx.coroutines.x0 x0Var = this.f371228v;
        kotlinx.coroutines.l.d(x0Var, null, null, new s(mVar, i16, z16, this, null), 3, null);
        h85.f fVar = new h85.f(x0Var, mVar);
        n85.c.f309425a.i("MicroMsg.MediaCodecEncoderWrapper", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, new Object[0]);
        ((a85.m) fVar.f259932e).g();
        kotlinx.coroutines.q2 q2Var = fVar.f259934g;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        fVar.f259934g = kotlinx.coroutines.l.d(fVar.f259931d, null, null, new h85.e(fVar, null), 3, null);
        h85.h[] hVarArr = this.f371225s;
        h85.h hVar = hVarArr[i16];
        Closeable closeable = hVar instanceof Closeable ? (Closeable) hVar : null;
        if (closeable != null) {
            closeable.close();
        }
        hVarArr[i16] = fVar;
        this.f371218i.a((i16 << 16) | 536870912, fVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderManager", "close", new Object[0]);
        int length = this.f371225s.length;
        for (int i16 = 0; i16 < length; i16++) {
            i(i16);
        }
        q[] qVarArr = this.f371223q;
        int length2 = qVarArr.length;
        for (int i17 = 0; i17 < length2; i17++) {
            qVarArr[i17] = n.f371060b;
        }
        this.f371229w = false;
    }

    public final void f(boolean z16, int i16, a85.v vVar) throws IOException {
        a85.r rVar;
        Object objM311constructorimpl;
        h85.f fVar;
        a85.r rVar2;
        a85.r rVar3;
        a85.r rVar4;
        boolean z17 = vVar.f1636g;
        byte b16 = vVar.f1635f;
        if (!z17 || (!(z16 && this.f371215f) && (z16 || !this.f371214e))) {
            if (z17) {
                if (z16) {
                    n85.c.f309425a.e("MicroMsg.ILinkVoIP.EncoderManager", "close hevc codec for way idx " + i16, new Object[0]);
                    a((short) b16, 2);
                    return;
                }
                if (z16) {
                    return;
                }
                n85.c.f309425a.e("MicroMsg.ILinkVoIP.EncoderManager", "close avc codec for way idx " + i16, new Object[0]);
                a((short) b16, 2);
                return;
            }
            return;
        }
        k[] kVarArr = this.f371224r;
        k kVar = kVarArr[i16];
        if (kVar.f371027b > 2 || kVar.f371026a > 2) {
            StringBuilder sb6 = new StringBuilder("close local encoder ");
            short s16 = b16;
            sb6.append((int) s16);
            sb6.append(" for way idx ");
            sb6.append(i16);
            n85.c.f309425a.e("MicroMsg.ILinkVoIP.EncoderManager", sb6.toString(), new Object[0]);
            a(s16, 2);
            return;
        }
        q[] qVarArr = this.f371223q;
        if ((z16 && !(qVarArr[i16] instanceof m)) || ((!z16 && !(qVarArr[i16] instanceof l)) || kVar.f371030e)) {
            n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderManager", "hwLogic: newParams " + vVar + ", needRecreate " + kVarArr[i16].f371030e, new Object[0]);
            kVarArr[i16].f371030e = false;
            q mVar = z16 ? new m(vVar) : new l(vVar);
            qVarArr[i16] = mVar;
            b(i16, mVar);
        }
        if (vVar.f1637h) {
            qVarArr[i16].f371124a = false;
            return;
        }
        q qVar = qVarArr[i16];
        boolean z18 = true;
        qVar.f371124a = true;
        boolean z19 = vVar.f1638i;
        h85.h[] hVarArr = this.f371225s;
        if (z19) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderManager", i16 + " request I frame, mPrevMakeIMs: " + this.f371230x + ", lMakeIMs: " + jCurrentTimeMillis, new Object[0]);
            if (jCurrentTimeMillis - this.f371230x >= 500) {
                n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderManager", i16 + " request I frame", new Object[0]);
                h85.h hVar = hVarArr[i16];
                h85.f fVar2 = hVar instanceof h85.f ? (h85.f) hVar : null;
                if (fVar2 != null && (rVar4 = fVar2.f259932e) != null) {
                    ((a85.m) rVar4).b();
                }
                this.f371230x = jCurrentTimeMillis;
            }
        }
        if (qVar instanceof o) {
            a85.v vVar2 = ((o) qVar).f371067b;
            if (vVar2.f1630a == vVar.f1630a && vVar2.f1631b == vVar.f1631b) {
                z18 = false;
            }
            byte b17 = vVar.f1634e;
            if (!z18 && !kVarArr[i16].f371029d) {
                short s17 = vVar2.f1632c;
                short s18 = vVar.f1632c;
                if (s17 == s18) {
                    if (vVar2.f1634e != b17) {
                        h85.h hVar2 = hVarArr[i16];
                        fVar = hVar2 instanceof h85.f ? (h85.f) hVar2 : null;
                        if (fVar == null || (rVar2 = fVar.f259932e) == null) {
                            return;
                        }
                        ((a85.m) rVar2).c(b17 & 255);
                        return;
                    }
                    return;
                }
                n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderManager", i16 + " hwLogic: bitrate change newParams " + vVar, new Object[0]);
                qVarArr[i16] = z16 ? new m(vVar) : new l(vVar);
                h85.h hVar3 = hVarArr[i16];
                fVar = hVar3 instanceof h85.f ? (h85.f) hVar3 : null;
                if (fVar == null || (rVar3 = fVar.f259932e) == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("video-bitrate", s18 * 1000);
                a85.m mVar2 = (a85.m) rVar3;
                mVar2.e(bundle);
                mVar2.c(b17 & 255);
                return;
            }
            this.f371221o.invoke(vVar);
            n85.c.f309425a.i("MicroMsg.ILinkVoIP.EncoderManager", i16 + " hwLogic: size change newParams " + vVar + ", needReset: " + kVarArr[i16].f371029d, new Object[0]);
            kVarArr[i16].f371029d = false;
            qVarArr[i16] = z16 ? new m(vVar) : new l(vVar);
            h85.h hVar4 = hVarArr[i16];
            h85.f fVar3 = hVar4 instanceof h85.f ? (h85.f) hVar4 : null;
            if (fVar3 == null || (rVar = fVar3.f259932e) == null) {
                return;
            }
            a85.m mVar3 = (a85.m) rVar;
            String tag = mVar3.f1612c;
            kotlin.jvm.internal.o.g(tag, "tag");
            n85.c.f309425a.i(tag, "resetCodec", new Object[0]);
            mVar3.f(a85.g.f1602a);
            try {
                Result.Companion companion = Result.INSTANCE;
                a85.t tVar = mVar3.f1615f;
                if (tVar != null) {
                    ((a85.u) tVar).f1626a.stop();
                    mVar3.f1614e = null;
                    ((a85.u) tVar).f1626a.reset();
                }
                mVar3.f(a85.f.f1601a);
                objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                n85.c.f309425a.printErrStackTrace(tag, thM314exceptionOrNullimpl, "codec call error", new Object[0]);
                String message = thM314exceptionOrNullimpl.getMessage();
                mVar3.d(message != null ? message : "codec call error");
            }
            Result.m317isFailureimpl(objM311constructorimpl);
            mVar3.g();
            mVar3.c(b17 & 255);
        }
    }

    public final void i(int i16) throws IOException {
        n85.c.f309425a.w("MicroMsg.ILinkVoIP.EncoderManager", "releaseCurrentCodec() called with: wayIndex = " + i16, new Object[0]);
        h85.h[] hVarArr = this.f371225s;
        h85.h hVar = hVarArr[i16];
        if (hVar != null) {
            this.f371218i.b((i16 << 16) | 536870912, hVar);
        }
        h85.h hVar2 = hVarArr[i16];
        Closeable closeable = hVar2 instanceof Closeable ? (Closeable) hVar2 : null;
        if (closeable != null) {
            closeable.close();
        }
        hVarArr[i16] = null;
    }
}
