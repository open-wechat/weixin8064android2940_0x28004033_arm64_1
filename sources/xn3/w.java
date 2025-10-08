package xn3;

import android.graphics.Point;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.feature.emoji.api.IWXGFJNIService;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.scanner.model.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import go3.i3;
import rd5.t0;

/* loaded from: classes13.dex */
public final class w extends wn3.j {

    /* renamed from: g, reason: collision with root package name */
    public final q f425591g;

    /* renamed from: h, reason: collision with root package name */
    public final m f425592h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f425593i;

    public w(q handleCallback) {
        kotlin.jvm.internal.o.g(handleCallback, "handleCallback");
        this.f425591g = handleCallback;
        this.f425593i = oh5.h.a(t.f425585d);
        this.f425592h = new m(new s(this));
    }

    public final void d(int i16) {
        m2.j("MicroMsg.NewAiImageHandler", "addTrackId: %s", Integer.valueOf(i16));
        o oVarF = f();
        synchronized (oVarF.f425570c) {
            oVarF.f425570c.add(Integer.valueOf(i16));
        }
    }

    @Override // wn3.d
    public void destroy() {
        m2.j("MicroMsg.NewAiImageHandler", "destroy NewAiImageHandler", null);
        m mVar = this.f425592h;
        mVar.getClass();
        m2.j("MicroMsg.AiScanImageGetProductManager", "getProduct cancel", null);
        mVar.f425565g = true;
        ((t0) t0.f344539d).h(new c(mVar), "AiScanImageGetProductManager");
        o oVarF = f();
        synchronized (oVarF.f425570c) {
            oVarF.f425570c.clear();
        }
        synchronized (Integer.valueOf(oVarF.f425568a)) {
            oVarF.f425568a = 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final oh5.l e(byte[] yuv, int i16, int i17, Point yuvSize) {
        Object[] objArr;
        int i18;
        int i19;
        String str;
        byte[] bArr;
        String str2;
        byte[] bArrA = null;
        int i26 = -1;
        if (i17 != 1) {
            if (i16 == 1) {
                objArr = 0;
                i3 i3Var = i3.f254922a;
                kotlin.jvm.internal.o.g(yuv, "yuv");
                kotlin.jvm.internal.o.g(yuvSize, "yuvSize");
                long jCurrentTimeMillis = System.currentTimeMillis();
                byte[] bArrA2 = i3.a(yuv, 17, yuvSize, 70, null, 16, null);
                m2.j("MicroMsg.ScanYuvUtils", "convertYUVToWxam yuv2jpg cost: %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                if (bArrA2 != null) {
                    i3 i3Var2 = i3.f254922a;
                    String strB = i3Var2.b("temp_" + System.currentTimeMillis() + ResourcesUtils.JPG);
                    w6.T(strB, bArrA2, 0, bArrA2.length);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    String strB2 = i3Var2.b("temp_" + System.currentTimeMillis() + ".wxam");
                    int iYa = ((nt1.z) ((qt1.u) n0.c(qt1.u.class))).ya(strB, strB2, 4);
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    byte[] bArrO = iYa == 0 ? w6.O(strB2, 0, -1) : null;
                    Object[] objArr2 = new Object[4];
                    objArr2[0] = Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2);
                    i18 = 1;
                    objArr2[1] = Integer.valueOf(bArrA2.length);
                    objArr2[2] = bArrO != null ? Integer.valueOf(bArrO.length) : null;
                    objArr2[3] = Integer.valueOf(iYa);
                    m2.j("MicroMsg.ScanYuvUtils", "convertYUVToWxam pic2Wxam cost: %s, jpgSize: %s, wxamSize: %s, ret: %s", objArr2);
                    w6.h(strB);
                    w6.h(strB2);
                    bArrA = bArrO;
                } else {
                    i18 = 1;
                    bArrA = null;
                }
                i26 = 2;
            } else if (i16 != 2) {
                i18 = 1;
                objArr = 0;
            } else {
                i3 i3Var3 = i3.f254922a;
                kotlin.jvm.internal.o.g(yuv, "rgba");
                kotlin.jvm.internal.o.g(yuvSize, "imageSize");
                String strB3 = i3.f254922a.b("temp_" + System.currentTimeMillis() + ".wxam");
                System.currentTimeMillis();
                int i27 = yuvSize.x;
                int i28 = yuvSize.y;
                int errorCode = ((IWXGFJNIService) n0.c(IWXGFJNIService.class)).getErrorCode();
                if (errorCode == 0) {
                    i19 = 2;
                    str = strB3;
                    byte[] bArr2 = null;
                    errorCode = ((IWXGFJNIService) n0.c(IWXGFJNIService.class)).pic2WxamWithWH(w6.i(strB3, true), yuv, yuv.length, 7, 37, i27, i28, i27, i28, 0, ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_wxam_enc_report_a, 0), 4);
                    bArr = bArr2;
                    if (w6.l(str) <= 0) {
                        errorCode = -10;
                        bArr = bArr2;
                    }
                } else {
                    i19 = 2;
                    str = strB3;
                    bArr = null;
                }
                System.currentTimeMillis();
                if (errorCode == 0) {
                    str2 = str;
                    bArrA = w6.O(str2, 0, -1);
                } else {
                    str2 = str;
                    bArrA = bArr;
                }
                w6.h(str2);
                i26 = i19;
                i18 = 1;
                objArr = bArr;
            }
            if (bArrA == null) {
                m2.e("MicroMsg.NewAiImageHandler", "convertYUVToWxam failed use jpeg", objArr);
                l2 l2Var = l2.f149650a;
                g0.INSTANCE.y(1259, 90);
                if (i16 == i18) {
                    bArrA = i3.a(yuv, 17, yuvSize, 70, null, 16, null);
                    i26 = 3;
                }
            }
        } else if (i16 == 1) {
            bArrA = i3.a(yuv, 17, yuvSize, 70, null, 16, null);
            i26 = 1;
        }
        return new oh5.l(bArrA, Integer.valueOf(i26));
    }

    public final o f() {
        return (o) ((oh5.n) this.f425593i).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    @Override // wn3.d
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(long r23, xn3.d0 r25) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xn3.w.b(long, xn3.d0):void");
    }
}
