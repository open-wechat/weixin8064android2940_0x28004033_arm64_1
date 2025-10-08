package h21;

import android.util.Pair;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes8.dex */
public class z3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f258427d;

    /* renamed from: e */
    public final /* synthetic */ boolean f258428e;

    /* renamed from: f */
    public final /* synthetic */ j4 f258429f;

    /* renamed from: g */
    public final /* synthetic */ i4 f258430g;

    public z3(String str, boolean z16, j4 j4Var, i4 i4Var) {
        this.f258427d = str;
        this.f258428e = z16;
        this.f258429f = j4Var;
        this.f258430g = i4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        PBool pBool = new PBool();
        boolean z16 = this.f258428e;
        String str = this.f258427d;
        Pair pairI = com.tencent.mm.plugin.appbrand.config.p.i(str, z16 && com.tencent.mm.plugin.appbrand.config.p.k(str), null, new y3(this), pBool);
        i4 i4Var = this.f258430g;
        if (i4Var != null) {
            Object obj = pairI.second;
            i4Var.a(obj == null ? h4.RET_HIT_FREQUENCY_LIMIT : (((com.tencent.mm.modelbase.f) obj).f66520a == 0 && ((com.tencent.mm.modelbase.f) obj).f66521b == 0) ? pBool.value ? h4.RET_UPDATED : h4.RET_NO_UPDATE : h4.RET_CGI_FAIL, (b5) pairI.first);
        }
    }
}
