package hp1;

import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import wq4.tu;

/* loaded from: classes10.dex */
public class x1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264125a;

    public x1(CollectMainUI collectMainUI) {
        this.f264125a = collectMainUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        CollectMainUI collectMainUI = this.f264125a;
        if (collectMainUI.isFinishing() || collectMainUI.isDestroyed()) {
            return null;
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(collectMainUI.getContext());
            r1Var.t(fVar.f66522c);
            r1Var.b(new w1(this));
            r1Var.o();
            return Boolean.FALSE;
        }
        tu tuVar = (tu) fVar.f66523d;
        String str = tuVar.f411051d;
        String str2 = tuVar.f411052e;
        int i16 = tuVar.f411053f;
        if (collectMainUI.W) {
            collectMainUI.Q = str;
        } else {
            collectMainUI.M = str;
        }
        collectMainUI.N = str2;
        collectMainUI.R = i16;
        collectMainUI.g7();
        collectMainUI.P1 = ((tu) fVar.f66523d).f411054g;
        collectMainUI.T6(null, null);
        collectMainUI.V6(2);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13944, 5);
        collectMainUI.N1 = false;
        return Boolean.TRUE;
    }
}
