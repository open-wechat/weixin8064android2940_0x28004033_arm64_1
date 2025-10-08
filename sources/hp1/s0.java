package hp1;

import android.os.Handler;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;

/* loaded from: classes10.dex */
public class s0 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a */
    public final /* synthetic */ CollectMainUI f264078a;

    public s0(CollectMainUI collectMainUI) {
        this.f264078a = collectMainUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        CollectMainUI collectMainUI = this.f264078a;
        CollectMainUI.O6(collectMainUI, collectMainUI.M1.f413669g);
        com.tencent.mm.ui.widget.dialog.o3 o3Var = collectMainUI.J1;
        if (o3Var != null && o3Var.h()) {
            collectMainUI.J1.z();
            collectMainUI.J1 = null;
        }
        new Handler().postDelayed(new r0(this), 200L);
    }
}
