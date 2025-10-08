package gp1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import dm.f;
import dm.g;
import dm.j;
import java.io.ByteArrayOutputStream;
import java.util.Map;
import nt0.w1;

/* loaded from: classes10.dex */
public class c implements j {

    /* renamed from: f, reason: collision with root package name */
    public static c f255135f;

    /* renamed from: d, reason: collision with root package name */
    public Map f255136d;

    /* renamed from: e, reason: collision with root package name */
    public String f255137e;

    public static String b() {
        return vj0.b.D() + "wallet/img/";
    }

    public static c c() {
        if (f255135f == null) {
            f255135f = new c();
        }
        return f255135f;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, f fVar, g gVar, boolean z16) {
        m2.j("MicroMsg.QrRewardCdnDownloadHelper", "cdn callback, id: %s, ret: %s, sceneResult: %s", str, Integer.valueOf(i16), gVar);
        x3.h(new a(this, str, gVar, i16));
        return 0;
    }

    public String a() {
        if (x8.K0(this.f255137e)) {
            this.f255137e = z2.a(w1.s() + "_reward_img");
        }
        return this.f255137e;
    }

    public boolean d() {
        z7 z7VarA = z7.a(b() + a());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a()) {
            return z2VarO.f199952a.B(z2VarO.f199953b);
        }
        return false;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
