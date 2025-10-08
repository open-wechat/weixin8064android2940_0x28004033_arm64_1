package com.tencent.mm.plugin.game.commlib.util;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class d {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a() {
        /*
            java.lang.String r0 = "exp_id"
            java.lang.String r1 = "disable_android"
            rg0.b0 r2 = rg0.j1.u()
            com.tencent.mm.storage.r2 r2 = r2.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_GAME_REDDOT_LEVELUP_SHUTDOWN_TIME_SEC_LONG
            r4 = 0
            long r2 = r2.t(r3, r4)
            com.tencent.mm.sdk.platformtools.x8.i1()
            long r4 = com.tencent.mm.sdk.platformtools.x8.i1()
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r3 = 0
            if (r2 >= 0) goto L21
            return r3
        L21:
            java.lang.Class<ud0.l> r2 = ud0.l.class
            bv4.m r2 = bv4.n0.c(r2)
            ud0.l r2 = (ud0.l) r2
            iw1.d0 r4 = iw1.d0.clicfg_game_center_exp_22t4_new_redpoint
            java.lang.String r5 = ""
            ud0.i r2 = (ud0.i) r2
            java.lang.String r2 = r2.da(r4, r5)
            r4 = 1
            if (r2 == 0) goto L3e
            int r5 = r2.length()
            if (r5 != 0) goto L3e
            r5 = r4
            goto L3f
        L3e:
            r5 = r3
        L3f:
            if (r5 == 0) goto L42
            return r3
        L42:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L6b
            r5.<init>(r2)     // Catch: org.json.JSONException -> L6b
            boolean r2 = r5.has(r1)     // Catch: org.json.JSONException -> L6b
            if (r2 == 0) goto L55
            int r1 = r5.getInt(r1)     // Catch: org.json.JSONException -> L6b
            if (r1 != r4) goto L55
            r1 = r4
            goto L56
        L55:
            r1 = r3
        L56:
            boolean r2 = r5.has(r0)     // Catch: org.json.JSONException -> L6b
            if (r2 == 0) goto L64
            int r0 = r5.getInt(r0)     // Catch: org.json.JSONException -> L6b
            if (r0 != r4) goto L64
            r0 = r4
            goto L65
        L64:
            r0 = r3
        L65:
            if (r1 != 0) goto L6a
            if (r0 == 0) goto L6a
            r3 = r4
        L6a:
            return r3
        L6b:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            r1 = 0
            java.lang.String r2 = "GameABConfig"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.commlib.util.d.a():boolean");
    }

    public static final boolean b() {
        try {
            return new JSONObject(((ud0.i) ((ud0.l) n0.c(ud0.l.class))).da(d0.clicfg_game_center_friends_ui_reddot_special_android, "")).optBoolean("jumpdirectly");
        } catch (JSONException e16) {
            m2.e("GameABConfig", e16.getMessage(), null);
            return false;
        }
    }

    public static final boolean c() {
        try {
            return new JSONObject(((ud0.i) ((ud0.l) n0.c(ud0.l.class))).da(d0.clicfg_game_center_friends_ui_reddot_special_android, "")).optBoolean("jumpfinder");
        } catch (JSONException e16) {
            m2.e("GameABConfig", e16.getMessage(), null);
            return false;
        }
    }
}
