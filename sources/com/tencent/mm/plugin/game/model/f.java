package com.tencent.mm.plugin.game.model;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import com.tencent.mm.plugin.game.ui.p5;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public abstract class f {
    public static String a() {
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("game_center_pref", 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("game_ban_msg_type_array", "");
        }
        return null;
    }

    public static String b() {
        String strC0 = x8.c0(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (x8.K0(strC0)) {
            strC0 = "CN";
        }
        return strC0.toUpperCase();
    }

    public static String c(String str) throws IOException {
        String str2;
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets().open("game_region_default.txt");
                byte[] bArr = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr);
                str2 = new String(bArr);
                try {
                    inputStreamOpen.close();
                } catch (IOException e16) {
                    boolean z16 = x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterLogic", "exception:%s", c4.c(e16));
                }
            } catch (IOException e17) {
                boolean z17 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterLogic", "exception:%s", c4.c(e17));
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e18) {
                        boolean z18 = x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterLogic", "exception:%s", c4.c(e18));
                    }
                }
                str2 = "";
            }
            String[] strArrSplit = str2.trim().split("\\|");
            if (strArrSplit.length >= 3) {
                return "zh_CN".equalsIgnoreCase(str) ? strArrSplit[0] : ("zh_TW".equalsIgnoreCase(str) || "zh_HK".equalsIgnoreCase(str)) ? strArrSplit[1] : strArrSplit[2];
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterLogic", "this region default title has problem %s", str2);
            return "";
        } catch (Throwable th6) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException e19) {
                    boolean z19 = x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameCenterLogic", "exception:%s", c4.c(e19));
                }
            }
            throw th6;
        }
    }

    public static String d(Context context) {
        return context.getSharedPreferences("game_center_pref", 0).getString("game_region_code", "");
    }

    public static LinkedList e(Context context) {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).aa().f131760a);
        return linkedList;
    }

    public static ShapeDrawable f(Context context, int i16, int i17) {
        float f16 = i17;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{f16, f16, f16, f16, f16, f16, f16, f16}, null, null));
        shapeDrawable.getPaint().setColor(i16);
        return shapeDrawable;
    }

    public static p5 g(Context context) {
        String strD = d(context);
        if (x8.K0(strD)) {
            strD = b();
        }
        return (p5) ((LinkedHashMap) aw2.b.f10079a.a()).get(strD);
    }

    public static LinkedList h(Context context) {
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).aa().f131761b);
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.pluginsdk.model.app.m mVar = (com.tencent.mm.pluginsdk.model.app.m) it.next();
            boolean z16 = false;
            if (mVar != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCenterLogic", "appinfo:[%s], appinfo flag:[%d]", mVar.field_appId, Integer.valueOf(mVar.field_appInfoFlag));
                if ((mVar.field_appInfoFlag & 4) > 0) {
                    z16 = true;
                }
            }
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameCenterLogic", "app should not show in gamecenter:[%s]", mVar.field_appName);
                linkedList2.add(mVar);
            }
        }
        if (linkedList2.size() > 0) {
            linkedList.removeAll(linkedList2);
        }
        return linkedList;
    }

    public static String i(p5 p5Var) {
        StringBuffer stringBuffer = new StringBuffer();
        if (p5Var != null) {
            String strD = com.tencent.mm.sdk.platformtools.k2.d();
            boolean z16 = x8.f182599a;
            if (strD == null) {
                strD = "";
            }
            if ("zh_CN".equalsIgnoreCase(strD)) {
                stringBuffer.append(p5Var.f133262a);
            } else if ("zh_TW".equalsIgnoreCase(strD) || "zh_HK".equalsIgnoreCase(strD)) {
                stringBuffer.append(p5Var.f133263b);
            } else {
                stringBuffer.append(p5Var.f133264c);
            }
        }
        return stringBuffer.toString();
    }

    public static void j(Context context, String str) {
        k(context, str, null, "WX_GameCenter", new d(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void k(android.content.Context r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, com.tencent.mm.pluginsdk.model.app.t4 r14) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.f.k(android.content.Context, java.lang.String, java.lang.String, java.lang.String, com.tencent.mm.pluginsdk.model.app.t4):void");
    }

    public static void l(int i16) {
        String strValueOf = String.valueOf(i16);
        String strA = a();
        if (x8.K0(strA)) {
            return;
        }
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("game_center_pref", 0);
        String[] strArrSplit = strA.split(",");
        StringBuilder sb6 = new StringBuilder();
        for (String str : strArrSplit) {
            if (!str.equals(strValueOf)) {
                sb6.append(str);
                sb6.append(",");
            }
        }
        if (sb6.length() > 0) {
            sb6.deleteCharAt(sb6.length() - 1);
        }
        sharedPreferences.edit().putString("game_ban_msg_type_array", sb6.toString()).apply();
    }

    public static void m(Context context, String str) {
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
        SharedPreferences sharedPreferences = context.getSharedPreferences("game_center_pref", 0);
        String string = sharedPreferences.getString("download_app_id_time_map", "");
        if (x8.K0(string)) {
            sharedPreferences.edit().putString("download_app_id_time_map", str + "-" + strValueOf).commit();
            return;
        }
        if (!string.contains(str)) {
            sharedPreferences.edit().putString("download_app_id_time_map", string + "," + str + "-" + strValueOf).apply();
            return;
        }
        String str2 = new String();
        String[] strArrSplit = string.split(",");
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            String str3 = strArrSplit[i16];
            if (str3.contains(str)) {
                str3 = str + "-" + strValueOf;
            }
            str2 = i16 == strArrSplit.length - 1 ? str2 + str3 : str2 + str3 + ",";
        }
        sharedPreferences.edit().putString("download_app_id_time_map", str2).apply();
    }

    public static void n(int i16) {
        String strValueOf = String.valueOf(i16);
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("game_center_pref", 0);
        String strA = a();
        if (!x8.K0(strA)) {
            for (String str : strA.split(",")) {
                if (str.equals(strValueOf)) {
                    return;
                }
            }
            strValueOf = strA + "," + strValueOf;
        }
        sharedPreferences.edit().putString("game_ban_msg_type_array", strValueOf).apply();
    }
}
