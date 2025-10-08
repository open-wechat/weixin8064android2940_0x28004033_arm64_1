package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class r {

    /* renamed from: a */
    public static r f131991a;

    public static void a(List list, boolean z16) {
        JSONArray jSONArray;
        int i16;
        if (x8.L0(list)) {
            return;
        }
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_GAME_FUNCTION_MSG_DELETED_STRING, "");
        if (str == null) {
            str = "";
        }
        int i17 = 0;
        try {
            jSONArray = !x8.K0(str) ? new JSONArray(str) : new JSONArray();
        } catch (JSONException e16) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GAME_FUNCTION_MSG_DELETED_STRING, "");
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GameControlCmdParser", e16, "", new Object[0]);
            jSONArray = null;
        }
        if (jSONArray == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (jSONArray.length() > 100) {
                jSONArray.remove(i17);
            }
            jSONArray.put(str2);
            e1 e1VarN = ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().n();
            if (e1VarN != null) {
                String str3 = e1VarN.field_gameMsgId;
                boolean z17 = x8.f182599a;
                if (str3 == null) {
                    str3 = "";
                }
                if (str3.equals(str2)) {
                    ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).fa().c(n1.GAME_REDDOT_EXIT_REVOKE);
                }
            }
            e1 e1VarG1 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().g1(str2);
            if (e1VarG1 == null || !str2.equals(e1VarG1.field_gameMsgId)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageService", "dont have msgId:%s for delete", str2);
                e1VarG1 = new e1();
                e1VarG1.field_gameMsgId = str2;
                i16 = i17;
            } else {
                ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().delete(e1VarG1, new String[i17]);
                i16 = 1;
            }
            int i18 = i16 != 0 ? 101 : 102;
            if (z16) {
                com.tencent.mm.game.report.l.d(com.tencent.mm.sdk.platformtools.a3.f181960a, 0, 0, 0, 403, i18, e1VarG1.field_appId, 0, e1VarG1.L2, e1VarG1.field_gameMsgId, e1VarG1.M2, com.tencent.mm.game.report.l.a("resource", String.valueOf(e1VarG1.W1.f131975a), e1VarG1.N2, null));
            }
            i17 = 0;
        }
        String string = jSONArray.toString();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GAME_FUNCTION_MSG_DELETED_STRING, string);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameControlCmdParser", "gamelog.srv_msg, service, ctrl_msg, delete_msg, deleted msg list:%s", string);
    }

    public static List b(String str, String str2, Map map) {
        String str3;
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            if (i16 == 0) {
                str3 = str + "." + str2;
            } else {
                str3 = str + "." + str2 + i16;
            }
            if (!map.containsKey(str3)) {
                return arrayList;
            }
            i16++;
            String str4 = (String) map.get(str3);
            if (!x8.K0(str4)) {
                arrayList.add(str4);
            }
        }
    }

    public static void c(String str, Map map, JSONObject jSONObject) {
        String str2 = ".sysmsg.control_command.auto_run_switch." + str;
        if (map.containsKey(str2)) {
            try {
                jSONObject.put(str, x8.O((String) map.get(str2), 0));
            } catch (JSONException unused) {
            }
        }
    }
}
