package d64;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import d80.v1;
import e64.g2;
import e80.u0;
import kk3.c0;
import kotlin.jvm.internal.o;
import s54.w;
import wk5.n0;

/* loaded from: classes7.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f208437a = new l();

    public final String a(String str) {
        if (str == null || n0.K(str)) {
            return str;
        }
        ((v1) ((u0) bv4.n0.c(u0.class))).getClass();
        String strB = b(str, new r6(c0.f290904a.n()), 100);
        boolean zK = w6.k(strB);
        m2.j("MicroMsg.TextStatus.UploadPackHelper", "compressBigBitmap: " + strB + ", exist=" + zK, null);
        return (!zK || w6.l(strB) >= w6.l(str)) ? str : strB;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0251 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x023a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0158 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b(java.lang.String r27, com.tencent.mm.vfs.r6 r28, int r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 615
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d64.l.b(java.lang.String, com.tencent.mm.vfs.r6, int):java.lang.String");
    }

    public final boolean c(g2 g2Var) {
        o.g(g2Var, "<this>");
        if (g2Var.f219107f) {
            return true;
        }
        String str = g2Var.f219105d.f219021m;
        if (!(str == null || n0.K(str))) {
            String str2 = g2Var.f219105d.f219019h;
            if (!(str2 == null || n0.K(str2))) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(String str, String str2) {
        if (x8.K0(str) || x8.K0(str2)) {
            m2.e("MicroMsg.TextStatus.UploadPackHelper", "readBitmapAndSave: failed " + str + ", " + str2, null);
            return false;
        }
        m2.j("MicroMsg.TextStatus.UploadPackHelper", "readBitmapAndSave: ready " + str + " to " + str2, null);
        Bitmap bitmapB = w.b(str);
        if (bitmapB == null || bitmapB.getWidth() <= 0 || bitmapB.getHeight() <= 0) {
            m2.e("MicroMsg.TextStatus.UploadPackHelper", "readBitmapAndSave: originBitmap get failed", null);
            return false;
        }
        boolean zZ0 = x.z0(bitmapB, 100, Bitmap.CompressFormat.PNG, str2, false);
        m2.j("MicroMsg.TextStatus.UploadPackHelper", "readBitmapAndSave: saveResult=" + zZ0 + ", originBitmap [" + bitmapB.getWidth() + ',' + bitmapB.getHeight() + ']', null);
        return zZ0;
    }
}
