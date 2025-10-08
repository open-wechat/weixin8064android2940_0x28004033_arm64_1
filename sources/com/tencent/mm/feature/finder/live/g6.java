package com.tencent.mm.feature.finder.live;

import android.content.Intent;
import com.tencent.mm.ui.v9;

/* loaded from: classes.dex */
public final class g6 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j6 f62870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ us4.n f62871e;

    public g6(j6 j6Var, us4.n nVar) {
        this.f62870d = j6Var;
        this.f62871e = nVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        j6 j6Var = this.f62870d;
        com.tencent.mm.sdk.platformtools.m2.j(j6Var.f62933d, "[checkRealName] requestCode:" + i16 + ", resultCode:" + i17, null);
        if (i16 == 40001) {
            us4.n nVar = this.f62871e;
            if (i17 == -1) {
                String stringExtra = intent != null ? intent.getStringExtra("intent_auth_token") : null;
                com.tencent.mm.sdk.platformtools.m2.j(j6Var.f62933d, "checkPwdToken:" + stringExtra, null);
                nVar.a(stringExtra);
            }
            nVar.a("");
        }
    }
}
