package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import org.json.JSONObject;
import wq4.jp1;
import wq4.mx3;
import wq4.wz0;
import wq4.zg0;

/* loaded from: classes9.dex */
public final class x0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ FinderAppPushRouteProxyUI f104871a;

    /* renamed from: b */
    public final /* synthetic */ String f104872b;

    public x0(FinderAppPushRouteProxyUI finderAppPushRouteProxyUI, String str) {
        this.f104871a = finderAppPushRouteProxyUI;
        this.f104872b = str;
    }

    @Override // a65.a
    public Object call(Object obj) throws Throwable {
        jp1 liveInfo;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.AppPushRouteProxyUI", "[CgiGetFinderFeedComment] errType=" + fVar.f66520a + " errCode=" + fVar.f66521b, null);
        int i16 = fVar.f66521b;
        FinderAppPushRouteProxyUI finderAppPushRouteProxyUI = this.f104871a;
        if (i16 == -4200) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            int i17 = FinderAppPushRouteProxyUI.B;
            g0Var.c(23669, finderAppPushRouteProxyUI.b7(), "return", Long.valueOf(System.currentTimeMillis()), "-4200", 1, 2);
            Intent intent = (Intent) finderAppPushRouteProxyUI.getIntent().getParcelableExtra("KEY_JUMP_HOT_INTENT");
            FinderAppPushRouteProxyUI.T6(finderAppPushRouteProxyUI);
            finderAppPushRouteProxyUI.U6(intent);
        } else {
            JSONObject jSONObject = new JSONObject();
            int i18 = FinderAppPushRouteProxyUI.B;
            jSONObject.put("client_trigger_scene", finderAppPushRouteProxyUI.a7());
            com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            String strB7 = finderAppPushRouteProxyUI.b7();
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            g0Var2.c(23498, strB7, 1, lValueOf, wk5.i0.r(string, ",", ";", false), Integer.valueOf(finderAppPushRouteProxyUI.Y6()), Integer.valueOf(finderAppPushRouteProxyUI.Z6()), (String) ((oh5.n) finderAppPushRouteProxyUI.A).getValue(), (String) ((oh5.n) finderAppPushRouteProxyUI.f103372z).getValue());
            wz0 wz0Var = (wz0) fVar.f66523d;
            FinderObject finderObject = (FinderObject) wz0Var.getCustom(2);
            FinderObject finderObject2 = (FinderObject) wz0Var.getCustom(2);
            if (((finderObject2 == null || (liveInfo = finderObject2.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0)) == 0 || ((FinderObject) wz0Var.getCustom(2)) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.AppPushRouteProxyUI", "get liveId failed.", null);
                g0Var2.c(23669, finderAppPushRouteProxyUI.b7(), "return", Long.valueOf(System.currentTimeMillis()), "liveId == 0L", 1, 2);
                int iIntValue = ((Number) ((oh5.n) finderAppPushRouteProxyUI.f103366t).getValue()).intValue();
                if (iIntValue == 4) {
                    Intent intent2 = new Intent();
                    intent2.addFlags(67108864);
                    intent2.putExtra("preferred_tab", 0);
                    oq4.l.u(finderAppPushRouteProxyUI, ".ui.LauncherUI", intent2, null);
                    finderAppPushRouteProxyUI.overridePendingTransition(R.anim.e4, R.anim.ed);
                } else if (iIntValue == 5) {
                    Intent intent3 = new Intent();
                    intent3.addFlags(67108864);
                    intent3.putExtra("preferred_tab", 2);
                    oq4.l.u(finderAppPushRouteProxyUI, ".ui.LauncherUI", intent3, null);
                    finderAppPushRouteProxyUI.overridePendingTransition(R.anim.e4, R.anim.ed);
                }
            } else if (finderObject != null) {
                Intent intent4 = new Intent();
                if ((finderAppPushRouteProxyUI.V6() & 2) != 0) {
                    dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
                    long jX6 = finderAppPushRouteProxyUI.X6();
                    ((f12.a1) qaVar).getClass();
                    v52.y1.f378742i = jX6;
                }
                if ((finderAppPushRouteProxyUI.V6() & 8) != 0) {
                    dz0.qa qaVar2 = (dz0.qa) bv4.n0.c(dz0.qa.class);
                    long jX62 = finderAppPushRouteProxyUI.X6();
                    ((f12.a1) qaVar2).getClass();
                    v52.y1.f378743j = jX62;
                }
                intent4.putExtra("key_enter_live_param_visitor_enter_scene", finderAppPushRouteProxyUI.getIntent().getIntExtra("key_enter_live_param_visitor_enter_scene", 0));
                intent4.putExtra("KEY_TASK_ID", finderAppPushRouteProxyUI.b7());
                intent4.putExtra("key_enter_live_param_by_pass_type", finderAppPushRouteProxyUI.getIntent().getIntExtra("key_enter_live_param_by_pass_type", 0));
                intent4.putExtra("key_enter_live_param_by_pass_info", finderAppPushRouteProxyUI.getIntent().getStringExtra("key_enter_live_param_by_pass_info"));
                intent4.putExtra("KEY_ENTER_LIVE_PARAM_APP_PUSH_TASK_ID", finderAppPushRouteProxyUI.getIntent().getStringExtra("KEY_ENTER_LIVE_PARAM_APP_PUSH_TASK_ID"));
                cl2.k.f24702a.n(FinderItem.Companion.a(finderObject, 0), cl2.j.f24700l);
                FinderAppPushRouteProxyUI.T6(finderAppPushRouteProxyUI);
                ArrayList arrayList = new ArrayList();
                arrayList.add(finderObject);
                zg0 zg0Var = new zg0();
                zg0Var.set(0, this.f104872b);
                zg0Var.set(1, "");
                zg0Var.set(2, Boolean.FALSE);
                zg0Var.set(3, -1);
                zg0Var.set(4, -1);
                zg0Var.set(5, 1);
                mx3 mx3Var = new mx3();
                mx3Var.set(1, 65);
                String nickname = finderObject.getNickname();
                mx3Var.set(2, nickname != null ? nickname : "");
                zg0Var.set(6, mx3Var);
                zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ((v52.f1) e0Var).ma(context, intent4, arrayList, 0, zg0Var, null);
                g0Var2.c(23669, finderAppPushRouteProxyUI.b7(), "getcommentdetail", Long.valueOf(System.currentTimeMillis()), "", 1, 2);
            }
        }
        return oh5.f0.f319900a;
    }
}
