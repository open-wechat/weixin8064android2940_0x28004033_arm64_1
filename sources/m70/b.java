package m70;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.tmassistantsdk.downloadservice.DownloadTask;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import wk5.h0;
import wk5.i0;
import wk5.p0;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a */
    public static final b f302917a = new b();

    public static final boolean a(String str, String str2) throws IllegalAccessException, IllegalArgumentException, FileNotFoundException, InvocationTargetException {
        RandomAccessFile randomAccessFileB;
        if (str == null || str2 == null) {
            return false;
        }
        if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_ad_enable_apk_clickid_inject_android, -1) != 1) {
            m2.j("ApkInjectIdHelper", "inject id , not enable", null);
            return false;
        }
        String strC = a.f302915a.c(str2);
        m2.j("ApkInjectIdHelper", "inject id , downloadUrl=" + str2 + "  traceId=" + strC, null);
        String str3 = "";
        String string = r4.I("ad-apk-inject-mmkv", 2, null).getString(DownloadTask.AD_INJECT_KEY_PREFIX.concat(str2), "");
        Long lH = string != null ? h0.h(string) : null;
        m2.j("ApkInjectIdHelper", "get offset = " + lH, null);
        b bVar = f302917a;
        if (lH != null && lH.longValue() > 0) {
            if (!(strC == null || wk5.n0.K(strC))) {
                byte[] bytes = strC.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                for (int i16 = 0; i16 < Math.max(18 - bytes.length, 0); i16++) {
                    str3 = str3 + ' ';
                }
                if (bytes.length < 18) {
                    bytes = (strC + str3).getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                }
                try {
                    randomAccessFileB = w6.B(z7.a(str), true);
                } catch (FileNotFoundException e16) {
                    bVar.b(3, p0.y0(i0.t("error=" + p0.y0(oh5.a.b(new Throwable()), 1000) + "|url=" + str2, ",", ";", false, 4, null), 1500));
                    m2.n("ApkInjectIdHelper", e16, "openRandomAccess error!", new Object[0]);
                    randomAccessFileB = null;
                }
                try {
                    if (randomAccessFileB == null) {
                        bVar.b(3, p0.y0(i0.t("error=" + p0.y0(oh5.a.b(new Throwable()), 1000) + "|url=" + str2, ",", ";", false, 4, null), 1500));
                        m2.e("ApkInjectIdHelper", "can not readFile!", null);
                        return false;
                    }
                    try {
                        randomAccessFileB.seek(lH.longValue() - 10264);
                        randomAccessFileB.write(bytes, 0, bytes.length);
                        ai5.b.a(randomAccessFileB, null);
                        bVar.b(5, "inject success");
                        return true;
                    } finally {
                    }
                } catch (IOException unused) {
                    bVar.b(4, p0.y0(i0.t("error=" + p0.y0(oh5.a.b(new Throwable()), 1000) + "|url=" + str2, ",", ";", false, 4, null), 1500));
                    return false;
                }
            }
        }
        String strY0 = p0.y0(i0.t("error=" + p0.y0(oh5.a.b(new Throwable()), 1000) + "|url=" + str2, ",", ";", false, 4, null), 1500);
        boolean z16 = lH == null || lH.longValue() <= 0;
        boolean z17 = strC == null || wk5.n0.K(strC);
        if (z16 && z17) {
            bVar.b(0, strY0);
        } else if (z16) {
            bVar.b(1, strY0);
        } else if (z17) {
            bVar.b(2, strY0);
        }
        m2.j("ApkInjectIdHelper", "get offset null, no inject", null);
        return false;
    }

    public final void b(int i16, String str) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(19789, "ad_apk_inject_report", "" + i16, 0, 0, 0, "" + str);
        g0Var.y(TXLiveConstants.PLAY_EVT_RECV_FIRST_VIDEO_FRAME, i16);
    }
}
