package hp1;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ba4;

/* loaded from: classes10.dex */
public class i1 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ k1 f263955d;

    public i1(k1 k1Var) {
        this.f263955d = k1Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        if (bp1.f.ga().sa()) {
            g4Var.add(0, 1, 0, R.string.b_1);
        } else {
            g4Var.add(0, 1, 0, R.string.b_c);
        }
        k1 k1Var = this.f263955d;
        if (k1Var.f263984d != null) {
            for (int i16 = 0; i16 < k1Var.f263984d.size(); i16++) {
                ba4 ba4Var = (ba4) k1Var.f263984d.get(i16);
                if (!x8.K0(ba4Var.f395390e)) {
                    g4Var.add(0, i16 + 1 + 1, 0, ba4Var.f395390e);
                }
            }
        }
    }
}
