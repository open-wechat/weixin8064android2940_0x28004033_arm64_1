package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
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
public final class g8 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f126433e;

    public g8(l8 l8Var) {
        this.f126433e = l8Var;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e2p;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String headUrl;
        String nickname;
        sf2.j0 item = (sf2.j0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        l8 l8Var = this.f126433e;
        Activity context = l8Var.getContext();
        Object[] objArr = new Object[1];
        ws0 ws0Var = item.f355421d;
        ss0 ss0Var = (ss0) ws0Var.getCustom(0);
        objArr[0] = ss0Var != null ? ss0Var.getString(1) : null;
        holder.q(R.id.sm6, context.getString(R.string.lre, objArr));
        holder.q(R.id.f40476sm5, holder.f20431e.getString(R.string.nrz, Integer.valueOf(ws0Var.getInteger(3)), Integer.valueOf(ws0Var.getInteger(4))));
        ImageView imageView = (ImageView) holder.n(R.id.slv);
        oe2.p1 p1Var = oe2.p1.f319052a;
        if (imageView != null) {
            p1Var.e().c(new oe2.z3(ws0Var.getString(2), com.tencent.mm.plugin.finder.storage.f40.f119622f), imageView, p1Var.h(oe2.o1.f319035q));
        }
        if (i16 == 0) {
            View viewN = holder.n(R.id.o1u);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/viewmodel/component/FinderContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewN2 = holder.n(R.id.o1u);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderContinueWatchUIC$ContinueWatchConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderContinueWatchData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        fj0.d dVarA = p1Var.a();
        FinderContact finderContact = (FinderContact) ws0Var.getCustom(6);
        String str = "";
        if (finderContact == null || (headUrl = finderContact.getHeadUrl()) == null) {
            headUrl = "";
        }
        oe2.w wVar = new oe2.w(headUrl, null, 2, null);
        View viewN3 = holder.n(R.id.f40474sm3);
        kotlin.jvm.internal.o.f(viewN3, "getView(...)");
        dVarA.c(wVar, (ImageView) viewN3, p1Var.h(oe2.o1.f319029h));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity context2 = l8Var.getContext();
        FinderContact finderContact2 = (FinderContact) ws0Var.getCustom(6);
        if (finderContact2 != null && (nickname = finderContact2.getNickname()) != null) {
            str = nickname;
        }
        ((w90.e) xVar).getClass();
        holder.q(R.id.f40475sm4, com.tencent.mm.pluginsdk.ui.span.a0.i(context2, str));
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        View viewN4 = holder.n(R.id.f40472sm1);
        kotlin.jvm.internal.o.f(viewN4, "getView(...)");
        ImageView imageView2 = (ImageView) viewN4;
        FinderContact finderContact3 = (FinderContact) ws0Var.getCustom(6);
        pp2.la.a(g1Var, imageView2, finderContact3 != null ? finderContact3.getAuthInfo() : null, 0, 4, null);
        AppCompatActivity context3 = l8Var.getActivity();
        kotlin.jvm.internal.o.g(context3, "context");
        jz jzVar = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context3).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        oh5.l[] lVarArr = new oh5.l[4];
        lVarArr[0] = new oh5.l("finder_context_id", al2VarJ3 != null ? al2VarJ3.getString(1) : null);
        lVarArr[1] = new oh5.l("comment_scene", al2VarJ3 != null ? Integer.valueOf(al2VarJ3.getInteger(5)) : null);
        ss0 ss0Var2 = (ss0) ws0Var.getCustom(0);
        lVarArr[2] = new oh5.l("collection_id", ah0.v.t(ss0Var2 != null ? ss0Var2.getLong(0) : 0L));
        lVarArr[3] = new oh5.l("collection_location_id", Integer.valueOf(i16));
        Map mapJ = ph5.c1.j(lVarArr);
        holder.itemView.setOnClickListener(new b8(holder, item, mapJ));
        holder.itemView.setOnLongClickListener(new f8(mapJ, l8Var, holder, item));
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(holder.itemView, "continue_watch_collection_card");
        aVar.ae(holder.itemView, 32, 25496);
        aVar.Xd(holder.itemView, mapJ);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        View viewN = holder.n(R.id.slu);
        if (viewN != null) {
            viewN.setBackgroundColor(holder.f20431e.getColor(R.color.f35332c));
            ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.rightMargin = 0;
            }
        }
    }
}
