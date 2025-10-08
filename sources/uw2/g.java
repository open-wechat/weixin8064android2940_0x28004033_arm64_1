package uw2;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.bb;
import com.tencent.mm.ui.chatting.viewitems.va;
import r53.i3;
import rg0.j1;
import rn0.q;
import sn0.g0;
import wq4.gy2;

/* loaded from: classes7.dex */
public class g implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vw2.f f376457d;

    public g(h hVar, vw2.f fVar) {
        this.f376457d = fVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        gy2 gy2Var;
        if (i16 != 0 || i17 != 0 || (gy2Var = (gy2) oVar.f66621b.f66604a) == null) {
            return 0;
        }
        String str2 = gy2Var.f400375d;
        va vaVar = (va) this.f376457d;
        vaVar.getClass();
        if (x8.K0(str2)) {
            m2.e("MicroMsg.ChattingItemAppMsgGameShare", "readtext callback read is nullornil", null);
            return 0;
        }
        i8 i8Var = vaVar.f192858a;
        i8 i8VarCh = g0.ch(i8Var.V0(), i8Var.getMsgId());
        q qVarU = q.u(i8Var.X1());
        if (qVarU == null) {
            m2.e("MicroMsg.ChattingItemAppMsgGameShare", "null == content", null);
            return 0;
        }
        com.tencent.mm.pluginsdk.ui.tools.g0 g0Var = (com.tencent.mm.pluginsdk.ui.tools.g0) qVarU.x(com.tencent.mm.pluginsdk.ui.tools.g0.class);
        g0Var.f181189j = str2;
        StringBuilder sb6 = new StringBuilder();
        qVarU.f(g0Var);
        g0Var.c(sb6, qVarU, null, null, 0, 0);
        bb.a(sb6, i8VarCh);
        ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8Var.getMsgId(), i8VarCh, true);
        return 0;
    }
}
