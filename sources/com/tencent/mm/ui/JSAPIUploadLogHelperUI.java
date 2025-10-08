package com.tencent.mm.ui;

import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class JSAPIUploadLogHelperUI extends MMBaseActivity {

    /* renamed from: f */
    public static volatile boolean f185226f;

    /* renamed from: g */
    public static final byte[] f185227g = new byte[0];

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSAPIUploadLogHelperUI", "onCreate called, isRunning:%b", Boolean.valueOf(f185226f));
        super.onCreate(bundle);
        setContentView(R.layout.j3);
        synchronized (f185227g) {
            if (f185226f) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JSAPIUploadLogHelperUI", "reentered while last one is running, finish myself.", null);
                finish();
            }
        }
        String stringExtra = getIntent().getStringExtra("key_user");
        int intExtra = getIntent().getIntExtra("key_time", 0);
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(stringExtra != null && stringExtra.equals(nt0.w1.s()));
        objArr[1] = Integer.valueOf(intExtra);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSAPIUploadLogHelperUI", "upload log from jsapi, in upload activity, username-recv-well:%b, time:%d", objArr);
        if (stringExtra == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSAPIUploadLogHelperUI", "doUpload: userName is null.", null);
            finish();
        } else if (intExtra >= 0) {
            nt0.n8.e().g(new nt0.z9(new s7(this, intExtra, tw4.e1.P(this, getString(R.string.yv), getString(R.string.lbc), true, false, null)), null));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JSAPIUploadLogHelperUI", "doUpload: illegal time value: %d", Integer.valueOf(intExtra));
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JSAPIUploadLogHelperUI", "onDestroy called, isRunning:%b", Boolean.valueOf(f185226f));
        super.onDestroy();
    }
}
