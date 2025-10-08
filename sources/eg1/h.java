package eg1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import dg1.i;
import p53.t0;
import wq4.gc;
import zf1.l;

/* loaded from: classes7.dex */
public class h implements i {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f221190a = {35, 33, 65, 77, 82, 10, 2, 35, 33};

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f221191b = {35, 33, 65, 77, 82, 10, 35, 33};

    @Override // dg1.i
    public boolean a(gc gcVar, i8 i8Var) {
        if (i8Var.C2()) {
            m2.j("MicroMsg.FastBackupItemVoice", "complementMediaFile, msg.isClean", null);
            return false;
        }
        if (i8Var.getType() == 34) {
            String strOb = ((y40.b) ((t0) n0.c(t0.class))).ob(i8Var, i8Var.I0(), null, false);
            m2.j("MicroMsg.FastBackupItemVoice", "complementMediaFile, existFullPath = " + strOb + ", len = " + w6.l(strOb), null);
            if (w6.l(strOb) == 0) {
                l.F(gcVar, 9, strOb);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011a  */
    @Override // dg1.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int b(java.lang.String r17, wq4.gc r18, com.tencent.mm.storage.i8 r19, dg1.a r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eg1.h.b(java.lang.String, wq4.gc, com.tencent.mm.storage.i8, dg1.a):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0162 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0163  */
    @Override // dg1.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int c(wq4.gc r18, boolean r19, com.tencent.mm.storage.i8 r20, java.lang.String r21, java.util.LinkedList r22, boolean r23) throws org.xmlpull.v1.XmlPullParserException, java.lang.IllegalStateException, java.io.IOException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eg1.h.c(wq4.gc, boolean, com.tencent.mm.storage.i8, java.lang.String, java.util.LinkedList, boolean):int");
    }
}
