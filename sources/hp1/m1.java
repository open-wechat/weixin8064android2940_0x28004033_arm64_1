package hp1;

import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import wq4.w35;

/* loaded from: classes10.dex */
public class m1 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w35 f264009a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264010b;

    public m1(CollectMainUI collectMainUI, w35 w35Var) {
        this.f264010b = collectMainUI;
        this.f264009a = w35Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        CollectMainUI collectMainUI = this.f264010b;
        collectMainUI.f90971i = 1;
        collectMainUI.W1 = true;
        CollectMainUI.O6(collectMainUI, this.f264009a);
        collectMainUI.f90973m.z();
        collectMainUI.f90973m = null;
    }
}
