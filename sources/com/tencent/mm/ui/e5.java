package com.tencent.mm.ui;

import android.graphics.Color;
import com.tencent.mm.autogen.events.QueryGameLifeMsgEvent;
import dl.ep;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class e5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QueryGameLifeMsgEvent f195426d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f195427e;

    public e5(FindMoreFriendsUI findMoreFriendsUI, QueryGameLifeMsgEvent queryGameLifeMsgEvent) {
        this.f195427e = findMoreFriendsUI;
        this.f195426d = queryGameLifeMsgEvent;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, JSONException, IOException, IllegalArgumentException, InvocationTargetException {
        JSONObject jSONObject;
        FindMoreFriendsUI findMoreFriendsUI = this.f195427e;
        GameIconViewTipPreference gameIconViewTipPreference = (GameIconViewTipPreference) findMoreFriendsUI.f185066w.h("more_tab_game_recommend");
        if (gameIconViewTipPreference == null) {
            return;
        }
        if (findMoreFriendsUI.f185064v.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, update, gamemsg handleUpdateGameLife but in finder reddot.", null);
            return;
        }
        gameIconViewTipPreference.m0();
        if (com.tencent.mm.plugin.game.commlib.i.r().booleanValue()) {
            findMoreFriendsUI.U0(gameIconViewTipPreference, 8, 8, 8, false, 8, 8, 8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, update, gamemsg handleUpdateGameLife but in silenceMode.", null);
            return;
        }
        QueryGameLifeMsgEvent queryGameLifeMsgEvent = this.f195426d;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(queryGameLifeMsgEvent.f51983g.f212728b);
        ep epVar = queryGameLifeMsgEvent.f51983g;
        if (!zK0) {
            gameIconViewTipPreference.j0(epVar.f212728b, -1, Color.parseColor("#8c8c8c"));
        }
        gameIconViewTipPreference.V();
        if (com.tencent.mm.sdk.platformtools.x8.K0(epVar.f212729c)) {
            findMoreFriendsUI.U0(gameIconViewTipPreference, 8, 8, 0, false, 8, 8, 8);
        } else {
            gameIconViewTipPreference.Y(null);
            x05.a.a(gameIconViewTipPreference.R, epVar.f212729c);
            findMoreFriendsUI.U0(gameIconViewTipPreference, 8, 8, 0, false, 0, 0, 0);
        }
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_GAME_LIFE_REPORTED_MSG_ID_LONG;
        if (com.tencent.mm.sdk.platformtools.x8.r1((Long) r2VarD.m(y2Var, 0L)) != epVar.f212731e) {
            rg0.j1.u().d().x(y2Var, Long.valueOf(epVar.f212731e));
            if (vt2.a1.a() != null && findMoreFriendsUI.I) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, report, gamelife exposure | unreadcount:%d", Integer.valueOf(epVar.f212730d));
                int i16 = epVar.f212730d;
                JSONObject jSONObject2 = new JSONObject();
                iw2.j jVarMa = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).ma();
                int i17 = jVarMa.f274803d;
                try {
                    jSONObject = new JSONObject(jVarMa.f274802c);
                } catch (JSONException e16) {
                    e = e16;
                }
                try {
                    jSONObject.put("chatmsg_num", String.valueOf(i16));
                } catch (JSONException e17) {
                    e = e17;
                    jSONObject2 = jSONObject;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GameDelegateImpl", e, "", new Object[0]);
                    jSONObject = jSONObject2;
                    com.tencent.mm.game.report.l.d(com.tencent.mm.sdk.platformtools.a3.f181960a, 9, 901, 1, 1, 0, null, 0, i17, null, null, com.tencent.mm.game.report.l.a("resource", String.valueOf(4), jSONObject.toString(), null));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, update, gamelife complete | unreadcount:%d \uff5ctitle:%s", Integer.valueOf(epVar.f212730d), epVar.f212728b);
                    findMoreFriendsUI.G = true;
                    findMoreFriendsUI.f185052J = epVar.f212730d;
                }
                com.tencent.mm.game.report.l.d(com.tencent.mm.sdk.platformtools.a3.f181960a, 9, 901, 1, 1, 0, null, 0, i17, null, null, com.tencent.mm.game.report.l.a("resource", String.valueOf(4), jSONObject.toString(), null));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FindMoreFriendsUI", "gamelog.reddot, finder, update, gamelife complete | unreadcount:%d \uff5ctitle:%s", Integer.valueOf(epVar.f212730d), epVar.f212728b);
        findMoreFriendsUI.G = true;
        findMoreFriendsUI.f185052J = epVar.f212730d;
    }
}
