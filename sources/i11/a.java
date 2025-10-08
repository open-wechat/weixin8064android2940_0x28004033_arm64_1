package i11;

import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z7;
import h11.k;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import rj.v;
import wk5.i0;

@cv4.b
/* loaded from: classes6.dex */
public final class a extends w implements k {

    /* renamed from: d, reason: collision with root package name */
    public final String f266193d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f266194e = new HashSet();

    public a() {
        String str;
        synchronized (vj0.b.class) {
            str = vj0.b.D() + "appbrand/appBrandXnetModelCache/";
        }
        r6 r6VarJ = r6.j(new File(str));
        if (r6VarJ == null) {
            this.f266193d = "";
            return;
        }
        String strO = r6VarJ.o();
        o.f(strO, "getAbsolutePath(...)");
        this.f266193d = strO;
        if (i0.m(strO, "/", false, 2, null)) {
            return;
        }
        this.f266193d = strO + '/';
    }

    public void aa(String appid) {
        o.g(appid, "appid");
        this.f266194e.remove(appid);
        m2.j("MicroMsg.AppBrandXNetModelCache", "[clear] result" + w6.g(da(appid), true) + " appid:" + appid, null);
    }

    public String da(String appid) {
        x1 x1VarM;
        o.g(appid, "appid");
        int iT3 = ((s11.e) n0.c(s11.e.class)).t3(appid);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f266193d);
        sb6.append(z2.a(new v(iT3) + '#' + appid));
        String string = sb6.toString();
        HashSet hashSet = this.f266194e;
        if (!hashSet.contains(appid)) {
            z7 z7VarA = z7.a(string);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            b3 b3Var = a3.f199467a;
            com.tencent.mm.vfs.z2 z2VarO = b3Var.o(z7VarA, null);
            if ((!z2VarO.a() || (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) == null || x1VarM.f199922f) ? false : true) {
                w6.h(string);
            }
            z7 z7VarA2 = z7.a(string);
            String str2 = z7VarA2.f199965f;
            if (str2 != null) {
                String strK2 = e8.k(str2, false, false);
                if (!str2.equals(strK2)) {
                    z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO2 = b3Var.o(z7VarA2, null);
            if (!(z2VarO2.a() ? z2VarO2.f199952a.B(z2VarO2.f199953b) : false)) {
                w6.v(string);
            }
            hashSet.add(string);
        }
        return string;
    }

    public long fa(String appid) {
        Long lValueOf;
        o.g(appid, "appid");
        Iterable iterableT = w6.t(da(appid), true);
        if (iterableT != null) {
            Iterator it = iterableT.iterator();
            long j16 = 0;
            while (it.hasNext()) {
                j16 += ((x1) it.next()).f199920d;
            }
            lValueOf = Long.valueOf(j16);
        } else {
            lValueOf = null;
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 0L;
    }
}
