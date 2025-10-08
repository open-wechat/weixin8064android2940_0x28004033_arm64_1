package rv2;

import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public final class l4 {
    public final yu2.a a(vt2.k1 k1Var, String str, String str2) {
        r6 r6Var = new r6(k1Var.f386086c);
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        String strA = rj.k.a(r6Var);
        String str3 = k1Var.f386084a + '_' + strA + ".mp4";
        Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(k1Var.f386086c, 2);
        String str4 = str + ("cover_" + strA + ".png");
        String str5 = str + str3;
        if (bitmapCreateVideoThumbnail != null && !bitmapCreateVideoThumbnail.isRecycled()) {
            try {
                com.tencent.mm.sdk.platformtools.x.z0(bitmapCreateVideoThumbnail, 100, Bitmap.CompressFormat.PNG, str4, true);
            } catch (IOException unused) {
            }
        }
        com.tencent.mm.feature.sight.api.o oVar = (com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class);
        String str6 = k1Var.f386086c;
        ((n90.e) oVar).getClass();
        int iA = com.tencent.mm.plugin.sight.base.e.c(str6, true).a();
        if (w6.d(k1Var.f386086c, str5, false) == -1) {
            return null;
        }
        yu2.a aVar = new yu2.a();
        aVar.field_fileId = strA;
        aVar.field_userId = str2;
        aVar.field_appId = k1Var.f386084a;
        aVar.field_appName = k1Var.f386085b;
        aVar.field_filePath = str5;
        aVar.field_orgFilePath = k1Var.f386086c;
        aVar.field_coverPath = str4;
        aVar.field_extJsonData = k1Var.f386087d;
        aVar.field_createTime = System.currentTimeMillis();
        aVar.field_durationSec = iA;
        aVar.field_title = k1Var.f386088e;
        aVar.field_desc = k1Var.f386089f;
        return aVar;
    }

    public final void b(List videoList, int i16) {
        kotlin.jvm.internal.o.g(videoList, "videoList");
        ArrayList arrayList = new ArrayList(ph5.d0.q(videoList, 10));
        Iterator it = videoList.iterator();
        while (it.hasNext()) {
            yu2.a aVar = (yu2.a) it.next();
            zt2.c cVar = new zt2.c();
            cVar.f447385d = aVar.field_fileId;
            cVar.f447387f = aVar.field_appId;
            cVar.f447386e = aVar.field_extJsonData;
            arrayList.add(cVar);
        }
        zt2.d dVar = new zt2.d();
        dVar.f447388d = i16;
        dVar.f447389e = new LinkedList(arrayList);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = dVar;
        lVar.f66575b = new zt2.e();
        lVar.f66576c = "/cgi-bin/mmgame-bin/reportlocalwxagvideo";
        lVar.f66577d = 25686;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new j4(dVar));
    }
}
