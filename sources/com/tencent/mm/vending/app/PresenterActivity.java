package com.tencent.mm.vending.app;

import android.os.Bundle;
import c65.a;
import c65.b;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import y55.i;

/* loaded from: classes10.dex */
public abstract class PresenterActivity extends HellActivity implements b {

    /* renamed from: d, reason: collision with root package name */
    public final i f199322d = new i();

    @Override // c65.b
    public void keep(a aVar) {
        this.f199322d.keep(aVar);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f199322d.c(getIntent(), this);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        i iVar = this.f199322d;
        iVar.f430125g.dead();
        iVar.e(4);
        super.onDestroy();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        this.f199322d.e(3);
        super.onPause();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f199322d.e(2);
    }
}
