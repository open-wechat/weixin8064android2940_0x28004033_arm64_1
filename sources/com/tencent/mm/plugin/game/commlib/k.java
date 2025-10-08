package com.tencent.mm.plugin.game.commlib;

import android.os.Build;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.plugin.game.h0;
import com.tencent.mm.plugin.game.protobuf.GetGameCenterGlobalSettingResponse;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import vt2.a1;
import vv2.u1;

/* loaded from: classes6.dex */
public class k extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f130981d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f130982e;

    public k(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new u1();
        lVar.f66575b = new GetGameCenterGlobalSettingResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getgamecenterglobalsetting";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.pay.s.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f130982e = oVarA;
        u1 u1Var = (u1) oVarA.f66620a.f66594a;
        u1Var.f386798d = k2.d();
        ((h0) a1.a()).getClass();
        String strD = com.tencent.mm.plugin.game.model.f.d(a3.f181960a);
        u1Var.f386799e = x8.K0(strD) ? x8.c0(a3.f181960a) : strD;
        u1Var.f386800f = a0.f181947b;
        vv2.g gVar = new vv2.g();
        u1Var.f386801g = gVar;
        gVar.f386400d = Build.VERSION.SDK_INT;
        gVar.f386401e = q7.c.b(a3.f181960a);
        u1Var.f386802h = i16;
        m2.j("MicroMsg.NetSceneGetGameGlobalConfig", "lang=%s, country=%s, releaseChannel=%s, osVersion = %d, deviceLevel = %d, scene:%d", u1Var.f386798d, u1Var.f386799e, Integer.valueOf(u1Var.f386800f), Integer.valueOf(u1Var.f386801g.f386400d), Integer.valueOf(u1Var.f386801g.f386401e), Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f130981d = u0Var;
        return dispatch(sVar, this.f130982e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.pay.s.CTRL_INDEX;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r4, int r5, int r6, java.lang.String r7, com.tencent.mm.network.v0 r8, byte[] r9) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.commlib.k.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
