package x03;

import com.tencent.mm.sdk.platformtools.k6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public class h0 implements k6 {

    /* renamed from: d, reason: collision with root package name */
    public byte[] f419228d;

    /* renamed from: e, reason: collision with root package name */
    public String f419229e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f419230f;

    /* renamed from: g, reason: collision with root package name */
    public final int f419231g;

    /* renamed from: h, reason: collision with root package name */
    public final int f419232h;

    /* renamed from: i, reason: collision with root package name */
    public final String f419233i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i0 f419234m;

    public h0(i0 i0Var, boolean z16, String str, String str2) {
        this.f419234m = i0Var;
        this.f419229e = "";
        this.f419230f = true;
        this.f419230f = z16;
        this.f419231g = i0Var.f419240h;
        this.f419232h = i0Var.f419241i;
        this.f419229e = str;
        while (true) {
            int i16 = this.f419231g;
            int i17 = this.f419232h;
            if (i16 * i17 <= 270000) {
                break;
            }
            this.f419231g = (int) (i16 / 1.2d);
            this.f419232h = (int) (i17 / 1.2d);
        }
        this.f419233i = str2;
        Object[] objArr = new Object[2];
        objArr[0] = str;
        boolean z17 = x8.f182599a;
        objArr[1] = str2 == null ? "" : str2;
        m2.j("MicroMsg.StaticMapServer", "get url %s %s", objArr);
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() throws Throwable {
        byte[] bArrT0 = x8.t0(this.f419229e);
        this.f419228d = bArrT0;
        if (bArrT0 == null) {
            return true;
        }
        w6.T(this.f419233i, bArrT0, 0, bArrT0.length);
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() throws NoSuchAlgorithmException {
        StringBuilder sb6 = new StringBuilder("http onPostExecute ");
        sb6.append(this.f419228d == null);
        sb6.append(" isGoole: ");
        boolean z16 = this.f419230f;
        sb6.append(z16);
        m2.j("MicroMsg.StaticMapServer", sb6.toString(), null);
        byte[] bArr = this.f419228d;
        i0 i0Var = this.f419234m;
        if (bArr != null) {
            String str = i0.f419235m;
            i0Var.b(true, 0);
            return false;
        }
        if (!z16) {
            String str2 = i0.f419235m;
            i0Var.b(false, 0);
            return false;
        }
        if (i0Var.f419238f == null) {
            i0Var.b(false, 0);
            return false;
        }
        String str3 = String.format(i0.f419235m, Integer.valueOf(this.f419231g), Integer.valueOf(this.f419232h), Float.valueOf(i0Var.f419238f.f438235b), Float.valueOf(i0Var.f419238f.f438234a), Integer.valueOf(i0Var.f419238f.f438236c));
        this.f419229e = str3;
        i0Var.f419236d.a(new h0(i0Var, false, str3, i0.a(i0Var.f419238f)));
        return false;
    }
}
