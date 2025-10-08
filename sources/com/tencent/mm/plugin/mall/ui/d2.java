package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import com.tencent.mm.plugin.wallet_core.ui.ba;

/* loaded from: classes10.dex */
public class d2 implements ba {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2 f139578a;

    public d2(MallIndexUIv2 mallIndexUIv2) {
        this.f139578a = mallIndexUIv2;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.ba
    public Context getContext() {
        return this.f139578a;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.ba
    public int getShowAgreenRequestCode() {
        return 3;
    }
}
