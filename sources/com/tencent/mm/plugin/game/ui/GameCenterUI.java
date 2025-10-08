package com.tencent.mm.plugin.game.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse;
import com.tencent.mm.plugin.game.ui.tab.GameRouteUI;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMBaseActivity;
import com.tencent.mm.ui.nc;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.cj1;
import wq4.zg0;

@rg0.a2
@tw4.a(19)
/* loaded from: classes9.dex */
public class GameCenterUI extends MMBaseActivity {

    /* renamed from: f */
    public com.tencent.mm.plugin.game.model.e1 f132289f;

    public void F6(String str) throws JSONException {
        cj1 cj1Var = new cj1();
        try {
            JSONObject jSONObject = new JSONObject(str);
            cj1Var.set(0, Long.valueOf(jSONObject.optLong("objectId")));
            cj1Var.set(1, Long.valueOf(jSONObject.optLong("liveId")));
            cj1Var.set(2, jSONObject.optString(gl.d4.COL_USERNAME));
            cj1Var.set(4, jSONObject.optString("objectNonceId"));
            cj1Var.set(7, jSONObject.optString("streamUrl"));
            cj1Var.set(3, jSONObject.optString("nickname"));
            cj1Var.set(6, jSONObject.optString("coverUrl"));
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GameCenterUI", e16, "", new Object[0]);
        }
        String strLc = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).lc(9, 2, 65);
        zg0 zg0Var = new zg0();
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, 1);
        zg0Var.set(0, strLc);
        Intent intent = new Intent();
        FinderObject finderObjectZf = ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).zf(cj1Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(finderObjectZf);
        HashMap map = new HashMap();
        map.put("noticeId", this.f132289f.M2);
        map.put("msgId", this.f132289f.field_gameMsgId);
        map.put("extData", this.f132289f.N2);
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("gameReport", map);
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GameCenterUI", e17, "", new Object[0]);
        }
        intent.putExtra("key_chnl_extra", jSONObject2.toString());
        ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(getBaseContext(), intent, arrayList, 0, zg0Var, null);
    }

    public final void G6(boolean z16) {
        if (com.tencent.mm.plugin.game.model.d0.d(this, getIntent())) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) GameRouteUI.class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameCenterUI", "jumpNativeIndex", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/game/ui/GameCenterUI", "jumpNativeIndex", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (z16) {
            overridePendingTransition(R.anim.c9, R.anim.c9);
        } else {
            overridePendingTransition(nc.f196245a, nc.f196246b);
        }
        if (getIntent().getBooleanExtra("from_find_more_friend", false)) {
            com.tencent.mm.plugin.game.model.d0.g(6, false, null, 1001);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(848L, 4L, 1L, false);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com.tencent.mm.plugin.game.model.e1 e1VarL;
        super.onCreate(bundle);
        ut2.c.c();
        getIntent().putExtra("gamecenterui_createtime", System.currentTimeMillis());
        Long l16 = (Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.GAME_DISCOVERY_ENTRANCE_MSGID_LONG_SYNC, 0L);
        if (l16.longValue() != 0) {
            this.f132289f = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(l16.longValue());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCenterUI", "gamelog.activity, GameCenterUI, onCreate, time: " + System.currentTimeMillis(), null);
        if (getIntent().getIntExtra("game_report_from_scene", 0) == 901) {
            aw2.d dVar = aw2.b.f10079a;
            aw2.c cVar = dVar.f10088c;
            cVar.f10081a = 0L;
            cVar.f10082b = 0L;
            cVar.f10083c = 0L;
            cVar.f10084d = 0L;
            cVar.f10081a = System.currentTimeMillis();
            dVar.f10088c.f10084d = System.currentTimeMillis();
        }
        if (getIntent().getBooleanExtra("game_check_float", false)) {
            int intExtra = getIntent().getIntExtra("game_sourceScene", 0);
            com.tencent.mm.plugin.game.model.e1 e1VarK = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().k();
            if (e1VarK != null) {
                e1VarK.y0();
                if (!x8.K0(e1VarK.f131850i2.f131888a)) {
                    aw2.f.r(getBaseContext(), e1VarK, "game_center_h5_floatlayer");
                }
            }
            com.tencent.mm.plugin.game.model.d0.f(e1VarK, intExtra, 1);
            finish();
            return;
        }
        boolean booleanExtra = getIntent().getBooleanExtra("switch_country_no_anim", false);
        vv2.e1 e1VarG = com.tencent.mm.plugin.game.commlib.i.g();
        if (e1VarG == null) {
            G6(booleanExtra);
            return;
        }
        int i16 = e1VarG.f386355d;
        if (i16 == 0) {
            G6(booleanExtra);
            return;
        }
        if (i16 != 1) {
            if (i16 != 3) {
                if (i16 != 5) {
                    G6(booleanExtra);
                    return;
                } else {
                    G6(booleanExtra);
                    return;
                }
            }
            Intent intent = new Intent(this, (Class<?>) GameDownloadGuidanceUI.class);
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                intent.putExtras(extras);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/GameCenterUI", "jumpToDownloadGuidanceIndex", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/game/ui/GameCenterUI", "jumpToDownloadGuidanceIndex", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            if (booleanExtra) {
                overridePendingTransition(R.anim.c9, R.anim.c9);
            } else {
                overridePendingTransition(nc.f196245a, nc.f196246b);
            }
            if (getIntent().getBooleanExtra("from_find_more_friend", false)) {
                com.tencent.mm.plugin.game.model.d0.g(6, false, null, 1002);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(848L, 6L, 1L, false);
            return;
        }
        if (x8.K0(e1VarG.f386356e)) {
            G6(booleanExtra);
            return;
        }
        String str = e1VarG.f386356e;
        getIntent().putExtra("rawUrl", str);
        if (((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).fa(iw1.d0.game_luggage, true)) {
            Intent intent2 = getIntent();
            if (!x8.K0(str) && intent2 != null) {
                boolean booleanExtra2 = intent2.getBooleanExtra("from_find_more_friend", false);
                int intExtra2 = intent2.getIntExtra("game_report_from_scene", 0);
                com.tencent.mm.plugin.game.model.e1 e1VarJ = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().j();
                String strA = com.tencent.mm.plugin.game.model.d0.a(str, e1VarJ, intent2, true);
                intent2.putExtra("rawUrl", strA);
                intent2.putExtra("from_find_more_friend", true);
                if (booleanExtra2) {
                    if (!((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).fa().b() && (e1VarL = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().l()) != null) {
                        e1VarL.y0();
                        if (e1VarL.L2 == 107) {
                            intent2.putExtra("from_download_floagt_ball_shutdown_entrance", true);
                        }
                    }
                    com.tencent.mm.plugin.game.model.d0.c(intent2, "game_center_entrance", true, e1VarJ, intExtra2, strA);
                    aw2.f.F(intent2, this);
                    com.tencent.mm.plugin.game.model.d0.g(7, true, strA, intExtra2);
                } else {
                    com.tencent.mm.plugin.game.model.d0.c(intent2, "game_center_entrance", false, e1VarJ, intExtra2, strA);
                    aw2.f.F(intent2, this);
                }
            }
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.idkeyStat(848L, 3L, 1L, false);
            g0Var.idkeyStat(848L, 9L, 1L, false);
        } else {
            Intent intent3 = getIntent();
            if (!x8.K0(str) && intent3 != null) {
                boolean booleanExtra3 = intent3.getBooleanExtra("from_find_more_friend", false);
                int intExtra3 = intent3.getIntExtra("game_report_from_scene", 0);
                com.tencent.mm.plugin.game.model.e1 e1VarJ2 = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().j();
                String strA2 = com.tencent.mm.plugin.game.model.d0.a(str, e1VarJ2, intent3, true);
                intent3.putExtra("rawUrl", strA2);
                if (booleanExtra3) {
                    com.tencent.mm.plugin.game.model.d0.e(this, intent3, "game_center_entrance", true, e1VarJ2, intExtra3);
                    com.tencent.mm.plugin.game.model.d0.g(7, true, strA2, intExtra3);
                } else {
                    com.tencent.mm.plugin.game.model.d0.e(this, intent3, "game_center_entrance", false, e1VarJ2, intExtra3);
                }
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(848L, 3L, 1L, false);
        }
        com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("game_center_pref", 0).edit().putLong("game_index_last_visit_time", System.currentTimeMillis()).commit();
    }

    @Override // com.tencent.mm.ui.MMBaseActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException, UnsupportedEncodingException {
        vv2.x0 x0Var;
        String strB;
        super.onPause();
        com.tencent.mm.plugin.game.commlib.i.e();
        GetGameCenterGlobalSettingResponse getGameCenterGlobalSettingResponse = com.tencent.mm.plugin.game.commlib.i.f130976a;
        if (getGameCenterGlobalSettingResponse != null) {
            x0Var = getGameCenterGlobalSettingResponse.GameDyeReportSetting;
            if (x0Var != null) {
                LinkedList linkedList = x0Var.f386880d;
                if (!x8.L0(linkedList)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameConfigManager", "getGameDyeReportInfo gameDyeReportInfoControl.PackageInfoList.size = :%d", Integer.valueOf(linkedList.size()));
                }
            }
        } else {
            com.tencent.mm.plugin.game.commlib.i.s();
            x0Var = null;
        }
        if (x0Var != null) {
            LinkedList linkedList2 = x0Var.f386880d;
            if (!(linkedList2 == null || linkedList2.isEmpty())) {
                ((rd5.t0) rd5.t0.f344539d).g(new aw2.b0(x0Var));
            }
        }
        if (isFinishing()) {
            return;
        }
        com.tencent.mm.plugin.game.model.e1 e1Var = this.f132289f;
        if (e1Var != null) {
            e1Var.y0();
            if (com.tencent.mm.plugin.game.commlib.util.d.c()) {
                try {
                    if (!x8.K0(this.f132289f.W1.f131980f)) {
                        JSONObject jSONObject = new JSONObject(this.f132289f.W1.f131980f);
                        if (com.tencent.mm.plugin.game.commlib.util.d.b() && !this.f132289f.field_isRedDotExited && !x8.K0(jSONObject.optString("objectNonceId"))) {
                            F6(this.f132289f.W1.f131980f);
                            finish();
                            return;
                        }
                    }
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GameCenterUI", e16, "", new Object[0]);
                }
            }
            if (com.tencent.mm.plugin.game.commlib.i.k() != null && com.tencent.mm.plugin.game.commlib.i.k().f386692h) {
                com.tencent.mm.plugin.game.model.q0 q0Var = this.f132289f.W1;
                if (q0Var.f131982h == 1 && !x8.K0(q0Var.f131981g)) {
                    com.tencent.mm.plugin.game.model.r0 r0Var = new com.tencent.mm.plugin.game.model.r0();
                    r0Var.f131992d = 5;
                    com.tencent.mm.plugin.game.model.e1 e1Var2 = this.f132289f;
                    if (x8.K0(e1Var2.W1.f131981g)) {
                        strB = null;
                    } else {
                        com.tencent.mm.plugin.game.model.q0 q0Var2 = e1Var2.W1;
                        strB = com.tencent.mm.plugin.game.model.d0.b(com.tencent.mm.plugin.game.model.d0.b(q0Var2.f131981g, "localMsgId=" + e1Var2.field_msgId), "gameMsgId=" + e1Var2.field_gameMsgId);
                        if (!x8.K0(e1Var2.O2)) {
                            try {
                                strB = com.tencent.mm.plugin.game.model.d0.b(strB, "business_data=" + URLEncoder.encode(e1Var2.O2, ProtocolPackage.ServerEncoding));
                            } catch (UnsupportedEncodingException unused) {
                            }
                        }
                        if (com.tencent.mm.plugin.game.commlib.i.k() != null && com.tencent.mm.plugin.game.commlib.i.k().f386692h && q0Var2.f131982h == 1) {
                            strB = com.tencent.mm.plugin.game.model.d0.b(strB, "fromReddotExternPage=1");
                        }
                    }
                    r0Var.f131993e = strB;
                    r0Var.jump_url = strB;
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("preInjectData", this.f132289f.G2.f131922a);
                    } catch (JSONException e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterUI", e17.getMessage(), null);
                    }
                    aw2.f.s(this, r0Var, "", jSONObject2.toString(), null);
                    overridePendingTransition(nc.f196245a, nc.f196246b);
                }
            }
        }
        finish();
    }
}
