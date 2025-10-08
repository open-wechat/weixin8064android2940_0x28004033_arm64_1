package kg0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public class c implements xf0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f289151a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f289152b;

    public c(a aVar, String str) {
        this.f289151a = aVar;
        this.f289152b = str;
    }

    @Override // xf0.b
    public void a() {
        pg0.e.a(11L);
        m2.e("Kara.ModelManager", "download file %s", this.f289151a.toString());
    }

    @Override // xf0.b
    public void b(String str) throws Throwable {
        pg0.e.a(10L);
        String strQ = w6.q(str);
        a aVar = this.f289151a;
        if (!aVar.f289148b.equals(strQ)) {
            pg0.e.a(13L);
            m2.e("Kara.ModelManager", "md5 check fail %s %s", aVar.toString(), strQ);
            z7 z7VarA = z7.a(str);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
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
        pg0.e.a(12L);
        m2.j("Kara.ModelManager", "download succ %s", aVar.toString());
        z7 z7VarA2 = z7.a(str);
        String str3 = z7VarA2.f199965f;
        if (str3 != null) {
            String strK2 = e8.k(str3, false, false);
            if (!str3.equals(strK2)) {
                z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
        if (z2VarO2.a() ? z2VarO2.f199952a.B(z2VarO2.f199953b) : false) {
            String str4 = this.f289152b;
            if (xf0.d.a(str, str4)) {
                pg0.e.a(14L);
                m2.j("Kara.ModelManager", "decompress succ save: %s", str4);
            } else {
                pg0.e.a(15L);
                m2.e("Kara.ModelManager", "decompress fail %s", str4);
            }
        }
    }
}
