package md2;

import com.tencent.mm.vfs.w6;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j0 {

    /* renamed from: a */
    public static final j0 f304071a = new j0();

    public final Object a(String str, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        if (z16 && w6.k(str)) {
            dm.l lVar = new dm.l();
            StringBuilder sb6 = new StringBuilder("upload_");
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
            lVar.field_mediaId = sb6.toString();
            lVar.field_fullpath = str;
            lVar.field_thumbpath = str;
            lVar.field_needStorage = true;
            lVar.field_fileType = 20304;
            lVar.field_appType = 292;
            lVar.field_bzScene = 2;
            lVar.A = 300;
            lVar.B = 300;
            lVar.field_priority = 2;
            lVar.f214949f = new g0(rVar);
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUploadUtil", "[uploadCryptoImage] upload " + str + " end", null);
            rVar.resumeWith(Result.m311constructorimpl(null));
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final Object b(String str, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        if (z16 && w6.k(str)) {
            dm.l lVar = new dm.l();
            StringBuilder sb6 = new StringBuilder("upload_");
            char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
            sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
            lVar.field_mediaId = sb6.toString();
            lVar.field_fullpath = str;
            lVar.field_thumbpath = str;
            lVar.field_needStorage = true;
            lVar.field_fileType = 20304;
            lVar.field_appType = 251;
            lVar.field_bzScene = 2;
            lVar.A = 300;
            lVar.B = 300;
            lVar.field_priority = 2;
            lVar.f214949f = new h0(rVar);
            ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).fa(lVar);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUploadUtil", "[uploadImage] upload " + str + " end", null);
            rVar.resumeWith(Result.m311constructorimpl(null));
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
