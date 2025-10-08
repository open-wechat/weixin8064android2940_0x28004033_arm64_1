package com.tencent.mm.plugin.game.ui;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class t4 implements com.tencent.mm.plugin.game.model.z {

    /* renamed from: a */
    public final /* synthetic */ y4 f133311a;

    public t4(y4 y4Var) {
        this.f133311a = y4Var;
    }

    @Override // com.tencent.mm.plugin.game.model.z
    public void a(int i16, String str, boolean z16) {
        y4 y4Var;
        ConcurrentHashMap concurrentHashMap;
        w4 w4Var;
        com.tencent.mm.plugin.game.model.b bVar;
        if (!z16 || (concurrentHashMap = (y4Var = this.f133311a).f133428q) == null || str == null) {
            return;
        }
        try {
            for (com.tencent.mm.plugin.game.model.c0 c0Var : concurrentHashMap.values()) {
                if (c0Var != null && (bVar = c0Var.f131812a) != null && (bVar.field_appId.equals(str) || bVar.field_packageName.equals(str))) {
                    c0Var.a(y4Var.f133425n);
                    c0Var.b();
                }
            }
            for (int i17 = 0; i17 < y4Var.f132913e.size(); i17++) {
                com.tencent.mm.plugin.game.model.b bVar2 = (com.tencent.mm.plugin.game.model.b) y4Var.f132913e.get(i17);
                if (bVar2.f131772a2 == 0 && ((bVar2.field_appId.equals(str) || bVar2.field_packageName.equals(str)) && (w4Var = y4Var.f133431t) != null)) {
                    w4Var.a(i17);
                    return;
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameListAdapter", e16.getMessage(), null);
        }
    }
}
