package gk1;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.s6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f247876d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f247877e;

    public p(String str, di5.l lVar) {
        this.f247876d = str;
        this.f247877e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f247876d;
        di5.l lVar = this.f247877e;
        try {
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                lVar.invoke("");
                return;
            }
            r6 r6Var = new r6(str + "/LocalDraft");
            if (!r6Var.m()) {
                lVar.invoke("");
                return;
            }
            Charset charsetForName = Charset.forName(rv.f32703b);
            kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
            lVar.invoke(s6.a(r6Var, charsetForName));
        } catch (Exception e16) {
            m2.n("BizPersonalDraftFeatureService", e16, "readDraft exception", new Object[0]);
            lVar.invoke("");
        }
    }
}
