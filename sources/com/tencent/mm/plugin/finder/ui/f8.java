package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;

/* loaded from: classes.dex */
public final class f8 implements com.tencent.mm.ui.v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ us4.n f121449d;

    public f8(us4.n nVar) {
        this.f121449d = nVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostHelperUI", "[checkRealName] requestCode:" + i16 + ", resultCode:" + i17, null);
        if (i16 == 40001) {
            us4.n nVar = this.f121449d;
            if (i17 == -1) {
                String stringExtra = intent != null ? intent.getStringExtra("intent_auth_token") : null;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLivePostHelperUI", "checkPwdToken:" + stringExtra, null);
                nVar.a(stringExtra);
            }
            nVar.a("");
        }
    }
}
