package com.tencent.mm.plugin.game.ui;

/* loaded from: classes9.dex */
public class q implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CreateOrJoinChatroomUI f133269d;

    public q(CreateOrJoinChatroomUI createOrJoinChatroomUI) {
        this.f133269d = createOrJoinChatroomUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        vv2.k1 k1Var = (vv2.k1) oVar.f66621b.f66604a;
        CreateOrJoinChatroomUI createOrJoinChatroomUI = this.f133269d;
        if (i16 == 0 && i17 == 0) {
            String str2 = k1Var.f386548d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreateOrJoinChatroomUI", "Join Url: %s", str2);
            int i18 = CreateOrJoinChatroomUI.f132216r;
            createOrJoinChatroomUI.G6();
            CreateOrJoinChatroomUI.F6(createOrJoinChatroomUI, str2);
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CreateOrJoinChatroomUI", "CGI return is not OK. (%d, %d)(%s)", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 4) {
            int i19 = k1Var.f386549e;
            int i26 = CreateOrJoinChatroomUI.f132216r;
            createOrJoinChatroomUI.H6(i19);
        } else {
            int i27 = CreateOrJoinChatroomUI.f132216r;
            createOrJoinChatroomUI.H6(-1);
        }
        createOrJoinChatroomUI.G6();
        createOrJoinChatroomUI.finish();
        return 0;
    }
}
