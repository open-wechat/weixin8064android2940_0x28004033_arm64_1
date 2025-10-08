package ln1;

import com.tencent.mm.sdk.platformtools.x3;
import tf1.l;
import tq4.jg;
import tq4.kg;
import tq4.rh;
import wq4.mk4;

/* loaded from: classes11.dex */
public class f implements l {
    @Override // tf1.l
    public void onAuthResponse(jg jgVar, kg kgVar, boolean z16) {
    }

    @Override // tf1.l
    public void onRegResponse(rh rhVar, String str, int i16, String str2, String str3, int i17) {
        mk4 mk4Var = rhVar.f366661a;
        if (mk4Var.f404969d != 0) {
            x3.h(new e(mk4Var.C, mk4Var.H, mk4Var.I));
        }
    }
}
