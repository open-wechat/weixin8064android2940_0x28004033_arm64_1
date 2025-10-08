package bu0;

import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes7.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f17839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f17840e;

    public g1(String str, String str2) {
        this.f17839d = str;
        this.f17840e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        h1 h1VarTa = x2.Ta();
        h1VarTa.getClass();
        String str = this.f17839d;
        boolean zK0 = x8.K0(str);
        String str2 = this.f17840e;
        if (zK0 || x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BrandLogic", "pushing for brand " + str + ", url " + str2, null);
            return;
        }
        HashMap map = (HashMap) h1VarTa.f17853b;
        if (x8.H1(x8.q1((Integer) map.get(str))) < 300) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandLogic", "downloading interval less than 5 mins for " + str, null);
            return;
        }
        map.put(str, Integer.valueOf((int) x8.i1()));
        m6 m6Var = h1VarTa.f17855d;
        if (m6Var == null || m6Var.b()) {
            h1VarTa.f17855d = new m6(1, "brand-logic", 1);
        }
        h1VarTa.f17855d.a(new i1(str, j1.a(str, str2)));
    }
}
