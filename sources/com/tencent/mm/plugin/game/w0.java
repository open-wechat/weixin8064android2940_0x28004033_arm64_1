package com.tencent.mm.plugin.game;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import vv2.h2;
import vv2.i2;

/* loaded from: classes9.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f133467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f133468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f133469f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f133470g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f133471h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f133472i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ vt2.h1 f133473m;

    public w0(p0 p0Var, String str, String str2, String str3, Context context, String str4, String str5, vt2.h1 h1Var) {
        this.f133467d = str;
        this.f133468e = str2;
        this.f133469f = str3;
        this.f133470g = context;
        this.f133471h = str4;
        this.f133472i = str5;
        this.f133473m = h1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        au2.f fVar = new au2.f(this.f133467d, this.f133468e, this.f133469f);
        Context context = this.f133470g;
        String str = this.f133471h;
        vt2.h1 h1Var = this.f133473m;
        if (str == null || str.length() == 0) {
            HashMap map = new HashMap();
            map.put("error", "appId is invalid");
            h1Var.a(map);
            return;
        }
        String str2 = fVar.f9301a;
        m2.j("MicroMsg.CgiGetLaunchGameInfo", "reportStartAction appId = %s, gameAppId = %s", str2, str);
        HashMap map2 = new HashMap();
        map2.put("pubappid", str2);
        com.tencent.mm.game.report.l.f(context, 103, 10301, 1, 41002, str, 0, com.tencent.mm.game.report.l.b(map2));
        fVar.f9304d = this.f133472i;
        h2 h2Var = new h2();
        h2Var.f386460d = str;
        h2Var.f386461e = str2;
        h2Var.f386462f = fVar.f9302b;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = h2Var;
        lVar.f66575b = new i2();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getlaunchgameinfo";
        lVar.f66577d = 5060;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new au2.b(fVar, h1Var, context));
    }
}
