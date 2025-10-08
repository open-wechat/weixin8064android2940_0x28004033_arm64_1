package hp1;

import com.tencent.mm.plugin.collect.ui.CollectBillListUI;

/* loaded from: classes10.dex */
public class e implements tw4.l5 {

    /* renamed from: d */
    public final /* synthetic */ CollectBillListUI f263909d;

    public e(CollectBillListUI collectBillListUI) {
        this.f263909d = collectBillListUI;
    }

    @Override // tw4.l5
    public boolean A6() {
        CollectBillListUI collectBillListUI = this.f263909d;
        boolean z16 = collectBillListUI.f90933o;
        boolean z17 = collectBillListUI.f90935q;
        if (collectBillListUI.f90933o || collectBillListUI.f90935q) {
            return true;
        }
        collectBillListUI.f90930i.setBottomViewVisible(true);
        collectBillListUI.L6();
        return false;
    }
}
