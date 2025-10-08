package com.tencent.mm.modelimage;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class j {

    /* renamed from: a */
    public final HashMap f66949a = new HashMap();

    public void a(String str, boolean z16, d30.y yVar) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnImageService", "do load fail, url is empty", null);
            return;
        }
        Bitmap bitmapB = b(str);
        if (bitmapB != null && !bitmapB.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnImageService", "do load ok, url[%s], bitmap exists", str);
            if (yVar != null) {
                yVar.a(bitmapB, null);
                return;
            }
            return;
        }
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = Boolean.valueOf(bitmapB == null);
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnImageService", "try to download: url[%s], src bitmap is null[%B]", objArr);
        HashMap map = this.f66949a;
        if (map.containsKey(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CdnImageService", "contains url[%s]", str);
        } else {
            map.put(str, yVar);
            ot4.d.b(new i(str, map, z16), "CdnImageService_download");
        }
    }

    public Bitmap b(String str) {
        if (str != null && str.length() != 0) {
            return (Bitmap) ul.n.a(ul.n.b("local_cdn_img_cache"), str, null);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnImageService", "get fail, key is null", null);
        return null;
    }

    public void c(String str, Bitmap bitmap) {
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CdnImageService", "push fail, key is null", null);
        } else {
            ul.n.c("local_cdn_img_cache", str, bitmap);
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }
}
