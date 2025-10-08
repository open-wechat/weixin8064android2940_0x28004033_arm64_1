package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import java.io.IOException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/f0;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class f0 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        int i16;
        com.tencent.mm.plugin.luckymoney.model.r2 r2Var = (com.tencent.mm.plugin.luckymoney.model.r2) ((i13.f) bv4.n0.c(i13.f.class));
        r2Var.getClass();
        com.tencent.mm.protobuf.g gVarB = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[triggerDoGetDefaultRedPacketSkinCgi]", null);
        com.tencent.mm.plugin.luckymoney.model.g0 g0VarC = com.tencent.mm.plugin.luckymoney.model.m.f136780e.c();
        if (g0VarC != null) {
            com.tencent.mm.plugin.luckymoney.model.l0 l0Var = g0VarC.f136651d;
            if (l0Var == null || (i16 = l0Var.f136770s) <= 0 || i16 <= com.tencent.mm.plugin.luckymoney.model.z4.h() / 1000) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[triggerDoGetDefaultRedPacketSkinCgi] local cache expired", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyEnvelopeLogic", "[triggerDoGetDefaultRedPacketSkinCgi] has local cache", null);
                try {
                    gVarB = com.tencent.mm.protobuf.g.b(g0VarC.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyEnvelopeLogic", "[triggerDoGetDefaultRedPacketSkinCgi] get cache failed :%s", e16.getMessage());
                }
            }
        }
        new com.tencent.mm.plugin.luckymoney.model.e(gVarB, 1).j().s(new com.tencent.mm.plugin.luckymoney.model.b2(r2Var));
        return IPCVoid.f64407d;
    }
}
