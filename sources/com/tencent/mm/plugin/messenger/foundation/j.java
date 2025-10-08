package com.tencent.mm.plugin.messenger.foundation;

import com.tencent.mm.pluginsdk.model.a3;
import java.util.List;
import r53.i3;

/* loaded from: classes7.dex */
public final class j implements com.tencent.mm.modelbase.j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            boolean z16 = n1Var instanceof a3;
            i iVar = i.f139882a;
            if (!z16) {
                if (n1Var instanceof ox0.h0) {
                    StringBuilder sb6 = new StringBuilder("onSceneEnd MMFunc_VerifyOpenIMContact, tpUsername: ");
                    ox0.h0 h0Var = (ox0.h0) n1Var;
                    sb6.append(h0Var.f322885f);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactRelationUpdateOnSceneEnd", sb6.toString(), null);
                    iVar.b(((u1) ((i3) rg0.j1.s(i3.class))).fa().n(h0Var.f322885f, true));
                    return;
                }
                return;
            }
            StringBuilder sb7 = new StringBuilder("onSceneEnd rtVERIFYUSER, verifyUser: ");
            a3 a3Var = (a3) n1Var;
            sb7.append(a3Var.f178570f.size());
            sb7.append(", op=");
            sb7.append(a3Var.f178571g);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactRelationUpdateOnSceneEnd", sb7.toString(), null);
            if (a3Var.f178571g == 3) {
                List<String> list = a3Var.f178570f;
                kotlin.jvm.internal.o.f(list, "getVerifyUser(...)");
                for (String str2 : list) {
                    iVar.a(((u1) ((i3) rg0.j1.s(i3.class))).fa().n(str2, true));
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactRelationUpdateOnSceneEnd", "onSceneEnd rtVERIFYUSER, notify beforeAddContact: " + str2, null);
                }
            }
        }
    }
}
