package uv0;

import android.os.Looper;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public class o {

    /* renamed from: e */
    public static o f376226e;

    /* renamed from: a */
    public final m6 f376227a;

    /* renamed from: b */
    public String f376228b;

    /* renamed from: c */
    public final byte[] f376229c;

    /* renamed from: d */
    public final u0 f376230d;

    public o() {
        i iVar = new i(this);
        this.f376227a = new m6(1, "speex_worker", 1);
        this.f376229c = new byte[0];
        this.f376230d = new n(this);
        iVar.alive();
    }

    public static o b() {
        if (f376226e == null) {
            f376226e = new o();
        }
        return f376226e;
    }

    public final r6 a(int i16, int i17) {
        r6 r6Var = new r6(c.a());
        if (!r6Var.m() || !r6Var.w()) {
            return null;
        }
        r6[] r6VarArrE = r6Var.E();
        r6 r6Var2 = null;
        for (int i18 = 0; r6VarArrE != null && i18 < r6VarArrE.length; i18++) {
            r6Var2 = r6VarArrE[i18];
            if (r6Var2 != null && r6Var2.x()) {
                r6Var2.t();
                String strT = r6Var2.t();
                long jZ = r6Var2.z();
                if (r6Var2.getName().endsWith(".spx")) {
                    if (jZ >= i16 && jZ <= i17) {
                        break;
                    }
                    w6.h(strT);
                }
                r6Var2 = null;
            }
        }
        return r6Var2;
    }

    public void c() {
        if (w4.y(a3.f181960a)) {
            new q3(Looper.getMainLooper()).postDelayed(new m(this), 100L);
        }
    }
}
