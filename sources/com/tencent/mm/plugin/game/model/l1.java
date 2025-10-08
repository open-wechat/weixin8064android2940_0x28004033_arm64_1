package com.tencent.mm.plugin.game.model;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import vv2.o4;
import vv2.p4;

/* loaded from: classes8.dex */
public class l1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131923d;

    public l1(i1 i1Var, String str) {
        this.f131923d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        o4 o4Var = new o4();
        o4Var.f386654d = "zh_CN";
        o4Var.f386655e = "";
        vv2.g gVar = new vv2.g();
        gVar.f386400d = Build.VERSION.SDK_INT;
        gVar.f386401e = vi.d.e(com.tencent.mm.sdk.platformtools.a3.f181960a).f381907d;
        o4Var.f386656f = gVar;
        o4Var.f386657g = ((ArrayList) ((com.tencent.mm.plugin.game.p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().c2()).size();
        String str = this.f131923d;
        o4Var.f386658h = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = o4Var;
        lVar.f66575b = new p4();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamemsgpushappsvr/pullusermessage";
        lVar.f66577d = 9175;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        if (x8.K0(str)) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_GAME_REDDOT_LAST_PULL_MSG_TIME_SEC_LONG, Long.valueOf(x8.i1()));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageService", "gamelog.srv_msg, service,PullUserMessageRequest,transData:%s", str);
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new k1(this));
    }
}
