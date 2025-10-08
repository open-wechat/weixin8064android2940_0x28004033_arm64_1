package hp1;

import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import wq4.w35;

/* loaded from: classes10.dex */
public class l1 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w35 f263996a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263997b;

    public l1(CollectMainUI collectMainUI, w35 w35Var) {
        this.f263997b = collectMainUI;
        this.f263996a = w35Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        CollectMainUI collectMainUI = this.f263997b;
        collectMainUI.f90971i = 1;
        collectMainUI.W1 = true;
        CollectMainUI.O6(collectMainUI, this.f263996a);
        collectMainUI.f90973m.z();
        collectMainUI.f90973m = null;
    }
}
