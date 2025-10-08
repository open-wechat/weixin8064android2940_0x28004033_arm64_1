package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import wq4.al2;
import wq4.ss0;
import wq4.ws0;

/* loaded from: classes.dex */
public final class rz extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c00 f127710e;

    public rz(c00 c00Var) {
        this.f127710e = c00Var;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e2p;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String headUrl;
        int i18;
        int i19;
        int i26;
        int i27;
        String nickname;
        sf2.j0 item = (sf2.j0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        c00 c00Var = this.f127710e;
        Activity context = c00Var.getContext();
        Object[] objArr = new Object[1];
        ws0 ws0Var = item.f355421d;
        ss0 ss0Var = (ss0) ws0Var.getCustom(0);
        objArr[0] = ss0Var != null ? ss0Var.getString(1) : null;
        holder.q(R.id.sm6, context.getString(R.string.lre, objArr));
        holder.q(R.id.f40476sm5, c00Var.getContext().getString(R.string.nrz, Integer.valueOf(ws0Var.getInteger(3)), Integer.valueOf(ws0Var.getInteger(4))));
        ImageView imageView = (ImageView) holder.n(R.id.slv);
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (imageView != null) {
            p1Var.e().c(new oe2.z3(ws0Var.getString(2), com.tencent.mm.plugin.finder.storage.f40.f119622f), imageView, p1Var.h(oe2.o1.f319035q));
        }
        fj0.d dVarA = p1Var.a();
        FinderContact finderContact = (FinderContact) ws0Var.getCustom(6);
        String str = "";
        if (finderContact == null || (headUrl = finderContact.getHeadUrl()) == null) {
            headUrl = "";
        }
        oe2.w wVar = new oe2.w(headUrl, null, 2, null);
        View viewN = holder.n(R.id.f40474sm3);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        dVarA.c(wVar, (ImageView) viewN, p1Var.h(oe2.o1.f319029h));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity context2 = c00Var.getContext();
        FinderContact finderContact2 = (FinderContact) ws0Var.getCustom(6);
        if (finderContact2 != null && (nickname = finderContact2.getNickname()) != null) {
            str = nickname;
        }
        ((w90.e) xVar).getClass();
        holder.q(R.id.f40475sm4, com.tencent.mm.pluginsdk.ui.span.a0.i(context2, str));
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        View viewN2 = holder.n(R.id.f40472sm1);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        ImageView imageView2 = (ImageView) viewN2;
        FinderContact finderContact3 = (FinderContact) ws0Var.getCustom(6);
        pp2.la.a(g1Var, imageView2, finderContact3 != null ? finderContact3.getAuthInfo() : null, 0, 4, null);
        ArrayList arrayList = c00Var.f125917g;
        boolean z17 = i16 != 0 && (i16 == 4 || i16 == arrayList.size() - 1);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Context context3 = holder.f20431e;
            if (i16 == 0) {
                if (arrayList.size() == 1) {
                    com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
                    System.nanoTime();
                    boolean z18 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    int i28 = pgVarA.f196354a;
                    if (!z18 && i28 > (i27 = pgVarA.f196355b)) {
                        i28 = i27;
                    }
                    layoutParams.width = i28 - context3.getResources().getDimensionPixelSize(R.dimen.f36490c9);
                } else {
                    com.tencent.mm.ui.pg pgVarA2 = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
                    System.nanoTime();
                    boolean z19 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    int i29 = pgVarA2.f196354a;
                    if (!z19 && i29 > (i26 = pgVarA2.f196355b)) {
                        i29 = i26;
                    }
                    layoutParams.width = i29 - context3.getResources().getDimensionPixelSize(R.dimen.f36527d8);
                }
                holder.itemView.setPadding(context3.getResources().getDimensionPixelSize(R.dimen.f36490c9), holder.itemView.getPaddingTop(), holder.itemView.getPaddingRight(), holder.itemView.getPaddingBottom());
            } else if (z17) {
                holder.itemView.setPadding(context3.getResources().getDimensionPixelSize(R.dimen.f36464bn), holder.itemView.getPaddingTop(), holder.itemView.getPaddingRight(), holder.itemView.getPaddingBottom());
                com.tencent.mm.ui.pg pgVarA3 = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
                System.nanoTime();
                boolean z26 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                int i36 = pgVarA3.f196354a;
                if (!z26 && i36 > (i19 = pgVarA3.f196355b)) {
                    i36 = i19;
                }
                layoutParams.width = i36 - context3.getResources().getDimensionPixelSize(R.dimen.f36464bn);
            } else {
                holder.itemView.setPadding(context3.getResources().getDimensionPixelSize(R.dimen.f36464bn), holder.itemView.getPaddingTop(), holder.itemView.getPaddingRight(), holder.itemView.getPaddingBottom());
                com.tencent.mm.ui.pg pgVarA4 = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
                System.nanoTime();
                boolean z27 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
                String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                int i37 = pgVarA4.f196354a;
                if (!z27 && i37 > (i18 = pgVarA4.f196355b)) {
                    i37 = i18;
                }
                layoutParams.width = i37 - context3.getResources().getDimensionPixelSize(R.dimen.f36530db);
            }
        }
        if (z17) {
            View viewN3 = holder.n(R.id.slo);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewN4 = holder.n(R.id.slo);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (i16 == 4 && arrayList.size() > 5) {
            View viewN5 = holder.n(R.id.sly);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewN5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            holder.p(R.id.slz, R.string.f8u);
        } else if (i16 == arrayList.size() - 1) {
            View viewN6 = holder.n(R.id.sly);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN6, arrayList5.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            holder.p(R.id.slz, R.string.nry);
        }
        AppCompatActivity context4 = c00Var.getActivity();
        kotlin.jvm.internal.o.g(context4, "context");
        jz jzVar = context4 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context4).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[1] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        ss0 ss0Var2 = (ss0) ws0Var.getCustom(0);
        lVarArr[2] = new oh5.l("collection_id", ah0.v.t(ss0Var2 != null ? ss0Var2.getLong(0) : 0L));
        lVarArr[3] = new oh5.l("collection_location_id", Integer.valueOf(i16));
        Map mapJ = ph5.c1.j(lVarArr);
        holder.itemView.setOnClickListener(new pz(c00Var, item, mapJ));
        holder.itemView.setOnLongClickListener(new qz(c00Var, holder, item, mapJ));
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(holder.itemView, "continue_watch_collection_card");
        aVar.ae(holder.itemView, 32, 25496);
        aVar.Xd(holder.itemView, mapJ);
    }
}
