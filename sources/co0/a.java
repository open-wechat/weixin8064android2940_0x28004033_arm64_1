package co0;

import android.os.SystemClock;
import com.tencent.maas.base.Vec2;
import com.tencent.maas.moviecomposing.VocalEnhancementParams;
import com.tencent.maas.moviecomposing.VocalEnhancementProcessor;
import com.tencent.maas.speech.MJILinkAppRequest;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import go0.l;
import ho0.k;
import ho0.q0;
import ho0.r0;
import ho0.u;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import js0.m0;
import kotlin.jvm.internal.o;
import np0.h2;
import os0.s2;
import ph5.d0;
import ph5.n0;
import zj0.h0;
import zj0.s0;

/* loaded from: classes12.dex */
public final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f25532a;

    public a(i iVar) {
        this.f25532a = iVar;
    }

    @Override // go0.b
    public void a(byte[] bArr, int i16, boolean z16) {
        if (bArr == null) {
            return;
        }
        k kVar = this.f25532a.f25543a;
        kVar.getClass();
        do0.g gVar = kVar.f263552f;
        if (gVar == null) {
            String str = z.f182616a;
            gVar = null;
        }
        if (gVar == null) {
            return;
        }
        int length = gVar.f215134e.length;
        int i17 = length - gVar.f215132c;
        m2.j("SpeechRequestData", "putBufferInfo: containerSize = " + length + ", bufferSize = " + gVar.f215132c + " size " + i16, null);
        if (i17 < i16) {
            int i18 = gVar.f215132c;
            if (length != i18) {
                String str2 = z.f182616a;
            }
            byte[] bArr2 = new byte[i18 + i16];
            if (i18 != 0) {
                System.arraycopy(gVar.f215134e, 0, bArr2, 0, i18);
                m2.j("SpeechRequestData", "putBufferInfo: copy old bufferSize " + gVar.f215132c, null);
            }
            gVar.f215134e = bArr2;
        }
        System.arraycopy(bArr, 0, gVar.f215134e, gVar.f215132c, i16);
        m2.j("SpeechRequestData", "putBufferInfo: copy new destPos " + gVar.f215132c + " size " + i16, null);
        gVar.f215132c = gVar.f215132c + i16;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z17 = jUptimeMillis - gVar.f215133d >= 500;
        if (z17) {
            gVar.f215133d = jUptimeMillis;
        }
        if (z17 || z16) {
            s0 s0Var = kVar.f263547a;
            if (s0Var == null) {
                String str3 = z.f182616a;
                s0Var = null;
            }
            if (s0Var == null) {
                return;
            }
            String str4 = gVar.f215130a;
            int i19 = gVar.f215131b;
            gVar.f215131b = i19 + 1;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(gVar.f215132c);
            byteBufferAllocateDirect.put(gVar.f215134e, 0, gVar.f215132c);
            m2.j("SpeechRequestData", "getByteBuffer: reset bufferSize " + gVar.f215132c, null);
            gVar.f215132c = 0;
            kVar.f263550d.put("session_id", str4);
            kVar.f263550d.put(TPReportKeys.Common.COMMON_SEQ, String.valueOf(i19));
            kVar.f263550d.put("is_session_end", z16 ? "1" : "0");
            if (z16) {
                kVar.f263553g.put(str4, Integer.valueOf(i19));
                kVar.f263551e.b(str4, u.f263603g);
            } else {
                kVar.f263553g.put(str4, -1);
                kVar.f263551e.b(str4, u.f263602f);
            }
            HashMap postParams = kVar.f263550d;
            MJILinkAppRequest iLinkAppRequest = kVar.f263549c;
            ho0.d dVar = new ho0.d(kVar, str4, gVar, z16);
            s2 s2Var = (s2) s0Var;
            o.g(postParams, "postParams");
            o.g(iLinkAppRequest, "iLinkAppRequest");
            synchronized (s2Var) {
                if (s2Var.f322031b) {
                    return;
                }
                s2Var.f322030a.g(byteBufferAllocateDirect, postParams, iLinkAppRequest, "getspeechrecognition", dVar);
            }
        }
    }

    @Override // go0.b
    public void b(int i16) {
        m2.e("MJAudioManager", "onError: errType " + i16, null);
        this.f25532a.f25548f.getClass();
    }

    @Override // go0.b
    public void c(byte[] bArr, int i16, boolean z16) {
        if (bArr == null) {
            return;
        }
        r0 r0Var = this.f25532a.f25544b;
        r0Var.getClass();
        int i17 = i16 / 2;
        int i18 = i17 / 1;
        ArrayList arrayList = new ArrayList();
        int i19 = 0;
        int i26 = 0;
        while (i19 < i17) {
            int i27 = i19 * 2;
            int iAbs = Math.abs((bArr[i27 + 1] << 8) | (bArr[i27] & 255));
            if (iAbs > i26) {
                i26 = iAbs;
            }
            i19++;
            if (i19 % i18 == 0) {
                arrayList.add(Integer.valueOf(i26));
                i26 = 0;
            }
        }
        Integer num = (Integer) n0.k0(arrayList);
        int iIntValue = num != null ? num.intValue() : 0;
        int i28 = r0Var.f263588b;
        float f16 = iIntValue / i28;
        if (iIntValue > i28) {
            r0Var.f263588b = iIntValue;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = r0Var.f263589c;
        ArrayList arrayList2 = new ArrayList(d0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Float.valueOf((((Number) it.next()).intValue() * 1.0f) / r0Var.f263588b));
        }
        copyOnWriteArrayList.addAll(arrayList2);
        float[] fArrN0 = n0.N0(copyOnWriteArrayList);
        if (qr0.k.a()) {
            ((h2) r0Var.f263587a).a(fArrN0, f16);
        } else {
            qr0.k.b(new q0(r0Var, fArrN0, f16));
        }
    }

    @Override // go0.b
    public void d(int i16, String str, String str2, Boolean bool) {
        do0.b bVar;
        boolean zBooleanValue = bool.booleanValue();
        i iVar = this.f25532a;
        iVar.f25544b.getClass();
        iVar.f25543a.f263552f = null;
        m2.j("MJAudioManager", "onStop: filePath " + str + "  silkFilePath " + str2, null);
        String str3 = iVar.a().f254781f;
        if (!o.b(go0.c.e().f254742d.f254780e, "wav") || str == null) {
            bVar = new do0.b(str3, str, str2, null);
        } else {
            r6 r6Var = new r6(z7.a(str));
            if (r6Var.m() && r6Var.x() && r6Var.z() > 0) {
                String strA = l.a("wav", r6Var.getName() + "_quality");
                boolean zIa = ((m0) ((h0) bv4.n0.c(h0.class))).Ia();
                VocalEnhancementParams vocalEnhancementParams = new VocalEnhancementParams();
                vocalEnhancementParams.f29876a = true;
                vocalEnhancementParams.f29877b = com.tencent.maas.moviecomposing.h.Points;
                vocalEnhancementParams.f29879d = new Vec2[]{new Vec2(80.0f, 6.0f), new Vec2(120.0f, 0.0f), new Vec2(2400.0f, 0.0f), new Vec2(2800.0f, 6.0f)};
                vocalEnhancementParams.f29880e = true;
                vocalEnhancementParams.f29881f = com.tencent.maas.moviecomposing.g.NewPeak;
                vocalEnhancementParams.f29882g = 0.0d;
                vocalEnhancementParams.f29883h = false;
                vocalEnhancementParams.f29884i = true;
                vocalEnhancementParams.f29885j = -12.0f;
                vocalEnhancementParams.f29886k = -40.0f;
                vocalEnhancementParams.f29887l = 2.0f;
                vocalEnhancementParams.f29888m = 0.2f;
                vocalEnhancementParams.f29889n = 1.0f;
                vocalEnhancementParams.f29890o = true;
                vocalEnhancementParams.f29891p = false;
                vocalEnhancementParams.f29892q = true;
                vocalEnhancementParams.f29893r = com.tencent.maas.moviecomposing.i.EBUR128;
                vocalEnhancementParams.f29894s = -18.0d;
                do0.c[] cVarArr = do0.c.f215119d;
                vocalEnhancementParams.f29895t = 1 == iVar.f25549g;
                vocalEnhancementParams.f29896u = zIa;
                vocalEnhancementParams.f29897v = -18.0f;
                vocalEnhancementParams.f29898w = -40.0f;
                vocalEnhancementParams.f29899x = -10.0f;
                bVar = new do0.b(str3, strA, str2, VocalEnhancementProcessor.b(str, strA, vocalEnhancementParams));
            } else {
                bVar = new do0.b(str3, str, str2, null);
            }
        }
        String str4 = iVar.a().f254781f;
        if (str4 != null) {
            iVar.f25547e.put(str4, bVar);
        }
        iVar.f25548f.d(i16, bVar.f215116b, bVar.f215117c, Boolean.valueOf(zBooleanValue));
    }

    @Override // go0.b
    public void onStart() {
        i iVar = this.f25532a;
        g gVar = iVar.f25548f;
        go0.k kVar = go0.c.e().f254742d;
        o.f(kVar, "getRecordParam(...)");
        gVar.e(kVar);
        String str = go0.c.e().f254742d.f254781f;
        if (str != null) {
            r0 r0Var = iVar.f25544b;
            r0Var.getClass();
            r0Var.f263589c.clear();
            k kVar2 = iVar.f25543a;
            kVar2.getClass();
            kVar2.f263552f = new do0.g(str);
            kVar2.f263551e.b(str, u.f263602f);
        }
    }
}
