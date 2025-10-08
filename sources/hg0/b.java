package hg0;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a */
    public static final String f261302a;

    /* renamed from: b */
    public static final String f261303b;

    static {
        String str = q7.b("PublicResource") + "/kara/fewshot/xgboost";
        f261302a = str;
        f261303b = str + "/libxgboost.so";
    }

    public static boolean a() {
        if (!tf0.a.b()) {
            m2.e("Kara.XgboostEnv", "need 64", null);
            return false;
        }
        String str = f261303b;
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
            m2.e("Kara.XgboostEnv", "so no exists", null);
            return false;
        }
        try {
            CsoLoader.g(str);
        } catch (Throwable unused) {
            m2.e("Kara.XgboostEnv", "so load error", null);
        }
        m2.j("Kara.XgboostEnv", "init succ", null);
        return true;
    }
}
