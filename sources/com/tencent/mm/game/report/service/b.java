package com.tencent.mm.game.report.service;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wd0.g;

/* loaded from: classes8.dex */
public final class b implements h3 {

    /* renamed from: d */
    public final /* synthetic */ wd0.a f64208d;

    public b(wd0.a aVar) {
        this.f64208d = aVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        g gVar;
        m2.j("MicroMsg.GameChatReport", "tryDoScene, errType = %d, errCode = %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 0 && i17 == 0 && (gVar = this.f64208d.f390560d) != null) {
            j1.u().d().x(y2.USERINFO_GAME_CHAT_UNREAD_MSG_SEQ_LONG_SYNC, Long.valueOf(gVar.f390575e));
            j1.u().d().x(y2.USERINFO_GAME_CHAT_UNREAD_MSG_STATE_BOOLEAN_SYNC, Boolean.valueOf(gVar.f390576f));
        }
        c.f64212d = false;
        c.f64209a.b();
        return 0;
    }
}
