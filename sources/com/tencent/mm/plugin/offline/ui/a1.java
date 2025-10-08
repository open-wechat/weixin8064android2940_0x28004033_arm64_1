package com.tencent.mm.plugin.offline.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.id_verify.util.RealnameGuideHelper;
import com.tencent.mm.plugin.wallet_core.ui.n8;

/* loaded from: classes10.dex */
public class a1 {

    /* renamed from: a, reason: collision with root package name */
    public Activity f143781a;

    /* renamed from: b, reason: collision with root package name */
    public final e f143782b;

    /* renamed from: c, reason: collision with root package name */
    public n8 f143783c;

    /* renamed from: d, reason: collision with root package name */
    public Vibrator f143784d;

    public a1(Activity activity, e eVar) {
        this.f143781a = activity;
        this.f143782b = eVar;
    }

    public static void a(a1 a1Var) {
        a1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "closeOffline", null);
        e eVar = a1Var.f143782b;
        if (eVar != null) {
            ((WalletOfflineCoinPurseUI) eVar).doSceneProgress(new nd3.j(""), false);
        }
    }

    public final String b(int i16) {
        return this.f143781a.getString(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(com.tencent.mm.modelbase.n1 r18, int r19, java.lang.String r20, nd3.x r21) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.offline.ui.a1.c(com.tencent.mm.modelbase.n1, int, java.lang.String, nd3.x):void");
    }

    public boolean d(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        RealnameGuideHelper realnameGuideHelper;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "errType:" + i16 + "  errCode" + i17 + " errMsg:" + str + " cgi type:" + n1Var.getType(), null);
        if (i16 == 0 && i17 == 0) {
            boolean z16 = n1Var instanceof nd3.f;
            if (!z16) {
                return false;
            }
            nd3.f fVar = (nd3.f) n1Var;
            String str2 = fVar.f310285f;
            n8 n8Var = this.f143783c;
            if (n8Var != null) {
                n8Var.dismiss();
                this.f143783c = null;
            }
            if (fVar.f310287h == 0 && !TextUtils.isEmpty(str2)) {
                Activity activity = this.f143781a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineUtil", "hy: only transid coming. do old way", null);
                if (TextUtils.isEmpty(str2)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WalletOfflineUtil", "transid == null", null);
                } else if (pd3.l.m()) {
                    Bundle bundle = new Bundle();
                    if (z16 && (realnameGuideHelper = fVar.f310290n) != null) {
                        bundle.putParcelable("key_realname_guide_helper", realnameGuideHelper);
                    }
                    bundle.putString("key_trans_id", str2);
                    bundle.putInt("key_pay_type", 2);
                    if (activity instanceof WalletOfflineCoinPurseUI) {
                        Intent intent = activity.getIntent();
                        bundle.putString("key_appid", intent.getStringExtra("key_appid"));
                        bundle.putInt("key_from_scene", intent.getIntExtra("key_from_scene", 0));
                    }
                    com.tencent.mm.wallet_core.a.j(activity, com.tencent.mm.plugin.offline.b0.class, bundle, null);
                }
                this.f143781a.setResult(-1);
                this.f143781a.finish();
            } else if (fVar.f310287h != 0 && fVar.f310286g != 0 && fVar.f310289m == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "input pwd, but respon exist error!", null);
                c(fVar, fVar.f310287h, fVar.f310288i, null);
            }
        } else {
            if (!(n1Var instanceof nd3.f)) {
                return false;
            }
            nd3.f fVar2 = (nd3.f) n1Var;
            n8 n8Var2 = this.f143783c;
            if (n8Var2 != null) {
                n8Var2.dismiss();
                this.f143783c = null;
            }
            if (fVar2.f310289m == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "input pwd, but respon exist error!", null);
                c(n1Var, i17, str, null);
            }
        }
        return true;
    }

    public void e(nd3.t tVar) {
        if (tVar == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "showFreeMsg", null);
        if ("1".equals(tVar.f310345d)) {
            tw4.e1.J(this.f143781a, false, tVar.f310346e, "", b(R.string.l1q), b(R.string.f46319sg), new l0(this), new m0(this));
        }
    }
}
