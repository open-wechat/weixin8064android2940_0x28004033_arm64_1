package hg0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import pg0.e;
import xf0.d;

/* loaded from: classes6.dex */
public class a implements xf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f261301a;

    public a(String str) {
        this.f261301a = str;
    }

    @Override // xf0.b
    public void a() {
        m2.e("Kara.XgboostEnv", "download fail", null);
    }

    @Override // xf0.b
    public void b(String str) throws Throwable {
        String strQ = w6.q(str);
        String str2 = this.f261301a;
        if (!str2.equals(strQ)) {
            e.a(13L);
            m2.e("Kara.XgboostEnv", "md5 check fail %s %s", str2, strQ);
            z7 z7VarA = z7.a(str);
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
                if (!str3.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (z2VarO.a()) {
                z2VarO.f199952a.e(z2VarO.f199953b);
                return;
            }
            return;
        }
        m2.j("Kara.XgboostEnv", "download succ", null);
        z7 z7VarA2 = z7.a(str);
        String str4 = z7VarA2.f199965f;
        if (str4 != null) {
            String strK2 = e8.k(str4, false, false);
            if (!str4.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
        if (z2VarO2.a() ? z2VarO2.f199952a.B(z2VarO2.f199953b) : false) {
            String str5 = b.f261303b;
            if (d.a(str, str5)) {
                e.a(14L);
                m2.j("Kara.XgboostEnv", "decompress succ save: %s", str5);
            } else {
                e.a(15L);
                m2.e("Kara.XgboostEnv", "decompress fail %s", str5);
            }
        }
    }
}
