package hp1;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.collect.ui.CollectCreateQRCodeNewUI;
import com.tencent.mm.plugin.collect.ui.CollectMainUI;
import com.tencent.mm.plugin.wallet_core.ui.c7;

/* loaded from: classes10.dex */
public class b2 implements c7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263873a;

    public b2(CollectMainUI collectMainUI) {
        this.f263873a = collectMainUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.c7
    public void a(View view) throws ClassNotFoundException {
        Intent intent = new Intent();
        CollectMainUI collectMainUI = this.f263873a;
        intent.setClass(collectMainUI.getContext(), CollectCreateQRCodeNewUI.class);
        intent.putExtra("key_currency_unit", collectMainUI.P);
        collectMainUI.startActivityForResult(intent, 4096);
    }
}
