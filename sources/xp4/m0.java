package xp4;

import android.graphics.BitmapFactory;

/* loaded from: classes14.dex */
public class m0 implements xu0.c {

    /* renamed from: a */
    public final int f426054a;

    public m0(int i16) {
        this.f426054a = i16;
    }

    @Override // xu0.c
    public yu0.b a(String str) {
        int i16 = this.f426054a;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            yu0.b bVarA = y.f426174a.a(str, false, new b0(i16));
            if (bVarA != null) {
                String str2 = bVarA.f439716e;
                byte[] bArr = bVarA.f439714c;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                x xVar = x.f426171a;
                if (vj.c.f() && xVar.d(str2) && vj.c.g(str)) {
                    if (bArr == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingBizImgDownloader", "response.data is null", null);
                        if (xVar.a(i16)) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 10L, 1L);
                        }
                        return b(str);
                    }
                    int i17 = bVarA.f439717f;
                    if (i17 > 0 && i17 != bArr.length) {
                        if (xVar.a(i16)) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 10L, 1L);
                        }
                        return b(str);
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    com.tencent.mm.graphics.e.b(bArr, 0, bArr.length, options);
                    if (options.outHeight >= 1 && options.outWidth >= 1) {
                        if (xVar.a(i16)) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1111L, 9L, 1L);
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingBizImgDownloader", "decode wxpic fail", null);
                    if (xVar.a(i16)) {
                        w.f426165a.b(str2, false);
                    }
                    if (xVar.d(str2)) {
                        if (!(str.length() == 0) && (i16 == 1 || i16 == 2 || i16 == 3)) {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17492, str, 2, 1, Integer.valueOf(i16));
                        }
                    }
                    return b(str);
                }
                if (com.tencent.mm.modelimage.o2.g()) {
                    if ((!(str2 == null || str2.length() == 0) && kotlin.jvm.internal.o.b(str2, "image/webp")) && vj.c.h(str)) {
                        z = true;
                    }
                }
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.idkeyStat(86L, 4L, jCurrentTimeMillis2, false);
                if (z) {
                    g0Var.idkeyStat(86L, 17L, jCurrentTimeMillis2, false);
                }
            }
            return bVarA;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingBizImgDownloader", "get image data failed.:%s", e16.toString());
            return new yu0.b((byte[]) null, 2, (String) null);
        }
    }

    public final yu0.b b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingBizImgDownloader", "tryToGetNormalImage after get WxPic failed", null);
        try {
            System.currentTimeMillis();
            yu0.b bVarA = y.f426174a.a(str, true, new b0(this.f426054a));
            if (bVarA == null) {
                return bVarA;
            }
            System.currentTimeMillis();
            return bVarA;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingBizImgDownloader", "get image data failed.:%s", e16.toString());
            return new yu0.b((byte[]) null, 2, (String) null);
        }
    }
}
