package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.feed.FinderTopicTimelineUIContract$TopicLoader;
import com.tencent.mm.plugin.finder.feed.g10;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.feed.n10;
import com.tencent.mm.plugin.finder.feed.ui.FinderTopicTimelineUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.ui.FinderShareFeedRelUI;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import sf2.j5;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class w0 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f115581d;

    public w0(t1 t1Var) {
        this.f115581d = t1Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        String str;
        long j16;
        int i17;
        Object next;
        Object next2;
        int i18;
        Object next3;
        Object next4;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        a2 a2Var = (a2) holder.f20435i;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListDrawerPresenter", "onItemClick: position:" + i16 + ", item:" + a2Var.getItemId() + ", scene:" + this.f115581d.f115545v, null);
        boolean z16 = !this.f115581d.j() && (this.f115581d.f115524a instanceof FinderShareFeedRelUI);
        if (this.f115581d.j()) {
            Context context = this.f115581d.f115524a;
            if (context instanceof FinderShareFeedRelUI) {
                RecyclerView recyclerView = ((FinderShareFeedRelUI) context).g7().getRecyclerView();
                t1 t1Var = this.f115581d;
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
                if (finderLinearLayoutManager == null) {
                    return;
                }
                Iterator it = ((FinderShareFeedRelUI) t1Var.f115524a).u7().getDataList().iterator();
                int i19 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i19 = -1;
                        break;
                    } else if (((j5) it.next()).getItemId() == a2Var.getItemId()) {
                        break;
                    } else {
                        i19++;
                    }
                }
                if (i19 == -1) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                arrayList.add(Integer.valueOf(i19));
                Collections.reverse(arrayList);
                FinderLinearLayoutManager finderLinearLayoutManager2 = finderLinearLayoutManager;
                ie0.a.d(finderLinearLayoutManager2, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerPresenter$getAdapter$2", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                finderLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
                ie0.a.f(finderLinearLayoutManager2, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerPresenter$getAdapter$2", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                recyclerView.post(new u0(t1Var, recyclerView, finderLinearLayoutManager));
                Iterator it5 = t1Var.f115525b.f115399a.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it5.next();
                    j5 j5Var = (j5) next3;
                    a2 a2Var2 = j5Var instanceof a2 ? (a2) j5Var : null;
                    if (a2Var2 != null && a2Var2.f115352d) {
                        break;
                    }
                }
                j5 j5Var2 = (j5) next3;
                if (j5Var2 != null) {
                    a2 a2Var3 = j5Var2 instanceof a2 ? (a2) j5Var2 : null;
                    if (a2Var3 != null) {
                        a2Var3.f115352d = false;
                    }
                }
                Iterator it6 = t1Var.f115525b.f115399a.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        next4 = it6.next();
                        if (((j5) next4).getItemId() == a2Var.getItemId()) {
                            break;
                        }
                    } else {
                        next4 = null;
                        break;
                    }
                }
                j5 j5Var3 = (j5) next4;
                if (j5Var3 != null) {
                    boolean z17 = j5Var3 instanceof a2;
                    if (z17) {
                    }
                    a2 a2Var4 = z17 ? (a2) j5Var3 : null;
                    if (a2Var4 != null) {
                        a2Var4.f115352d = true;
                    }
                }
                adapter.notifyDataSetChanged();
                FinderPlayListDrawer finderPlayListDrawer = t1Var.f115527d;
                if (finderPlayListDrawer != null) {
                    finderPlayListDrawer.u();
                    return;
                } else {
                    kotlin.jvm.internal.o.o("drawer");
                    throw null;
                }
            }
        }
        if (!(this.f115581d.f115524a instanceof FinderTopicTimelineUI)) {
            Intent intent = new Intent();
            intent.putExtra("key_topic_type", 16);
            ss0 ss0Var = this.f115581d.h().f115392d;
            if (ss0Var != null) {
                if (ss0Var.getInteger(21) != 0) {
                    intent.putExtra("key_topic_type", ss0Var.getInteger(21));
                }
                intent.putExtra("key_topic_type", ss0Var.getInteger(21));
                com.tencent.mm.protobuf.g byteString = ss0Var.getByteString(22);
                intent.putExtra("KEY_HOT_TOPIC_BUFFER", byteString != null ? byteString.f181696a : null);
            }
            ss0 ss0Var2 = this.f115581d.h().f115392d;
            str = "";
            if (ss0Var2 != null) {
                String string = ss0Var2.getString(1);
                str = string != null ? string : "";
                j16 = ss0Var2.getLong(0);
            } else {
                j16 = 0;
            }
            intent.putExtra("key_topic_title", str);
            intent.putExtra("KEY_TOPIC_ID", j16);
            ss0 ss0Var3 = this.f115581d.h().f115392d;
            intent.putExtra("key_topic_type", ss0Var3 != null ? Integer.valueOf(ss0Var3.getInteger(21)) : 0L);
            intent.putExtra("key_ref_object_id", this.f115581d.h().f115389a);
            intent.putExtra("KEY_CLICK_FEED_ID", a2Var.getItemId());
            intent.putExtra("KEY_CLICK_FEED_POSITION", i16);
            intent.putExtra("KEY_PASSIVE_ENTER", z16);
            ss0 ss0Var4 = this.f115581d.h().f115392d;
            intent.putExtra("KEY_COLLECTION_INFO", ss0Var4 != null ? ss0Var4.toByteArray() : null);
            intent.putExtra("KEY_UP_CONTINUE_FLAG", this.f115581d.f115542s);
            intent.putExtra("KEY_DOWN_CONTINUE_FLAG", this.f115581d.f115543t);
            intent.putExtra("KEY_FEED_ID", this.f115581d.h().f115389a);
            intent.putExtra("KEY_OBJECT_NONCE_ID", this.f115581d.h().f115390b);
            intent.putExtra("KEY_OBJECT_NONCE_ID", this.f115581d.h().f115390b);
            intent.putExtra("key_member_preview_mode", this.f115581d.h().f115395g);
            intent.putExtra("key_reuqest_scene", ((Number) ((oh5.n) this.f115581d.f115533j).getValue()).intValue());
            intent.putExtra("tab_type", ((Number) ((oh5.n) this.f115581d.f115534k).getValue()).intValue());
            intent.putExtra("key_from_user_name", (String) ((oh5.n) this.f115581d.f115535l).getValue());
            intent.putExtra("key_to_user_name", (String) ((oh5.n) this.f115581d.f115536m).getValue());
            intent.putExtra("key_session_id", (String) ((oh5.n) this.f115581d.f115537n).getValue());
            t1 t1Var2 = this.f115581d;
            f2 f2Var = t1Var2.f115525b;
            n10 n10Var = new n10(null, t1Var2.f115540q);
            com.tencent.mm.protobuf.g gVar = this.f115581d.f115540q;
            f2Var.getClass();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = f2Var.f115399a;
            ArrayList arrayList4 = new ArrayList();
            Iterator it7 = arrayList3.iterator();
            while (it7.hasNext()) {
                Object next5 = it7.next();
                if (next5 instanceof a2) {
                    arrayList4.add(next5);
                }
            }
            List<a2> listQ0 = ph5.n0.Q0(arrayList4);
            ArrayList arrayList5 = new ArrayList(ph5.d0.q(listQ0, 10));
            for (a2 a2Var5 : listQ0) {
                a2Var5.getFeedObject().setCommentScene(0);
                arrayList5.add(dl2.t.f214868a.p(a2Var5.getFeedObject()));
            }
            arrayList2.addAll(arrayList5);
            f2Var.f115400b.b(new s9(arrayList2, gVar, i16, n10Var, null, 16, null), intent);
            fz.e(jz.f126821y1, this.f115581d.f115524a, intent, 0L, null, 0, 0, false, 0, 252, null);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).kh(this.f115581d.f115524a, intent);
            FinderPlayListDrawer finderPlayListDrawer2 = this.f115581d.f115527d;
            if (finderPlayListDrawer2 != null) {
                finderPlayListDrawer2.u();
                return;
            } else {
                kotlin.jvm.internal.o.o("drawer");
                throw null;
            }
        }
        if (a2Var.getFeedObject().getMediaType() == 15) {
            return;
        }
        g10 g10Var = ((FinderTopicTimelineUI) this.f115581d.f115524a).B;
        if (g10Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView recyclerView2 = g10Var.getRecyclerView();
        t1 t1Var3 = this.f115581d;
        RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager3 = layoutManager2 instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager2 : null;
        if (finderLinearLayoutManager3 == null) {
            return;
        }
        FinderTopicTimelineUIContract$TopicLoader finderTopicTimelineUIContract$TopicLoader = ((FinderTopicTimelineUI) t1Var3.f115524a).C;
        if (finderTopicTimelineUIContract$TopicLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        ArrayList dataList = finderTopicTimelineUIContract$TopicLoader.getDataList();
        Iterator it8 = dataList.iterator();
        int i26 = 0;
        while (true) {
            if (!it8.hasNext()) {
                i17 = -1;
                break;
            }
            if (((j5) it8.next()).getItemId() == a2Var.getItemId()) {
                i17 = i26;
                break;
            }
            i26++;
        }
        if (i17 == -1) {
            dataList.clear();
            f2 f2Var2 = t1Var3.f115525b;
            boolean z18 = t1Var3.h().f115395g;
            f2Var2.getClass();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = f2Var2.f115399a;
            ArrayList arrayList9 = new ArrayList();
            Iterator it9 = arrayList8.iterator();
            while (it9.hasNext()) {
                Object next6 = it9.next();
                if (next6 instanceof a2) {
                    arrayList9.add(next6);
                }
            }
            for (a2 a2Var6 : ph5.n0.Q0(arrayList9)) {
                if (a2Var6.getFeedObject().getMediaType() != 15) {
                    a2Var6.getFeedObject().setCommentScene(0);
                    dl2.s sVar = dl2.t.f214868a;
                    sVar.p(a2Var6.getFeedObject());
                    BaseFinderFeed baseFinderFeedP = sVar.p(a2Var6.getFeedObject());
                    baseFinderFeedP.Y0(z18);
                    arrayList7.add(baseFinderFeedP);
                }
            }
            arrayList6.addAll(arrayList7);
            dataList.addAll(arrayList6);
            androidx.recyclerview.widget.c2 adapter2 = recyclerView2.getAdapter();
            WxRecyclerAdapter wxRecyclerAdapter = adapter2 instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter2 : null;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
            Iterator it10 = dataList.iterator();
            int i27 = 0;
            while (true) {
                if (!it10.hasNext()) {
                    i18 = -1;
                    break;
                }
                if (((j5) it10.next()).getItemId() == a2Var.getItemId()) {
                    i18 = i27;
                    break;
                }
                i27++;
            }
            FinderTopicTimelineUIContract$TopicLoader finderTopicTimelineUIContract$TopicLoader2 = ((FinderTopicTimelineUI) t1Var3.f115524a).C;
            if (finderTopicTimelineUIContract$TopicLoader2 == null) {
                kotlin.jvm.internal.o.o("feedLoader");
                throw null;
            }
            di5.a aVar = finderTopicTimelineUIContract$TopicLoader2.f100354f;
            if (aVar != null) {
                aVar.invoke();
            }
            i17 = i18;
        }
        ArrayList arrayList10 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList10.add(0);
        arrayList10.add(Integer.valueOf(i17));
        Collections.reverse(arrayList10);
        FinderLinearLayoutManager finderLinearLayoutManager4 = finderLinearLayoutManager3;
        ie0.a.d(finderLinearLayoutManager4, arrayList10.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerPresenter$getAdapter$2", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        finderLinearLayoutManager3.P(((Integer) arrayList10.get(0)).intValue(), ((Integer) arrayList10.get(1)).intValue());
        ie0.a.f(finderLinearLayoutManager4, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerPresenter$getAdapter$2", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        recyclerView2.post(new v0(t1Var3, recyclerView2, finderLinearLayoutManager3));
        Iterator it11 = t1Var3.f115525b.f115399a.iterator();
        while (true) {
            if (!it11.hasNext()) {
                next = null;
                break;
            }
            next = it11.next();
            j5 j5Var4 = (j5) next;
            a2 a2Var7 = j5Var4 instanceof a2 ? (a2) j5Var4 : null;
            if (a2Var7 != null && a2Var7.f115352d) {
                break;
            }
        }
        j5 j5Var5 = (j5) next;
        if (j5Var5 != null) {
            a2 a2Var8 = j5Var5 instanceof a2 ? (a2) j5Var5 : null;
            if (a2Var8 != null) {
                a2Var8.f115352d = false;
            }
        }
        Iterator it12 = t1Var3.f115525b.f115399a.iterator();
        while (true) {
            if (it12.hasNext()) {
                next2 = it12.next();
                if (((j5) next2).getItemId() == a2Var.getItemId()) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        j5 j5Var6 = (j5) next2;
        if (j5Var6 != null) {
            boolean z19 = j5Var6 instanceof a2;
            if (z19) {
            }
            a2 a2Var9 = z19 ? (a2) j5Var6 : null;
            if (a2Var9 != null) {
                a2Var9.f115352d = true;
            }
        }
        adapter.notifyDataSetChanged();
        FinderPlayListDrawer finderPlayListDrawer3 = t1Var3.f115527d;
        if (finderPlayListDrawer3 == null) {
            kotlin.jvm.internal.o.o("drawer");
            throw null;
        }
        finderPlayListDrawer3.u();
    }
}
