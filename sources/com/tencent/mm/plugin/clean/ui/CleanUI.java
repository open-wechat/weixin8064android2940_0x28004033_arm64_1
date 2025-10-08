package com.tencent.mm.plugin.clean.ui;

import android.content.Intent;
import android.content.pm.Signature;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.c;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.x9;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import org.json.JSONException;
import org.json.JSONObject;
import oy1.e;
import rj.k;
import tw4.a;

@a(19)
/* loaded from: classes.dex */
public class CleanUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public String f90261e = "com.tencent.qqpimsecure";

    /* renamed from: f, reason: collision with root package name */
    public String f90262f = "00B1208638DE0FCD3E920886D658DAF6";

    /* renamed from: g, reason: collision with root package name */
    public String f90263g = "11206657";

    /* renamed from: h, reason: collision with root package name */
    public JSONObject f90264h;

    static {
        w9.a(R.string.fyt);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44736yv;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        Signature[] signatureArrA;
        Signature signature;
        String strG;
        super.onCreate(bundle);
        boolean z16 = true;
        if (!(!"0".equals(((e) ((e0) n0.c(e0.class))).Ia("clicfg_clean_hide_qqmgr", "0"))) && !x9.a() && a0.f181947b != 1 && getIntent().getBooleanExtra("had_detected_no_sdcard_space", false)) {
            String str = (String) n8.b().q().m(y2.USERINFO_CLEANUI_QQMGRINFO_STRING, "");
            if (!x8.K0(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.f90264h = jSONObject;
                    this.f90261e = jSONObject.getString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
                    this.f90264h.get("md5");
                    this.f90263g = this.f90264h.getString("launcherID");
                    this.f90262f = this.f90264h.getString("signature");
                    this.f90264h.get("url");
                    this.f90264h.getLong("size");
                } catch (JSONException e16) {
                    m2.n("MicroMsg.CleanUI", e16, "", new Object[0]);
                }
            }
            if (!k1.f(getContext(), this.f90261e) || (signatureArrA = c.a(this, this.f90261e, false)) == null || (signature = signatureArrA[0]) == null || (strG = k.g(signature.toByteArray())) == null || !strG.equalsIgnoreCase(this.f90262f)) {
                z16 = false;
            } else {
                try {
                    Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(this.f90261e);
                    if (launchIntentForPackage != null) {
                        Bundle bundle2 = new Bundle();
                        k1.i(bundle2, this.f90263g);
                        launchIntentForPackage.putExtras(bundle2);
                        launchIntentForPackage.addFlags(268435456);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(launchIntentForPackage);
                        Collections.reverse(arrayList);
                        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/CleanUI", "jumpToQQMgrApp", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        startActivity((Intent) arrayList.get(0));
                        ie0.a.f(this, "com/tencent/mm/plugin/clean/ui/CleanUI", "jumpToQQMgrApp", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        g0.INSTANCE.idkeyStat(282L, 6L, 1L, false);
                    }
                } catch (Exception e17) {
                    m2.n("MicroMsg.CleanUI", e17, "", new Object[0]);
                }
            }
            if (z16) {
                finish();
                return;
            }
        }
        Intent intent = new Intent(this, (Class<?>) CleanNewUI.class);
        intent.putExtras(getIntent());
        if (getIntent().getBooleanExtra("had_detected_no_sdcard_space", false)) {
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/CleanUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList2.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/clean/ui/CleanUI", "onCreate", "(Landroid/os/Bundle;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        finish();
    }
}
