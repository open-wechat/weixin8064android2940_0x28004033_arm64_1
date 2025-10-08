package rv2;

import android.database.Cursor;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.webview.ui.tools.WebViewStubCallbackWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes9.dex */
public class d0 extends bv4.w implements vt2.n1 {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f349782d = new HashMap();

    public static void aa(d0 d0Var, boolean z16, String str) {
        vt2.g1 g1VarNa;
        d0Var.getClass();
        if (x8.K0(str) || (g1VarNa = ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).Na(str)) == null) {
            return;
        }
        if (z16) {
            wv2.b.a(g1VarNa.f386069b, 3L, 103, 10, 0, g1VarNa.f386077j);
        } else {
            wv2.b.a(g1VarNa.f386069b, 3L, 103, 10, 1, g1VarNa.f386077j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Ba(java.lang.String r16, int r17, java.util.LinkedList r18, java.lang.String r19, int r20, vt2.m1 r21) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rv2.d0.Ba(java.lang.String, int, java.util.LinkedList, java.lang.String, int, vt2.m1):void");
    }

    public JSONArray Ca(JSONArray jSONArray, boolean z16) {
        Iterator it;
        JSONArray jSONArray2;
        JSONArray jSONArray3;
        LinkedList linkedList;
        JSONArray jSONArray4;
        String str;
        Iterator it5;
        JSONArray jSONArray5;
        JSONArray jSONArray6 = new JSONArray();
        String str2 = ",";
        if (z16) {
            g0 g0VarDa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da();
            g0VarDa.getClass();
            String str3 = String.format("select * from %s where %s<>%d", "GameHaowanPublishEdition", "publishState", 2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "queryAllNotFinished, sql : %s", str3);
            Cursor cursorRawQuery = g0VarDa.rawQuery(str3, new String[0]);
            if (cursorRawQuery == null) {
                linkedList = null;
            } else {
                linkedList = new LinkedList();
                while (cursorRawQuery.moveToNext()) {
                    x xVar = new x();
                    xVar.convertFrom(cursorRawQuery);
                    linkedList.add(xVar);
                }
                cursorRawQuery.close();
            }
            if (x8.L0(linkedList)) {
                return null;
            }
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                x xVar2 = (x) it6.next();
                String str4 = xVar2.field_taskId;
                int i16 = xVar2.field_publishState;
                String str5 = xVar2.field_localIdList;
                String str6 = xVar2.field_BusinessData;
                long j16 = xVar2.field_createTime;
                int i17 = xVar2.field_mixState;
                try {
                    boolean z17 = aw2.f.f10092a;
                    jSONArray4 = jSONArray6;
                    it5 = it6;
                    try {
                        String[] strArrSplit = str5.substring(1, str5.length() - 1).split(str2);
                        jSONArray5 = new JSONArray();
                        str = str2;
                        for (String str7 : strArrSplit) {
                            try {
                                jSONArray5.put(str7.trim());
                            } catch (Exception unused) {
                                jSONArray5 = null;
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("postId", str4);
                                jSONObject.put("state", i16);
                                jSONObject.put("localIds", jSONArray5);
                                jSONObject.put("extra", str6);
                                jSONObject.put("createTime", j16);
                                jSONObject.put("mixState", i17);
                                JSONArray jSONArray7 = jSONArray4;
                                jSONArray7.put(jSONObject);
                                it6 = it5;
                                jSONArray6 = jSONArray7;
                                str2 = str;
                            }
                        }
                    } catch (Exception unused2) {
                        str = str2;
                    }
                } catch (Exception unused3) {
                    jSONArray4 = jSONArray6;
                    str = str2;
                    it5 = it6;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("postId", str4);
                    jSONObject2.put("state", i16);
                    jSONObject2.put("localIds", jSONArray5);
                    jSONObject2.put("extra", str6);
                    jSONObject2.put("createTime", j16);
                    jSONObject2.put("mixState", i17);
                } catch (JSONException unused4) {
                }
                JSONArray jSONArray72 = jSONArray4;
                jSONArray72.put(jSONObject2);
                it6 = it5;
                jSONArray6 = jSONArray72;
                str2 = str;
            }
            return jSONArray6;
        }
        String str8 = ",";
        JSONArray jSONArray8 = jSONArray6;
        LinkedList linkedListB = aw2.f.b(jSONArray);
        if (x8.L0(linkedListB)) {
            return null;
        }
        LinkedList linkedListG0 = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().G0(linkedListB);
        if (x8.L0(linkedListG0)) {
            return null;
        }
        Iterator it7 = linkedListG0.iterator();
        while (it7.hasNext()) {
            x xVar3 = (x) it7.next();
            String str9 = xVar3.field_taskId;
            int i18 = xVar3.field_publishState;
            String str10 = xVar3.field_localIdList;
            String str11 = xVar3.field_BusinessData;
            long j17 = xVar3.field_createTime;
            int i19 = xVar3.field_mixState;
            try {
                boolean z18 = aw2.f.f10092a;
                it = it7;
            } catch (Exception unused5) {
                it = it7;
            }
            try {
                String strSubstring = str10.substring(1, str10.length() - 1);
                String str12 = str8;
                try {
                    String[] strArrSplit2 = strSubstring.split(str12);
                    jSONArray3 = new JSONArray();
                    jSONArray2 = jSONArray8;
                    str8 = str12;
                    for (String str13 : strArrSplit2) {
                        try {
                            jSONArray3.put(str13.trim());
                        } catch (Exception unused6) {
                            jSONArray3 = null;
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("postId", str9);
                            jSONObject3.put("state", i18);
                            jSONObject3.put("localIds", jSONArray3);
                            jSONObject3.put("extra", str11);
                            jSONObject3.put("createTime", j17);
                            jSONObject3.put("mixState", i19);
                            jSONArray8 = jSONArray2;
                            jSONArray8.put(jSONObject3);
                            it7 = it;
                        }
                    }
                } catch (Exception unused7) {
                    jSONArray2 = jSONArray8;
                    str8 = str12;
                }
            } catch (Exception unused8) {
                jSONArray2 = jSONArray8;
                jSONArray3 = null;
                JSONObject jSONObject32 = new JSONObject();
                jSONObject32.put("postId", str9);
                jSONObject32.put("state", i18);
                jSONObject32.put("localIds", jSONArray3);
                jSONObject32.put("extra", str11);
                jSONObject32.put("createTime", j17);
                jSONObject32.put("mixState", i19);
                jSONArray8 = jSONArray2;
                jSONArray8.put(jSONObject32);
                it7 = it;
            }
            JSONObject jSONObject322 = new JSONObject();
            try {
                jSONObject322.put("postId", str9);
                jSONObject322.put("state", i18);
                jSONObject322.put("localIds", jSONArray3);
                jSONObject322.put("extra", str11);
                jSONObject322.put("createTime", j17);
                jSONObject322.put("mixState", i19);
            } catch (JSONException unused9) {
            }
            jSONArray8 = jSONArray2;
            jSONArray8.put(jSONObject322);
            it7 = it;
        }
        return jSONArray8;
    }

    public void da(JSONArray jSONArray, boolean z16) {
        LinkedList linkedList;
        HashMap map = this.f349782d;
        if (!z16) {
            LinkedList linkedListB = aw2.f.b(jSONArray);
            if (x8.L0(linkedListB)) {
                return;
            }
            Iterator it = linkedListB.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                d3 d3Var = (d3) map.remove(str);
                if (d3Var != null) {
                    d3Var.b();
                }
                fa(str, 1);
            }
            ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().x0(linkedListB);
            return;
        }
        Iterator it5 = map.keySet().iterator();
        while (it5.hasNext()) {
            ((d3) map.get((String) it5.next())).b();
        }
        g0 g0VarDa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da();
        g0VarDa.getClass();
        String str2 = String.format("select * from %s", "GameHaowanPublishEdition");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "queryAll, sql : %s", str2);
        Cursor cursorRawQuery = g0VarDa.rawQuery(str2, new String[0]);
        if (cursorRawQuery == null) {
            linkedList = null;
        } else {
            LinkedList linkedList2 = new LinkedList();
            while (cursorRawQuery.moveToNext()) {
                x xVar = new x();
                xVar.convertFrom(cursorRawQuery);
                linkedList2.add(xVar);
            }
            cursorRawQuery.close();
            linkedList = linkedList2;
        }
        if (x8.L0(linkedList)) {
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).aa().x0(aw2.f.G(((x) it6.next()).field_localIdList));
            }
        }
        String str3 = String.format("delete from %s", "GameHaowanPublishEdition");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "deleteAll, sql : %s", str3);
        g0VarDa.execSQL("GameHaowanPublishEdition", str3);
        map.clear();
        fa("", 1);
    }

    public final void fa(final String str, final int i16) {
        Iterator it = vt2.s0.f386111a.iterator();
        while (it.hasNext()) {
            vt2.w1 w1Var = (vt2.w1) it.next();
            if (w1Var != null) {
                com.tencent.mm.plugin.webview.stub.g0 g0Var = (com.tencent.mm.plugin.webview.stub.g0) w1Var;
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("game_haowan_publish_post_id", str);
                    bundle.putInt("game_haowan_publish_retcode", i16);
                    Iterator it5 = ((ArrayList) g0Var.f173478a.f173432i).iterator();
                    while (it5.hasNext()) {
                        ((WebViewStubCallbackWrapper) it5.next()).f173737d.callback(254, bundle);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewStubService", "notify network change failed :%s", e16.getMessage());
                }
            }
        }
        zq.g.b(vt2.x1.class, new zq.o() { // from class: vt2.s0$$a
            @Override // zq.o
            public final boolean a(zq.n nVar) throws JSONException {
                String str2 = str;
                int i17 = i16;
                ((zb0.w0) ((x1) nVar)).getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("postId", str2);
                    jSONObject.put("result", i17);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "onPublishHaowanEnd");
                    bundle2.putString("data", jSONObject.toString());
                    ((z30.k) ((com.tencent.mm.ipcinvoker.wx_extension.j0) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.j0.class))).getClass();
                    ToolsProcessIPCService.a(bundle2, mj4.a.class, null);
                    if (!((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).qc()) {
                        return false;
                    }
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
                    com.tencent.mm.plugin.lite.w.l("onPublishHaowanEnd", jSONObject);
                    return false;
                } catch (Exception e17) {
                    String string = e17.toString();
                    int i18 = uk.b.f373543a;
                    m2.e("MicroMsg.HaowanPublishStateEvent", string, null);
                    return false;
                }
            }
        });
    }

    public String ga(int i16, int i17, JSONArray jSONArray, String str, boolean z16, int i18, vt2.m1 m1Var) {
        StringBuilder sb6 = new StringBuilder("");
        rg0.j1.i();
        sb6.append(rg0.j1.b().h());
        sb6.append("_");
        sb6.append(System.currentTimeMillis());
        String strG = rj.k.g(sb6.toString().getBytes());
        LinkedList linkedListB = aw2.f.b(jSONArray);
        x xVar = new x();
        xVar.field_taskId = strG;
        xVar.field_createTime = System.currentTimeMillis() / 1000;
        xVar.field_publishSource = i16;
        xVar.field_mediaType = i17;
        xVar.field_localIdList = x8.L0(linkedListB) ? "" : linkedListB.toString();
        xVar.field_BusinessData = str;
        xVar.field_compressImg = z16;
        xVar.field_sourceSceneId = i18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishImpl", "addToDB: " + ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().insert(xVar), null);
        return ma(i17, xVar, z16, m1Var);
    }

    public final String ma(int i16, x xVar, boolean z16, vt2.m1 m1Var) {
        if (x8.K0(xVar.field_localIdList)) {
            Ba(xVar.field_taskId, xVar.field_publishSource, null, xVar.field_BusinessData, xVar.field_sourceSceneId, m1Var);
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(new z(this, i16, xVar, z16, m1Var));
        }
        return xVar.field_taskId;
    }

    public String sa(String str) {
        x xVar;
        g0 g0VarDa = ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da();
        g0VarDa.getClass();
        String str2 = String.format("select * from %s where %s=\"%s\" and %s<>%d", "GameHaowanPublishEdition", "taskId", str, "publishState", 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanPublishStorage", "queryWhenPublishNotSuccess, sql : %s", str2);
        Cursor cursorRawQuery = g0VarDa.rawQuery(str2, new String[0]);
        if (cursorRawQuery == null) {
            xVar = null;
        } else {
            if (cursorRawQuery.moveToNext()) {
                xVar = new x();
                xVar.convertFrom(cursorRawQuery);
            } else {
                xVar = null;
            }
            cursorRawQuery.close();
        }
        if (xVar == null) {
            return null;
        }
        return ma(xVar.field_mediaType, xVar, xVar.field_compressImg, new vt2.m1());
    }

    public final void ya(String str) {
        ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().d1(str, 1);
        ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).da().e1(str, 1);
        com.tencent.mm.sdk.platformtools.x3.i(new a0(this, str), 2000L);
    }
}
