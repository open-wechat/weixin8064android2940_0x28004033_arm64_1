package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.Intent;
import com.tencent.mm.plugin.wallet_core.ui.aa;

/* loaded from: classes10.dex */
public class s3 implements aa {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t3 f169473a;

    public s3(t3 t3Var) {
        this.f169473a = t3Var;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void agree(Intent intent) {
        WcPayRealnameVerifyMainUI.L6(this.f169473a.f169478e, intent);
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void cancel() {
        this.f169473a.f169478e.f169286i.f170147d = false;
    }

    @Override // com.tencent.mm.plugin.wallet_core.ui.aa
    public void nothing() {
        WcPayRealnameVerifyMainUI.L6(this.f169473a.f169478e, null);
    }
}
