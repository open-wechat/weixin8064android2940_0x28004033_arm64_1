package fl3;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class m5 implements d30.l0 {

    /* renamed from: a, reason: collision with root package name */
    public static final m5 f231431a = new m5();

    @Override // d30.l0
    public final void a(String str, Bitmap bitmap, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UrlImageCacheService", "trydownload imgback end:" + str + " bitmap:" + bitmap + " exist:" + com.tencent.mm.vfs.w6.k(str2) + " len:" + com.tencent.mm.vfs.w6.l(str2), null);
        if (bitmap != null) {
            com.tencent.mm.vfs.w6.k(str2);
        }
    }
}
