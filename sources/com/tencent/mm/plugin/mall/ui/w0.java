package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import com.tencent.mm.plugin.wallet_core.ui.aa;

/* loaded from: classes10.dex */
public class w0 implements aa {

    /* renamed from: a */
    public final /* synthetic */ MallIndexUI f139732a;

    public w0(MallIndexUI mallIndexUI) {
        this.f139732a = mallIndexUI;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void agree(Intent intent) {
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void cancel() {
        this.f139732a.finish();
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void nothing() {
    }
}
