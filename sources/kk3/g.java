package kk3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;

/* loaded from: classes4.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final g f290931d = new g();

    @Override // java.lang.Runnable
    public final void run() {
        Iterable<x1> iterableT;
        Iterable<x1> iterableT2;
        String strB = h.f290933a.b("capture");
        boolean zK = w6.k(strB);
        m2.j("MicroMsg.MediaFilePathUtil", "captureDir:" + strB + " exist:" + zK, null);
        int i16 = 0;
        if (zK && (iterableT2 = w6.t(strB, false)) != null) {
            int i17 = 0;
            for (x1 x1Var : iterableT2) {
                m2.j("MicroMsg.MediaFilePathUtil", "index:" + i17 + "  path:" + x1Var.f199917a + " size:" + x1Var.f199919c, null);
                i17++;
            }
        }
        String strB2 = h.f290933a.b("edit");
        boolean zK2 = w6.k(strB2);
        m2.j("MicroMsg.MediaFilePathUtil", "editDir:" + zK2 + " exist:" + zK2, null);
        if (!zK2 || (iterableT = w6.t(strB2, false)) == null) {
            return;
        }
        for (x1 x1Var2 : iterableT) {
            m2.j("MicroMsg.MediaFilePathUtil", "index:" + i16 + "  path:" + x1Var2.f199917a + " size:" + x1Var2.f199919c, null);
            i16++;
        }
    }
}
