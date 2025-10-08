package hp1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import java.util.List;

/* loaded from: classes10.dex */
public class k1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f263984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263985e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(CollectMainUI collectMainUI, List list) {
        super(false);
        this.f263985e = collectMainUI;
        this.f263984d = list;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        CollectMainUI collectMainUI = this.f263985e;
        collectMainUI.I1 = new com.tencent.mm.ui.widget.dialog.i1((Context) collectMainUI.getContext(), 1, false);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = collectMainUI.I1;
        i1Var.f198461i = new i1(this);
        i1Var.f198469q = new j1(this);
        i1Var.u();
    }
}
