package com.tencent.mm.plugin.account.ui;

import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.hellhoundlib.activities.HellActivity;

/* loaded from: classes11.dex */
public class CustomTabMainActivity extends HellActivity {

    /* renamed from: d, reason: collision with root package name */
    public boolean f69030d = true;

    /* renamed from: e, reason: collision with root package name */
    public BroadcastReceiver f69031e;

    public final void B6(int i16, Intent intent) {
        Bundle bundle;
        int i17 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.fb.CustomTabMainActivity", "sendResult = " + intent, null);
        u4.d.a(this).d(this.f69031e);
        if (intent != null) {
            String stringExtra = intent.getStringExtra(com.tencent.mm.ui.mmfb.sdk.l.f196062f);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.fb.CustomTabMainActivity", "sendResult, responseURL = " + stringExtra, null);
            if (stringExtra != null) {
                Uri uri = Uri.parse(stringExtra);
                bundle = com.tencent.mm.ui.mmfb.sdk.l.e(uri.getQuery());
                bundle.putAll(com.tencent.mm.ui.mmfb.sdk.l.e(uri.getFragment()));
            } else {
                bundle = new Bundle();
            }
            Intent intentA = com.tencent.mm.ui.mmfb.sdk.y.a(getIntent(), bundle, null);
            if (intentA != null) {
                intent = intentA;
            }
            setResult(i16, intent);
        } else {
            setResult(i16, com.tencent.mm.ui.mmfb.sdk.y.a(getIntent(), null, null));
        }
        finish();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z16;
        super.onCreate(bundle);
        String str = "onCreate, getIntent().getAction() = " + getIntent().getAction();
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.fb.CustomTabMainActivity", str, null);
        if (CustomTabActivity.f69027e.equals(getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (bundle == null) {
            String stringExtra = getIntent().getStringExtra(com.tencent.mm.ui.mmfb.sdk.l.f196063g);
            Bundle bundleExtra = getIntent().getBundleExtra(com.tencent.mm.ui.mmfb.sdk.l.f196064h);
            String stringExtra2 = getIntent().getStringExtra(com.tencent.mm.ui.mmfb.sdk.l.f196065i);
            if (bundleExtra == null) {
                bundleExtra = new Bundle();
            }
            Uri.Builder builder = new Uri.Builder();
            builder.scheme("https");
            builder.authority("m.facebook.com");
            builder.path("v8.0/dialog/" + stringExtra);
            for (String str2 : bundleExtra.keySet()) {
                Object obj = bundleExtra.get(str2);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str2, (String) obj);
                }
            }
            Uri uriBuild = builder.build();
            Intent intent = new Intent("android.intent.action.VIEW");
            Bundle bundle2 = new Bundle();
            c4.e.b(bundle2, "android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle2);
            intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
            intent.setPackage(stringExtra2);
            intent.addFlags(1073741824);
            try {
                intent.setData(uriBuild);
                Object obj2 = u3.j.f369215a;
                u3.b.b(this, intent, null);
                z16 = true;
            } catch (ActivityNotFoundException unused) {
                z16 = false;
            }
            this.f69030d = false;
            if (z16) {
                this.f69031e = new e1(this);
                u4.d.a(this).b(this.f69031e, new IntentFilter(CustomTabActivity.f69027e));
            } else {
                setResult(0, getIntent().putExtra(com.tencent.mm.ui.mmfb.sdk.l.f196067k, true));
                finish();
            }
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        u4.d.a(this).d(this.f69031e);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String str = "CustomTabMainActivity, intent.getAction() = " + intent.getAction();
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.fb.CustomTabMainActivity", str, null);
        if (com.tencent.mm.ui.mmfb.sdk.l.f196066j.equals(intent.getAction())) {
            u4.d.a(this).c(new Intent(CustomTabActivity.f69028f));
            B6(-1, intent);
        } else if (CustomTabActivity.f69027e.equals(intent.getAction())) {
            B6(-1, intent);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f69030d) {
            B6(0, null);
        }
        this.f69030d = true;
    }
}
