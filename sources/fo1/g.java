package fo1;

import android.view.View;
import bv4.n0;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.o0;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import d30.c0;

/* loaded from: classes13.dex */
public class g extends e {

    /* renamed from: f */
    public String f232285f;

    @Override // fo1.a
    public int h() {
        return 2;
    }

    @Override // fo1.a
    public void k(View view, a aVar) {
        go1.d.d(((com.tencent.mm.plugin.choosemsgfile.logic.ui.a) this.f232273a).f90142d.getContext(), view, aVar);
    }

    @Override // fo1.e
    public String m() {
        if (this.f232285f == null) {
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            o0 o0VarYa = c2.ya();
            i8 i8Var = this.f232274b;
            String strP3 = o0VarYa.p3(i8Var, i8Var.I0(), false);
            this.f232285f = strP3;
            if (!x8.K0(strP3) && !this.f232285f.endsWith("hd")) {
                if (w6.k(this.f232285f + "hd")) {
                    this.f232285f += "hd";
                }
            }
        }
        return this.f232285f;
    }
}
