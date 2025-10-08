package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import com.tencent.mm.plugin.wallet_core.ui.aa;

/* loaded from: classes10.dex */
public class t1 implements aa {

    /* renamed from: a */
    public final /* synthetic */ MallIndexUIv2 f139716a;

    public t1(MallIndexUIv2 mallIndexUIv2) {
        this.f139716a = mallIndexUIv2;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void agree(Intent intent) {
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void cancel() {
        this.f139716a.finish();
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void nothing() {
    }
}
