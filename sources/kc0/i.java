package kc0;

import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import kotlin.jvm.internal.o;
import lc0.q;
import rw.r;

@cv4.b
/* loaded from: classes.dex */
public final class i extends w implements q {
    public final boolean aa() {
        m2.j("MicroMsg.ScanPassportFeatureService", "[getFileFromCache] begin", null);
        String strFa = ((qw.a) ((r) n0.c(r.class))).fa(193, 1);
        if (strFa == null) {
            strFa = "";
        }
        boolean zFa = fa(strFa);
        m2.j("MicroMsg.ScanPassportFeatureService", "[getFileFromCache] cacheFilePath : " + strFa + ", saveRet\uff1a " + zFa, null);
        if (zFa) {
            m2.j("MicroMsg.ScanPassportFeatureService", "[getFileFromCache] success", null);
            return true;
        }
        m2.e("MicroMsg.ScanPassportFeatureService", "[getFileFromCache] failed", null);
        return false;
    }

    public String da() {
        return q7.b("scan_passport_model") + "/card.xnet";
    }

    public boolean fa(String originResourceFilePath) {
        o.g(originResourceFilePath, "originResourceFilePath");
        String strDa = da();
        if (!w6.k(originResourceFilePath)) {
            m2.e("MicroMsg.ScanPassportFeatureService", "[saveFiletoLocal] failed\uff1aoriginResourceFilePath not exist", null);
            return false;
        }
        z7 z7VarA = z7.a(originResourceFilePath);
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strQ = w6.q(z7VarA.toString());
        o.d(strQ);
        r4 r4VarG = r4.G();
        m2.j("MicroMsg.ScanPassportFeatureService", "[recordMd5] ".concat(strQ), null);
        r4VarG.putString("ScanPassportFeatureService.ScanPassportModelMd5", strQ);
        if (w6.k(strDa)) {
            m2.j("MicroMsg.ScanPassportFeatureService", "[saveFiletoLocal] targetFilePath fileExists exist, first delete file ", null);
            w6.h(strDa);
            ((i) ((q) n0.c(q.class))).getClass();
            g0.INSTANCE.kvStat(32227, "5,16," + System.currentTimeMillis() + ",0");
        } else {
            ((i) ((q) n0.c(q.class))).getClass();
            g0.INSTANCE.kvStat(32227, "5,14," + System.currentTimeMillis() + ",0");
        }
        w6.c(originResourceFilePath, strDa);
        return true;
    }
}
