package com.tencent.mm.plugin.game.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class f3 implements com.tencent.mm.plugin.game.model.z {

    /* renamed from: a */
    public final /* synthetic */ GameDownloadView f132945a;

    public f3(GameDownloadView gameDownloadView) {
        this.f132945a = gameDownloadView;
    }

    @Override // com.tencent.mm.plugin.game.model.z
    public void a(int i16, String str, boolean z16) {
        GameDownloadView gameDownloadView;
        com.tencent.mm.plugin.game.model.c0 c0Var;
        com.tencent.mm.plugin.game.model.b bVar;
        com.tencent.mm.plugin.game.model.c0 c0Var2;
        if (!z16 || x8.K0(str) || (c0Var = (gameDownloadView = this.f132945a).f132335g) == null || (bVar = c0Var.f131812a) == null || !bVar.field_appId.equals(str) || (c0Var2 = gameDownloadView.f132335g) == null) {
            return;
        }
        c0Var2.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        gameDownloadView.f132335g.b();
        com.tencent.mm.sdk.platformtools.x3.h(new e3(gameDownloadView));
    }
}
