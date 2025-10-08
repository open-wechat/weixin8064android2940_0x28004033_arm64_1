package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import wq4.al2;

/* loaded from: classes2.dex */
public final class j6 implements gj2.a {

    /* renamed from: d */
    public final MMFragmentActivity f104429d;

    /* renamed from: e */
    public final ArrayList f104430e;

    /* renamed from: f */
    public final int f104431f;

    /* renamed from: g */
    public final int f104432g;

    /* renamed from: h */
    public y6 f104433h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f104434i;

    /* renamed from: m */
    public int f104435m;

    /* renamed from: n */
    public final al2 f104436n;

    /* renamed from: o */
    public String f104437o;

    /* renamed from: p */
    public String f104438p;

    /* renamed from: q */
    public LinkedList f104439q;

    /* renamed from: r */
    public final ArrayList f104440r;

    /* renamed from: s */
    public final com.tencent.mm.plugin.finder.feed.model.z9 f104441s;

    /* renamed from: t */
    public IListener f104442t;

    public j6(MMFragmentActivity context, ArrayList topicList, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(topicList, "topicList");
        this.f104429d = context;
        this.f104430e = topicList;
        this.f104431f = i16;
        this.f104432g = i17;
        this.f104436n = ((jz) d05.z.f207384a.a(context).a(jz.class)).J3();
        this.f104437o = "";
        this.f104438p = "";
        this.f104439q = new LinkedList();
        this.f104440r = new ArrayList();
        this.f104441s = new com.tencent.mm.plugin.finder.feed.model.z9();
    }

    public static final void c(j6 j6Var, int i16, int i17, LinkedList linkedList, int i18, com.tencent.mm.protobuf.g gVar) {
        androidx.recyclerview.widget.c2 adapter;
        View view;
        View view2;
        View view3;
        TextView textView;
        androidx.recyclerview.widget.c2 adapter2;
        ArrayList arrayList = j6Var.f104440r;
        int size = arrayList.size();
        View viewFindViewById = null;
        if (i16 == 0 && i17 == 0) {
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(FinderItem.Companion.a((FinderObject) it.next(), 16));
                if (!baseFinderFeedP.getFeedObject().getMediaList().isEmpty()) {
                    arrayList.add(baseFinderFeedP);
                }
                arrayList2.add(oh5.f0.f319900a);
            }
            j6Var.f104435m = i18;
            j6Var.f104434i = gVar;
            MMFragmentActivity activity = j6Var.f104429d;
            kotlin.jvm.internal.o.g(activity, "activity");
            jz jzVar = (jz) d05.z.f207384a.a(activity).e(jz.class);
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            int i19 = j6Var.f104431f == 2 ? 1 : 2;
            String str = (String) ph5.n0.X(j6Var.f104439q);
            if (str == null) {
                str = "";
            }
            String str2 = str;
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.Sa((fk2.f3) mVarC, al2VarJ3, j6Var.f104438p, 1, i19, str2, j6Var.f104437o, linkedList.size(), 0L, 0, 384, null);
        }
        y6 y6Var = j6Var.f104433h;
        if (y6Var != null) {
            Integer errCode = Integer.valueOf(i16);
            Integer errType = Integer.valueOf(i17);
            kotlin.jvm.internal.o.g(errCode, "errCode");
            kotlin.jvm.internal.o.g(errType, "errType");
            j6 j6Var2 = y6Var.f104913e;
            int size2 = j6Var2.f104440r.size();
            oh5.g gVar2 = y6Var.f104920o;
            oh5.g gVar3 = y6Var.f104919n;
            if (size2 > 0) {
                ((TextView) ((oh5.n) gVar3).getValue()).setVisibility(8);
                ((LinearLayout) ((oh5.n) gVar2).getValue()).setVisibility(8);
                y6Var.e().setVisibility(8);
                y6Var.a().setVisibility(0);
            } else {
                ((TextView) ((oh5.n) gVar3).getValue()).setVisibility(0);
                ((LinearLayout) ((oh5.n) gVar2).getValue()).setVisibility(8);
                y6Var.e().setVisibility(8);
                y6Var.a().setVisibility(8);
            }
            if (size == 0) {
                RecyclerView recyclerView = y6Var.getRecyclerView();
                if (recyclerView != null && (adapter2 = recyclerView.getAdapter()) != null) {
                    adapter2.notifyDataSetChanged();
                }
            } else {
                RecyclerView recyclerView2 = y6Var.getRecyclerView();
                if (recyclerView2 != null && (adapter = recyclerView2.getAdapter()) != null) {
                    adapter.notifyItemRangeInserted(size, size2);
                }
            }
            y6Var.a().f(true);
            y6Var.a().E(!(j6Var2.f104435m == 1));
            if (j6Var2.f104435m == 1) {
                return;
            }
            i75.c loadMoreFooter = y6Var.a().getLoadMoreFooter();
            View view4 = loadMoreFooter != null ? loadMoreFooter.getView() : null;
            if (view4 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                View view5 = view4;
                ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback", "onSearchCallback", "(Ljava/lang/Object;Ljava/lang/Object;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback", "onSearchCallback", "(Ljava/lang/Object;Ljava/lang/Object;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            i75.c loadMoreFooter2 = y6Var.a().getLoadMoreFooter();
            if (loadMoreFooter2 != null && (view3 = loadMoreFooter2.getView()) != null && (textView = (TextView) view3.findViewById(R.id.ili)) != null) {
                textView.setText(R.string.el3);
            }
            i75.c loadMoreFooter3 = y6Var.a().getLoadMoreFooter();
            TextView textView2 = (loadMoreFooter3 == null || (view2 = loadMoreFooter3.getView()) == null) ? null : (TextView) view2.findViewById(R.id.ili);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            i75.c loadMoreFooter4 = y6Var.a().getLoadMoreFooter();
            if (loadMoreFooter4 != null && (view = loadMoreFooter4.getView()) != null) {
                viewFindViewById = view.findViewById(R.id.ilg);
            }
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            View view6 = viewFindViewById;
            ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback", "onSearchCallback", "(Ljava/lang/Object;Ljava/lang/Object;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback", "onSearchCallback", "(Ljava/lang/Object;Ljava/lang/Object;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void e(int i16, long j16) {
        MMFragmentActivity activity = this.f104429d;
        kotlin.jvm.internal.o.g(activity, "activity");
        jz jzVar = (jz) d05.z.f207384a.a(activity).e(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        int i17 = this.f104431f == 2 ? 1 : 2;
        String str = (String) ph5.n0.X(this.f104439q);
        if (str == null) {
            str = "";
        }
        String str2 = str;
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3.Sa((fk2.f3) mVarC, al2VarJ3, this.f104438p, 3, i17, str2, this.f104437o, 0, j16, i16, 64, null);
    }

    public final void f(Intent intent, int i16) {
        kotlin.jvm.internal.o.g(intent, "intent");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f104440r);
        this.f104441s.b(new com.tencent.mm.plugin.finder.feed.model.s9(arrayList, this.f104434i, i16, null, null, 16, null), intent);
    }

    public final void i(String query, LinkedList tags) {
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(tags, "tags");
        this.f104435m = 0;
        this.f104434i = null;
        this.f104440r.clear();
        this.f104439q = tags;
        this.f104437o = query;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f104438p = string;
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230314e = String.valueOf(nt0.kc.c());
        y6 y6Var = this.f104433h;
        if (y6Var != null) {
            y6Var.e().setVisibility(8);
            y6Var.a().setVisibility(8);
            ((TextView) ((oh5.n) y6Var.f104919n).getValue()).setVisibility(8);
            ((LinearLayout) ((oh5.n) y6Var.f104920o).getValue()).setVisibility(0);
            i75.c loadMoreFooter = y6Var.a().getLoadMoreFooter();
            View view = loadMoreFooter != null ? loadMoreFooter.getView() : null;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                View view2 = view;
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback", "onStartSearch", "(Ljava/lang/String;Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback", "onStartSearch", "(Ljava/lang/String;Ljava/util/LinkedList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            RecyclerView recyclerView = y6Var.getRecyclerView();
            if (recyclerView != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback", "onStartSearch", "(Ljava/lang/String;Ljava/util/LinkedList;)V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/feed/ui/FinderInteractionSearchUIContract$ViewCallback", "onStartSearch", "(Ljava/lang/String;Ljava/util/LinkedList;)V", "Undefined", "scrollToPosition", "(I)V");
            }
        }
        int i16 = this.f104432g;
        MMFragmentActivity mMFragmentActivity = this.f104429d;
        if (i16 != -1) {
            ma5.g gVarJ = new g32.x1(query, this.f104438p, null, this.f104432g, this.f104436n).j();
            gVarJ.m(mMFragmentActivity);
            gVarJ.s(new h6(this));
        } else {
            ma5.g gVarJ2 = new g32.f4(query, this.f104431f, this.f104438p, this.f104439q, null, this.f104436n).j();
            gVarJ2.m(mMFragmentActivity);
            gVarJ2.s(new i6(this));
        }
    }

    @Override // gj2.a
    public void onDetach() {
        this.f104433h = null;
        IListener iListener = this.f104442t;
        if (iListener != null) {
            iListener.dead();
        }
        ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230314e = "";
    }
}
