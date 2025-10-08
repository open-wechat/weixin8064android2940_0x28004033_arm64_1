package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import com.tencent.mm.plugin.wallet_core.ui.ba;

/* loaded from: classes10.dex */
public class b1 implements ba {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MallIndexUI f139566a;

    public b1(MallIndexUI mallIndexUI) {
        this.f139566a = mallIndexUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.ba
    public Context getContext() {
        return this.f139566a;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.ba
    public int getShowAgreenRequestCode() {
        return 3;
    }
}
