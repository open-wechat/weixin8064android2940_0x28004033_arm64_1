package hp1;

import com.tencent.mm.plugin.collect.ui.CollectBillUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.i7;

/* loaded from: classes2.dex */
public class m implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ CollectBillUI f264006d;

    public m(CollectBillUI collectBillUI) {
        this.f264006d = collectBillUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof ep1.p1) {
            ep1.p1 p1Var = (ep1.p1) n1Var;
            CollectBillUI collectBillUI = this.f264006d;
            if (i16 != 0 || i17 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CollectBillUI", "net error: %s", p1Var);
                collectBillUI.f90950q.setVisibility(8);
                return;
            }
            LinkedList<i7> linkedList = p1Var.f222826f.f396753d;
            if (linkedList == null || linkedList.isEmpty()) {
                collectBillUI.f90950q.setVisibility(8);
                return;
            }
            for (i7 i7Var : linkedList) {
                if (i7Var.f401383d == 1 && !x8.K0(i7Var.f401384e)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectBillUI", "show notice", null);
                    collectBillUI.f90950q.setText(i7Var.f401384e);
                    collectBillUI.f90950q.setOnClickListener(new l(this, i7Var));
                    collectBillUI.f90950q.setVisibility(0);
                    return;
                }
            }
            collectBillUI.f90950q.setVisibility(8);
        }
    }
}
