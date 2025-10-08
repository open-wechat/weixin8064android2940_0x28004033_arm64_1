package com.tencent.mm.plugin.game.ui;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o2 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameDetailRankLikedUI f133238d;

    public o2(GameDetailRankLikedUI gameDetailRankLikedUI) {
        this.f133238d = gameDetailRankLikedUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        GameDetailRankLikedUI gameDetailRankLikedUI = this.f133238d;
        if (i16 != 0 || i17 != 0) {
            int i18 = GameDetailRankLikedUI.f132310h;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsgGameDetailRankLikedUI", "CGI return is not OK. (%d, %d)(%s)", Integer.valueOf(i16), Integer.valueOf(i17), str);
            gameDetailRankLikedUI.finish();
            return 0;
        }
        vv2.r2 r2Var = (vv2.r2) oVar.f66621b.f66604a;
        q2 q2Var = gameDetailRankLikedUI.f132312f;
        LinkedList linkedList = r2Var.f386717d;
        if (linkedList == null) {
            q2Var.getClass();
        } else {
            LinkedList linkedList2 = (LinkedList) q2Var.f133273e;
            linkedList2.clear();
            linkedList2.addAll(linkedList);
            q2Var.notifyDataSetChanged();
        }
        gameDetailRankLikedUI.f132313g.dismiss();
        return 0;
    }
}
