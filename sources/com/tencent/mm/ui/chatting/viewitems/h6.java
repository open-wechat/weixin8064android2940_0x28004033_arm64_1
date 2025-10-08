package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class h6 extends a0 {

    /* renamed from: s, reason: collision with root package name */
    public nx4.c f191357s;

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public View B(LayoutInflater layoutInflater, View view) {
        if ((view != null ? view.getTag() : null) != null) {
            return view;
        }
        View ziVar = new zi(layoutInflater, R.layout.dz_);
        g6 g6Var = new g6();
        g6Var.a(ziVar);
        ziVar.setTag(g6Var);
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
        Object tag = view != null ? view.getTag() : null;
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ItemDataTag");
        int iC = ((gt) tag).c();
        if (i8Var == null || g4Var == null) {
            return false;
        }
        nx4.c cVar = this.f191357s;
        kotlin.jvm.internal.o.d(cVar);
        g4Var.c(iC, 100, 0, cVar.q().getString(R.string.b3p), R.raw.icons_filled_delete);
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public boolean N(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        return false;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public com.tencent.mm.storage.d8 g(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) {
        return new i6(i8Var);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.a0
    public void j(g0 g0Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, String str) {
        String str2;
        hx4.c cVar2;
        this.f191357s = cVar;
        kotlin.jvm.internal.o.e(g0Var, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgEcsKFDynamicCard.AppMsgEcsKFDynamicCardViewHolder");
        g6 g6Var = (g6) g0Var;
        rn0.q qVarU = rn0.q.u(i8Var != null ? i8Var.X1() : null);
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgEcsKFDynamicCardViewHolder", "content is null", null);
            return;
        }
        com.tencent.mm.pluginsdk.ui.tools.f0 f0Var = (com.tencent.mm.pluginsdk.ui.tools.f0) qVarU.x(com.tencent.mm.pluginsdk.ui.tools.f0.class);
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgEcsKFDynamicCardViewHolder", "AppContentEcsKFCardPiece is null", null);
            return;
        }
        String str3 = f0Var.f181161c;
        String str4 = f0Var.f181160b;
        ConstraintLayout constraintLayout = g6Var.f191071b;
        if (constraintLayout != null) {
            if (!(constraintLayout.getChildCount() > 0 && !kotlin.jvm.internal.o.b(constraintLayout.getTag(), str3))) {
                constraintLayout = null;
            }
            if (constraintLayout != null) {
                constraintLayout.removeAllViews();
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgEcsKFDynamicCardViewHolder", "AppContentEcsKFCardPiece.frameSetName is null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardViewHolder", "framesetname : " + str3 + ", framesetData : " + str4, null);
        if (((gt1.s) ((gt1.k) bv4.n0.c(gt1.k.class))).aa(Integer.valueOf(f0Var.f181162d))) {
            if (f0Var.f181163e) {
                View view = g6Var.f191072c;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgEcsKFDynamicCard$AppMsgEcsKFDynamicCardViewHolder", "parseMsgInfo", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgEcsKFDynamicCard$AppMsgEcsKFDynamicCardViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgEcsKFDynamicCard$AppMsgEcsKFDynamicCardViewHolder", "parseMsgInfo", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgEcsKFDynamicCard$AppMsgEcsKFDynamicCardViewHolder;Lcom/tencent/mm/ui/chatting/context/ChattingContext;Lcom/tencent/mm/storage/MsgInfo;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                ConstraintLayout constraintLayout2 = g6Var.f191071b;
                if (constraintLayout2 != null) {
                    constraintLayout2.setMaxWidth((int) constraintLayout2.getResources().getDimension(R.dimen.f37037rt));
                    constraintLayout2.setPadding((int) constraintLayout2.getResources().getDimension(R.dimen.afe), 0, 0, 0);
                    int dimension = (int) constraintLayout2.getResources().getDimension(R.dimen.f36688hq);
                    SnsMethodCalculate.markStartTimeMs("setLayout_marginTop", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
                    ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.topMargin = dimension;
                    }
                    SnsMethodCalculate.markEndTimeMs("setLayout_marginTop", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
                    int dimension2 = (int) constraintLayout2.getResources().getDimension(R.dimen.f36688hq);
                    SnsMethodCalculate.markStartTimeMs("setLayout_marginBottom", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
                    ViewGroup.LayoutParams layoutParams2 = constraintLayout2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.bottomMargin = dimension2;
                    }
                    SnsMethodCalculate.markEndTimeMs("setLayout_marginBottom", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
                }
            } else {
                ConstraintLayout constraintLayout3 = g6Var.f191071b;
                if (constraintLayout3 != null) {
                    int dimension3 = (int) com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.f36688hq);
                    SnsMethodCalculate.markStartTimeMs("setLayout_marginLeft", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
                    ViewGroup.LayoutParams layoutParams3 = constraintLayout3.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                    if (marginLayoutParams3 != null) {
                        marginLayoutParams3.leftMargin = dimension3;
                    }
                    SnsMethodCalculate.markEndTimeMs("setLayout_marginLeft", "com.tencent.mm.plugin.sns.ad.dsl.DSLLayoutAttributeKt");
                }
            }
            ConstraintLayout constraintLayout4 = g6Var.f191071b;
            if (constraintLayout4 != null) {
                gt1.k kVar = (gt1.k) bv4.n0.c(gt1.k.class);
                kotlin.jvm.internal.o.d(str3);
                kotlin.jvm.internal.o.d(str4);
                gt1.s sVar = (gt1.s) kVar;
                sVar.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MagicEcsKFDynamicCardService", "setFrameSetView bizHandle:" + sVar.f255738h, null);
                qk0.c cVarFa = sVar.fa();
                bv4.m mVarC = bv4.n0.c(ok0.t.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                str2 = str3;
                ok0.t.Fb((ok0.t) mVarC, cVarFa, null, constraintLayout4, str3, str4, 0, new gt1.r(str3, sVar), 34, null);
                constraintLayout4.setTag(str2);
            } else {
                str2 = str3;
            }
            kotlin.jvm.internal.o.d(str2);
            if (cVar != null && (cVar2 = (hx4.c) cVar.f315255c.a(hx4.c.class)) != null) {
                HashMap map = ((com.tencent.mm.ui.chatting.component.j) cVar2).f187557e;
                map.put(str2, g6Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "frameSetNameholdermap size:" + map.size(), null);
            }
            gt1.k kVar2 = (gt1.k) bv4.n0.c(gt1.k.class);
            f6 f6Var = new f6(cVar, i8Var, str);
            gt1.s sVar2 = (gt1.s) kVar2;
            sVar2.getClass();
            sVar2.f255740m = new WeakReference(f6Var);
        }
    }
}
