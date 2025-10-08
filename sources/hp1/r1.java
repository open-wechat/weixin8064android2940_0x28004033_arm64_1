package hp1;

import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import wq4.c60;

/* loaded from: classes10.dex */
public class r1 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c60 f264064d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264065e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(CollectMainUI collectMainUI, c60 c60Var) {
        super(false);
        this.f264065e = collectMainUI;
        this.f264064d = c60Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        CollectMainUI collectMainUI = this.f264065e;
        collectMainUI.f90971i = 3;
        CollectMainUI.O6(collectMainUI, this.f264064d.f396188f);
    }
}
