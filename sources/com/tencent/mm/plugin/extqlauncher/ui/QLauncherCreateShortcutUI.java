package com.tencent.mm.plugin.extqlauncher.ui;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.contact.h5;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import nt0.b2;
import nt0.n8;
import nt0.w1;
import nt0.x1;
import oq4.l;
import p53.u0;
import qi1.c;
import rg0.j1;
import rt.a0;

/* loaded from: classes7.dex */
public class QLauncherCreateShortcutUI extends MMBaseActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1) {
            finish();
            return;
        }
        if (i16 == 1 && intent != null) {
            if (!j1.a()) {
                m2.e("MicroMsg.extqlauncher.QLauncherCreateShortcutUI", "account not ready", null);
                a.makeText(this, R.string.f47109c65, 0).show();
                finish();
                return;
            }
            String stringExtra = intent.getStringExtra("Select_Contact");
            ArrayList arrayListP1 = !x8.K0(stringExtra) ? x8.P1(stringExtra.split(",")) : null;
            if (arrayListP1 == null || arrayListP1.size() <= 0) {
                m2.e("MicroMsg.extqlauncher.QLauncherCreateShortcutUI", "userNames empty", null);
            } else {
                arrayListP1.size();
                String strS = w1.s();
                try {
                    ContentValues[] contentValuesArr = new ContentValues[arrayListP1.size()];
                    for (int i18 = 0; i18 < arrayListP1.size(); i18++) {
                        d3 d3VarN = ((o3) n8.b().r()).n((String) arrayListP1.get(i18), true);
                        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
                            String strE = c.e((String) arrayListP1.get(i18));
                            if (x8.K0(strE)) {
                                m2.e("MicroMsg.extqlauncher.QLauncherCreateShortcutUI", "null encryptShortcutUser", null);
                                finish();
                                return;
                            }
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("source_key", c.f337244a);
                            contentValues.put("owner_id", c.e(strS));
                            contentValues.put("unique_id", strE);
                            contentValues.put("container", (Integer) 1);
                            contentValues.put("item_type", Integer.valueOf(d3VarN.o2() ? 2 : !b2.S(d3VarN.h1()) ? 1 : 0));
                            u0 u0Var = (u0) n0.c(u0.class);
                            String str = (String) arrayListP1.get(i18);
                            ((o53.a) u0Var).getClass();
                            contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, x1.a(d3VarN, str));
                            ((w) ((a0) n0.c(a0.class))).getClass();
                            contentValues.put("icon_path", b1.da().f((String) arrayListP1.get(i18), false, false));
                            Intent intent2 = new Intent("com.tencent.mm.action.BIZSHORTCUT");
                            intent2.putExtra("LauncherUI.Shortcut.Username", strE);
                            intent2.putExtra("LauncherUI.From.Biz.Shortcut", true);
                            intent2.addFlags(67108864);
                            contentValues.put("intent", intent2.toUri(0));
                            contentValuesArr[i18] = contentValues;
                        }
                        m2.e("MicroMsg.extqlauncher.QLauncherCreateShortcutUI", "no such user", null);
                        finish();
                        return;
                    }
                    getContentResolver().bulkInsert(iz1.a.f275199a, contentValuesArr);
                    a.makeText(this, R.string.c66, 0).show();
                } catch (Exception e16) {
                    e16.getMessage();
                    m2.n("MicroMsg.extqlauncher.QLauncherCreateShortcutUI", e16, "", new Object[0]);
                    a.makeText(this, R.string.f47109c65, 0).show();
                }
            }
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.a3_);
        Intent intent = new Intent();
        h5.e();
        intent.putExtra("list_attr", h5.g(h5.f193825a, 64, 16384));
        intent.putExtra("list_type", 12);
        intent.putExtra("stay_in_wechat", false);
        intent.putExtra("titile", getString(R.string.f45901fx));
        intent.putExtra("block_contact", w1.s());
        l.v(this, ".ui.contact.SelectContactUI", intent, 1);
    }
}
