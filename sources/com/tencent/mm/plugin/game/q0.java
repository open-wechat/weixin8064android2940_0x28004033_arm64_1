package com.tencent.mm.plugin.game;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.Iterator;
import java.util.Objects;
import nt0.e2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class q0 implements s53.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f132194d;

    public q0(p0 p0Var) {
        this.f132194d = p0Var;
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) throws JSONException {
        if (vs4.c.f385908d) {
            return;
        }
        if (d0Var != null) {
            String str = d0Var.f351944a;
            if (!x8.K0(str) && Objects.equals(d0Var.f351945b, "insert")) {
                if (!str.equals("gh_25d9ac85a4bc")) {
                    int iC = e2.c(1);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("totalUnreadCount", iC);
                    } catch (JSONException unused) {
                    }
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
                    com.tencent.mm.plugin.lite.w.k("wxalite7f2b757eb3c356d7b3d4291ded2f7743", "game.gamePluginDataChange", jSONObject);
                    return;
                }
                Iterator it = d0Var.f351946c.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject2 = new JSONObject(this.f132194d.Ma((i8) it.next()));
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("newMessage", jSONObject2);
                    } catch (JSONException unused2) {
                    }
                    ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
                    com.tencent.mm.plugin.lite.w.k("wxalite7f2b757eb3c356d7b3d4291ded2f7743", "game.gamePluginDataChange", jSONObject3);
                }
                return;
            }
        }
        if (d0Var != null) {
            m2.s("MicroMsg.GameExternalService", "onNotifyChange talker:%s func:%s", d0Var.f351944a, d0Var.f351945b);
        }
    }
}
