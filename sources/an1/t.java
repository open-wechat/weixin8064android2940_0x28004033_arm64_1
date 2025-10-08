package an1;

import android.media.MediaCodec;
import android.opengl.EGL14;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import vn.v1;

/* loaded from: classes13.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final kn1.d f4632a;

    /* renamed from: b, reason: collision with root package name */
    public OutputStream f4633b;

    /* renamed from: c, reason: collision with root package name */
    public jm0.b f4634c;

    /* renamed from: d, reason: collision with root package name */
    public long f4635d;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058 A[Catch: Exception -> 0x0066, TryCatch #1 {Exception -> 0x0066, blocks: (B:5:0x0018, B:7:0x001e, B:11:0x0028, B:16:0x004d, B:18:0x0062, B:14:0x003b, B:17:0x0058), top: B:41:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b1 A[Catch: Exception -> 0x00be, TryCatch #0 {Exception -> 0x00be, blocks: (B:22:0x0070, B:24:0x0079, B:28:0x0083, B:32:0x00a6, B:34:0x00bb, B:30:0x0094, B:33:0x00b1), top: B:39:0x0070 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public t(ym1.b r10, kn1.d r11) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: an1.t.<init>(ym1.b, kn1.d):void");
    }

    public static final void a(t tVar, jm0.b bVar) {
        tVar.getClass();
        Surface surfaceC = bVar.c();
        cn1.d dVar = (cn1.d) tVar.f4632a;
        dVar.getClass();
        cn1.o oVar = dVar.f25382a;
        en1.h hVar = oVar.f25408h;
        if (hVar != null) {
            hVar.f222200e = new cn1.c(oVar);
        }
        boolean zNa = true;
        if (hVar != null) {
            boolean z16 = hVar.f222208m;
            if (z16) {
                m2.j("MicroMsg.ScreenCastRenderMgr", "use open gl renderer media projection", null);
                hVar.f222207l = um0.i.f374260a.j(hVar.f222196a, hVar.f222197b, EGL14.EGL_NO_CONTEXT);
                hVar.c();
                m2.j("MicroMsg.CastReportHelper", "markVideoRendererUseOpenGL", null);
                g0.INSTANCE.B(1634L, 14L, 1L);
            } else if (!z16) {
                m2.j("MicroMsg.ScreenCastRenderMgr", "use image reader render media projection", null);
                hVar.c();
                m2.j("MicroMsg.CastReportHelper", "markVideoRendererUseImageReader", null);
                g0.INSTANCE.B(1634L, 15L, 1L);
            }
        }
        en1.h hVar2 = oVar.f25408h;
        if (hVar2 != null) {
            hVar2.f222199d = surfaceC;
            if (hVar2.f222208m) {
                um0.h hVar3 = hVar2.f222207l;
                if (hVar3 != null) {
                    hVar3.f374257b = um0.i.f374260a.i(hVar3.f374256a, surfaceC);
                }
            } else {
                en1.b bVar2 = hVar2.f222203h;
                if (bVar2 != null) {
                    bVar2.f222188e = surfaceC;
                }
            }
        }
        kn1.b bVar3 = new kn1.b();
        oVar.f25416p = bVar3;
        bVar3.a();
        boolean z17 = x8.f182599a;
        oVar.f25415o = SystemClock.elapsedRealtime();
        int i16 = v1.f384945m.f384876v;
        if (i16 == -1) {
            String str = z.f182616a;
            zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_screec_cast_pc_debug, false);
        } else if (i16 != 1) {
            if (i16 != 2) {
                zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(d0.clicfg_finder_screec_cast_pc_debug, false);
            } else {
                zNa = false;
            }
        }
        if (zNa) {
            r7 r7Var = q7.f199827a;
            r6 r6VarI0 = vj0.b.i0("ScreenCastDebug");
            if (!r6VarI0.m()) {
                r6VarI0.H();
            }
            tVar.f4633b = w6.L(r6VarI0.o() + "/video_" + SystemClock.elapsedRealtime() + ".h264", false);
        }
    }

    public static final void b(t tVar, MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) throws IOException {
        tVar.getClass();
        if ((bufferInfo != null && bufferInfo.size == 0) || bufferInfo == null || byteBuffer == null) {
            return;
        }
        int i16 = bufferInfo.size;
        byte[] bArr = new byte[i16];
        byteBuffer.get(bArr);
        byteBuffer.position(bufferInfo.offset);
        cn1.d dVar = (cn1.d) tVar.f4632a;
        dVar.getClass();
        if (gp.b.E() || gp.b.F(dVar.f25383b, false) || gp.b.H() || p5.fa()) {
            m2.e("MicroMsg.ScreenCastManager", "current is in voip do not allow to send video ", null);
        } else {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i16);
            kotlin.jvm.internal.o.f(bArrCopyOf, "copyOf(...)");
            Bundle bundle = new Bundle();
            bundle.putByte("data_type", (byte) 1);
            bundle.putByteArray("data_data", bArrCopyOf);
            q3 q3Var = dVar.f25382a.f25410j;
            if (q3Var != null) {
                Message message = new Message();
                message.setData(bundle);
                q3Var.sendMessage(message);
            }
        }
        OutputStream outputStream = tVar.f4633b;
        if (outputStream != null) {
            try {
                outputStream.write(bArr);
            } catch (IOException unused) {
                OutputStream outputStream2 = tVar.f4633b;
                if (outputStream2 != null) {
                    outputStream2.close();
                }
            }
        }
        if (wm1.n.f393561e == null) {
            wm1.n.f393561e = new cn1.o();
        }
        cn1.o oVar = wm1.n.f393561e;
        if (oVar != null && oVar.f25413m == -1) {
            long j16 = tVar.f4635d;
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j16;
            tVar.f4635d = jElapsedRealtime;
            if (wm1.n.f393561e == null) {
                wm1.n.f393561e = new cn1.o();
            }
            cn1.o oVar2 = wm1.n.f393561e;
            if (oVar2 == null) {
                return;
            }
            oVar2.f25413m = jElapsedRealtime;
        }
    }

    public final void c() {
        jm0.b bVar = this.f4634c;
        if (bVar != null) {
            bVar.e();
        }
        OutputStream outputStream = this.f4633b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e16) {
                throw new RuntimeException(e16);
            }
        }
    }
}
