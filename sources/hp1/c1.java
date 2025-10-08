package hp1;

import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import com.tencent.mm.ui.nk;

/* loaded from: classes6.dex */
public class c1 implements com.tencent.mm.ui.tools.w3 {

    /* renamed from: d */
    public final /* synthetic */ CollectMainUI f263879d;

    public c1(CollectMainUI collectMainUI) {
        this.f263879d = collectMainUI;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        boolean z17 = i16 > 0;
        CollectMainUI collectMainUI = this.f263879d;
        collectMainUI.U1 = z17;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = collectMainUI.J1;
        if (o3Var == null || !o3Var.h()) {
            return;
        }
        int i17 = nk.b(collectMainUI.getContext()).y;
        if (i16 > 0) {
            if (i16 * 2 < i17) {
                collectMainUI.J1.t((i17 - is4.a.b(collectMainUI.getContext(), 56)) - i16);
            }
        } else if (collectMainUI.V1) {
            collectMainUI.J1.t(collectMainUI.T1);
        } else {
            collectMainUI.J1.t(collectMainUI.S1);
        }
    }
}
