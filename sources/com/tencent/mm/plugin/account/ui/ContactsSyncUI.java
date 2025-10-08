package com.tencent.mm.plugin.account.ui;

import android.accounts.AccountAuthenticatorResponse;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

@Deprecated
/* loaded from: classes9.dex */
public final class ContactsSyncUI extends MMActivity {

    /* renamed from: e */
    public AccountAuthenticatorResponse f69025e = null;

    /* renamed from: f */
    public Bundle f69026f = null;

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        AccountAuthenticatorResponse accountAuthenticatorResponse = this.f69025e;
        if (accountAuthenticatorResponse != null) {
            Bundle bundle = this.f69026f;
            if (bundle != null) {
                accountAuthenticatorResponse.onResult(bundle);
            } else {
                accountAuthenticatorResponse.onError(4, "canceled");
            }
            this.f69025e = null;
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0165  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 547
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.ContactsSyncUI.initView():void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle("");
        int iG = com.tencent.mm.sdk.platformtools.c2.g(getIntent(), "wizard_activity_result_code", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactsSyncUI", "onCreate() resultCode[%d]", Integer.valueOf(iG));
        if (iG == -1 || iG == 0) {
            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
            boolean zA = pp4.u.a(this, "android.permission.READ_CONTACTS", 48, null, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactsSyncUI", "summerper checkPermission checkContacts read[%b],stack[%s]", Boolean.valueOf(zA), new com.tencent.mm.sdk.platformtools.c4());
            if (zA) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactsSyncUI", "summerper checkPermission checkContacts write[%b],stack[%s]", Boolean.TRUE, new com.tencent.mm.sdk.platformtools.c4());
                initView();
                return;
            }
            return;
        }
        if (iG == 1) {
            finish();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ContactsSyncUI", "onCreate, should not reach here, resultCode = " + iG, null);
        finish();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactsSyncUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactsSyncUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 48) {
            return;
        }
        if (iArr[0] != 0) {
            tw4.e1.B(this, getString(R.string.hhf), getString(R.string.hht), getString(R.string.g6z), getString(R.string.sg), false, new x0(this), new y0(this));
        } else {
            new com.tencent.mm.sdk.platformtools.q3().post(new w0(this, strArr[0]));
        }
    }
}
