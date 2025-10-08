package ae3;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.youtu.YTBizPalmRegister;
import java.util.concurrent.ConcurrentHashMap;
import wk5.n0;

/* loaded from: classes13.dex */
public final class t {

    /* renamed from: a */
    public static final t f2739a = new t();

    /* renamed from: b */
    public static final ConcurrentHashMap f2740b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f2741c = new ConcurrentHashMap();

    public final void a(String str, Integer num, String str2, be3.h hVar, be3.g gVar) {
        byte[] bArr;
        byte[] bArr2;
        if (hVar != null) {
            YTBizPalmRegister.ImageDataResult imageDataResult = hVar.f14748b;
            YTBizPalmRegister.ImageDataResult imageDataResult2 = hVar.f14749c;
            if (imageDataResult != null || imageDataResult2 != null) {
                int length = (imageDataResult == null || (bArr2 = imageDataResult.data) == null) ? 0 : bArr2.length;
                int length2 = (imageDataResult2 == null || (bArr = imageDataResult2.data) == null) ? 0 : bArr.length;
                m2.j("MicroMsg.PalmReportHelper", "[doPalmResultReport] registerImgSize:" + length + ", liveImgSize:" + length2, null);
                g0 g0Var = g0.INSTANCE;
                Object[] objArr = new Object[7];
                objArr[0] = str;
                objArr[1] = Integer.valueOf(num != null ? num.intValue() : 0);
                objArr[2] = str2 == null ? "" : str2;
                objArr[3] = "palm_image_info";
                objArr[4] = 0;
                objArr[5] = Integer.valueOf(length);
                objArr[6] = Integer.valueOf(length2);
                g0Var.c(31121, objArr);
            }
        }
        if (gVar != null) {
            String str3 = gVar.f14743a;
            if (str3 == null || n0.K(str3)) {
                return;
            }
            long jL = w6.l(gVar.f14743a);
            m2.j("MicroMsg.PalmReportHelper", "[doPalmResultReport] videoSize:" + jL, null);
            g0 g0Var2 = g0.INSTANCE;
            Object[] objArr2 = new Object[6];
            objArr2[0] = str;
            objArr2[1] = Integer.valueOf(num != null ? num.intValue() : 0);
            objArr2[2] = str2 != null ? str2 : "";
            objArr2[3] = "palm_video_info";
            objArr2[4] = 0;
            objArr2[5] = Long.valueOf(jL);
            g0Var2.c(31121, objArr2);
        }
    }

    public final void b(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        m2.j("MicroMsg.PalmReportHelper", "[onCdnUploadStart] mediaId:" + str, null);
        ConcurrentHashMap concurrentHashMap = f2741c;
        boolean z16 = x8.f182599a;
        concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public final void c(String str, String str2, Integer num, String str3, Integer num2) {
        if (str == null || str.length() == 0) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = f2740b;
        Long l16 = (Long) concurrentHashMap.get(str);
        if (l16 == null) {
            m2.e("MicroMsg.PalmReportHelper", "[onCgiRequestFinished] error, requestId:" + str + ", not start but end!", null);
            return;
        }
        long jLongValue = l16.longValue();
        concurrentHashMap.remove(str);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
        m2.j("MicroMsg.PalmReportHelper", "[onCgiRequestFinished] requestId:" + str + ", cost:" + jCurrentTimeMillis + "ms, errCode:" + num + ", errMsg:" + str3 + ", respSize:" + num2, null);
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[8];
        if (str2 == null) {
            str2 = "";
        }
        objArr[0] = str2;
        objArr[1] = Integer.valueOf(num != null ? num.intValue() : 0);
        if (str3 == null) {
            str3 = "";
        }
        objArr[2] = str3;
        objArr[3] = "palm_cgi_request_ret";
        objArr[4] = Long.valueOf(jCurrentTimeMillis);
        objArr[5] = Integer.valueOf(num2 != null ? num2.intValue() : 0);
        objArr[6] = 0;
        objArr[7] = str;
        g0Var.c(31121, objArr);
    }

    public final void d(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        m2.j("MicroMsg.PalmReportHelper", "[onCgiRequestStart] requestId:" + str, null);
        ConcurrentHashMap concurrentHashMap = f2740b;
        boolean z16 = x8.f182599a;
        concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public final void e(String str, String str2, String str3, Integer num, Long l16) {
        if (str == null || str.length() == 0) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = f2741c;
        Long l17 = (Long) concurrentHashMap.get(str);
        if (l17 == null) {
            m2.e("MicroMsg.PalmReportHelper", "[onCndUploadFinished] error, mediaId:" + str + ", not start but end!", null);
            return;
        }
        long jLongValue = l17.longValue();
        concurrentHashMap.remove(str);
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
        m2.j("MicroMsg.PalmReportHelper", "[onCndUploadFinished] mediaId:" + str + ", cost:" + jCurrentTimeMillis + "ms, errCode:" + num + ", fileSize:" + l16, null);
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[8];
        if (str3 == null) {
            str3 = "";
        }
        objArr[0] = str3;
        objArr[1] = Integer.valueOf(num != null ? num.intValue() : 0);
        objArr[2] = "";
        objArr[3] = "palm_cdn_upload_ret";
        objArr[4] = Long.valueOf(jCurrentTimeMillis);
        objArr[5] = Long.valueOf(l16 != null ? l16.longValue() : 0L);
        objArr[6] = 0;
        objArr[7] = str2;
        g0Var.c(31121, objArr);
    }
}
