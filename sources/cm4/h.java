package cm4;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.Iterator;
import wq4.zn0;

/* loaded from: classes6.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final String f25326a = "http://" + w9.a(R.string.fxy) + "/jsserver.js?wechat_pkgid=jscore_lib";

    /* renamed from: b, reason: collision with root package name */
    public static x f25327b;

    public static void a(dc0.s sVar) {
        com.tencent.mm.plugin.wepkg.model.o oVar;
        if (sVar != null) {
            x xVar = new x();
            f25327b = xVar;
            xVar.e(f25326a, true, false);
            com.tencent.mm.plugin.wepkg.model.s sVar2 = f25327b.f25349e;
            String string = null;
            if (sVar2 != null && (oVar = sVar2.f178247e) != null) {
                if (x8.L0(oVar.f178235f) || oVar.f178233d < 4) {
                    m2.e("MicroMsg.Wepkg.WePkgReader", "getAllCode, mFileIndexList is null", null);
                } else {
                    StringBuilder sb6 = new StringBuilder();
                    Iterator it = oVar.f178235f.iterator();
                    while (it.hasNext()) {
                        zn0 zn0Var = (zn0) it.next();
                        if (!oVar.e(zn0Var.f416239g)) {
                            try {
                                String strD = zc1.h.d(new hm4.b(oVar.f178230a, oVar.f178233d + zn0Var.f416237e, zn0Var.f416238f));
                                if (strD != null) {
                                    sb6.append("\n");
                                    sb6.append(strD);
                                }
                            } catch (IOException e16) {
                                m2.e("MicroMsg.Wepkg.WePkgReader", "getAllCode: " + e16.getMessage(), null);
                            }
                        }
                    }
                    string = sb6.toString();
                }
            }
            sVar.a(string);
        }
    }
}
