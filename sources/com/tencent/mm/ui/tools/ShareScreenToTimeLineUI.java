package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.plugin.account.ui.SimpleLoginUI;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMWizardActivity;

@tw4.a(3)
/* loaded from: classes9.dex */
public class ShareScreenToTimeLineUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public String f196933e = null;

    /* renamed from: f, reason: collision with root package name */
    public Uri f196934f = null;

    public final void K6() {
        co.a.makeText(this, R.string.j4d, 1).show();
    }

    public final void L6(String str, String str2) {
        Intent intent = new Intent();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            intent.putExtra("sns_kemdia_path", str);
            intent.putExtra("KFilterId", -1);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            intent.putExtra("Kdescription", str2);
        }
        if (nt0.n8.h() && !rg0.m.s()) {
            intent.putExtra("K_go_to_SnsTimeLineUI", true);
            oq4.l.j(this, "sns", ".ui.SnsUploadUI", intent, null);
        } else if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            K6();
        } else {
            Intent intent2 = new Intent(this, (Class<?>) ShareToTimeLineUI.class);
            intent2.putExtra("android.intent.extra.STREAM", com.tencent.mm.sdk.platformtools.i1.b(getContext(), new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str))));
            intent2.addFlags(32768).addFlags(268435456);
            intent2.setType("image/*");
            intent2.setAction("android.intent.action.SEND");
            MMWizardActivity.P6(this, new Intent(this, (Class<?>) SimpleLoginUI.class).addFlags(32768).addFlags(268435456), intent2);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018b  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 479
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.tools.ShareScreenToTimeLineUI.initView():void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        setMMTitle("");
        int iG = com.tencent.mm.sdk.platformtools.c2.g(getIntent(), "wizard_activity_result_code", 0);
        if (iG == -1 || iG == 0) {
            NotifyReceiver.d();
            nt0.n8.e().g(new nt0.z9(new k8(this), null));
            initView();
        } else {
            if (iG == 1) {
                finish();
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ShareScreenToTimeLineUI", "onCreate, should not reach here, resultCode = " + iG, null);
            finish();
        }
    }
}
