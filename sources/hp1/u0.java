package hp1;

import android.os.Handler;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;

/* loaded from: classes10.dex */
public class u0 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ CollectMainUI f264096a;

    public u0(CollectMainUI collectMainUI) {
        this.f264096a = collectMainUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        new Handler().postDelayed(new t0(this), 200L);
        CollectMainUI collectMainUI = this.f264096a;
        CollectMainUI.O6(collectMainUI, collectMainUI.M1.f413670h);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = collectMainUI.J1;
        if (o3Var == null || !o3Var.h()) {
            return;
        }
        collectMainUI.J1.z();
        collectMainUI.J1 = null;
    }
}
