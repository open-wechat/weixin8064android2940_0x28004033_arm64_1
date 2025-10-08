package com.tencent.mm.plugin.base.stub;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.hellhoundlib.activities.HellActivity;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;
import nt0.z9;

@tw4.a(7)
/* loaded from: classes7.dex */
public class UIEntryStub extends HellActivity {

    /* renamed from: d */
    public String f88188d;

    /* renamed from: e */
    public int f88189e;

    /* renamed from: f */
    public Intent f88190f;

    /* renamed from: g */
    public boolean f88191g;

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        m2.j("MicroMsg.UIEntryStub", "onCreate", null);
        super.onCreate(bundle);
        NotifyReceiver.d();
        this.f88191g = false;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.UIEntryStub", "onDestroy", null);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.f88190f = intent;
        m2.j("MicroMsg.UIEntryStub", "onNewIntent mHasHandled: %b", Boolean.valueOf(this.f88191g));
        this.f88191g = false;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        m2.j("MicroMsg.UIEntryStub", "onPause", null);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m2.j("MicroMsg.UIEntryStub", "onResume", null);
        if (this.f88190f == null) {
            this.f88190f = getIntent();
        }
        n8.e().g(new z9(new m(this), null));
    }
}
