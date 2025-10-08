package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class yg extends a0 {
    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if ((view != null ? view.getTag() : null) != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dhh);
        xg xgVar = new xg();
        xgVar.a(ziVar);
        ziVar.setTag(xgVar);
        return ziVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean I() {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean K(MenuItem menuItem, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean M(tw4.g4 g4Var, View view, ContextMenu.ContextMenuInfo contextMenuInfo, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return new zg(i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        kotlin.jvm.internal.o.e(g0Var, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgWxGameDynamicCard.AppMsgWxGameDynamicCardViewHolder");
        xg xgVar = (xg) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var != null ? i8Var.X1() : null);
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgWxGameDynamicCardViewHolder", "content is null", null);
            return;
        }
        rn0.h hVarX = qVarU.x(com.tencent.mm.pluginsdk.ui.tools.j0.class);
        kotlin.jvm.internal.o.f(hVarX, "piece(...)");
        com.tencent.mm.pluginsdk.ui.tools.j0 j0Var = (com.tencent.mm.pluginsdk.ui.tools.j0) hVarX;
        String str2 = j0Var.f181270c;
        ConstraintLayout constraintLayout = xgVar.f193043b;
        if (constraintLayout != null) {
            if (!(constraintLayout.getChildCount() > 0 && !kotlin.jvm.internal.o.b(constraintLayout.getTag(), str2))) {
                constraintLayout = null;
            }
            if (constraintLayout != null) {
                constraintLayout.removeAllViews();
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgWxGameDynamicCardViewHolder", "AppContentWxGameCardPiece.frameSetName is null", null);
            return;
        }
        String str3 = j0Var.f181269b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardViewHolder", "framesetname : " + str2 + ", framesetData : " + str3, null);
        if (vs4.c.a()) {
            TextView textView = xgVar.f193044c;
            if (textView != null) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str2);
                sb6.append('+');
                ConstraintLayout constraintLayout2 = xgVar.f193043b;
                sb6.append(constraintLayout2 != null ? constraintLayout2.hashCode() : 0);
                textView.setText(sb6.toString());
            }
            TextView textView2 = xgVar.f193044c;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        }
        ConstraintLayout constraintLayout3 = xgVar.f193043b;
        if (constraintLayout3 != null) {
            nm4.i iVar = (nm4.i) bv4.n0.c(nm4.i.class);
            kotlin.jvm.internal.o.d(str2);
            kotlin.jvm.internal.o.d(str3);
            nm4.r rVar = (nm4.r) iVar;
            rVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicWxGameDynamicCardServiceFeatureService", "setFrameSetView bizHandle:" + rVar.f312794m, null);
            qk0.c cVarGa = rVar.ga();
            bv4.m mVarC = bv4.n0.c(ok0.t.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ok0.t.Fb((ok0.t) mVarC, cVarGa, null, constraintLayout3, str2, str3, 0, null, 98, null);
            constraintLayout3.setTag(str2);
        }
        kotlin.jvm.internal.o.d(str2);
        if (cVar == null) {
            return;
        }
        com.tencent.mm.ui.chatting.component.o oVar = (com.tencent.mm.ui.chatting.component.o) ((hx4.d) cVar.f315255c.a(hx4.d.class));
        oVar.getClass();
        HashMap map = oVar.f187863f;
        map.put(str2, xgVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgWxGameDynamicCardComponent", "frameSetNameholdermap size:" + map.size(), null);
    }
}
