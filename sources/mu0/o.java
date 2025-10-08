package mu0;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import nt0.g9;
import nt0.o9;

@cv4.b
/* loaded from: classes7.dex */
public class o extends bv4.w {
    public static synchronized o da() {
        return (o) n0.c(o.class);
    }

    public final boolean aa(i8 i8Var) {
        if (i8Var == null) {
            m2.s("MicroMsg.SubCoreAutoDownload", "this message is null.", null);
            return false;
        }
        o9 o9VarW = g9.w(i8Var.G);
        if (o9VarW == null) {
            m2.j("MicroMsg.SubCoreAutoDownload", "this message had no msg source.", null);
            return true;
        }
        String str = o9VarW.f314381r;
        if (x8.K0(str)) {
            m2.j("MicroMsg.SubCoreAutoDownload", "this message had no not auto download time range config.", null);
            return true;
        }
        if (b.a(str)) {
            m2.j("MicroMsg.SubCoreAutoDownload", "this message need control, can not auto download. timeRange : " + str, null);
            return false;
        }
        m2.j("MicroMsg.SubCoreAutoDownload", "this message need control, but it is not the time. timeRange: " + str, null);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean fa() {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mu0.o.fa():boolean");
    }
}
