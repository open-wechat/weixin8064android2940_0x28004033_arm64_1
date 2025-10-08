package com.tencent.mm.plugin.account.ui;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.tencent.mm.hellhoundlib.activities.HellActivity;

/* loaded from: classes11.dex */
public class CustomTabActivity extends HellActivity {

    /* renamed from: e */
    public static final String f69027e = com.tencent.mm.ui.mmfb.sdk.l.f196068l;

    /* renamed from: f */
    public static final String f69028f = "CustomTabActivity.action_destroy";

    /* renamed from: d */
    public BroadcastReceiver f69029d;

    @Override // android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.fb.CustomTabActivity", "CustomTabActivity, onActivityResult\uff0c resultCode = " + i17, null);
        if (i17 == 0) {
            Intent intent2 = new Intent(f69027e);
            intent2.putExtra(com.tencent.mm.ui.mmfb.sdk.l.f196062f, getIntent().getDataString());
            u4.d.a(this).c(intent2);
            this.f69029d = new d1(this);
            u4.d.a(this).b(this.f69029d, new IntentFilter(f69028f));
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = new Intent(this, (Class<?>) CustomTabMainActivity.class);
        intent.setAction(f69027e);
        intent.putExtra(com.tencent.mm.ui.mmfb.sdk.l.f196062f, getIntent().getDataString());
        startActivityForResult(intent, 2);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.fb.CustomTabActivity", "CustomTabActivity, onDestroy.", null);
        u4.d.a(this).d(this.f69029d);
        super.onDestroy();
    }
}
