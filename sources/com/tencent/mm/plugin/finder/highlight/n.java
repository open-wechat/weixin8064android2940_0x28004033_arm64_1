package com.tencent.mm.plugin.finder.highlight;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import fk2.f3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import lq1.v;
import ph5.c1;
import wq4.al2;
import wq4.v51;
import y42.l0;

/* loaded from: classes9.dex */
public final class n {

    /* renamed from: a */
    public final Context f105614a;

    /* renamed from: b */
    public k f105615b;

    /* renamed from: c */
    public final ArrayList f105616c;

    /* renamed from: d */
    public j f105617d;

    /* renamed from: e */
    public WxRecyclerAdapter f105618e;

    /* renamed from: f */
    public d f105619f;

    /* renamed from: g */
    public l0 f105620g;

    /* renamed from: h */
    public int f105621h;

    public n(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f105614a = context;
        this.f105616c = new ArrayList();
        this.f105621h = -1;
    }

    public final void a(v51 v51Var, String str) {
        BaseFinderFeed baseFinderFeed;
        l0 l0Var = this.f105620g;
        if (l0Var == null || (baseFinderFeed = l0Var.f429616f) == null) {
            return;
        }
        Context context = this.f105614a;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        if (al2VarJ3 != null) {
            String strMd = ((f3) n0.c(f3.class)).Md(baseFinderFeed.getItemId(), al2VarJ3.getInteger(5));
            Iterator it = this.f105616c.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                } else if (kotlin.jvm.internal.o.b(((d) it.next()).f105592d, v51Var)) {
                    break;
                } else {
                    i16++;
                }
            }
            ((kq1.a) ((v) n0.c(v.class))).gc("watch_point_anchor", str, c1.j(new oh5.l("finder_tab_context_id", al2VarJ3.getString(2)), new oh5.l("finder_context_id", al2VarJ3.getString(1)), new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5))), new oh5.l("session_buffer", strMd), new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId())), new oh5.l("extra_info", al2VarJ3.getString(11)), new oh5.l("anchor_id", String.valueOf(i16)), new oh5.l("anchor_index", String.valueOf(i16)), new oh5.l("anchor_time", String.valueOf(v51Var.getInteger(0))), new oh5.l("anchor_content", v51Var.getString(2))), 1, false);
        }
    }

    public final void b(d dVar) {
        if (dVar == null) {
            if (this.f105621h != 0) {
                j jVar = this.f105617d;
                if (jVar == null) {
                    kotlin.jvm.internal.o.o("viewCallBack");
                    throw null;
                }
                RecyclerView recyclerView = jVar.g().getRecyclerView();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightDrawerPresenter", "scrollToHighlightPosition", "(Lcom/tencent/mm/plugin/finder/highlight/FinderLiveHighlight;)V", "Undefined", "scrollToPosition", "(I)V");
                recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightDrawerPresenter", "scrollToHighlightPosition", "(Lcom/tencent/mm/plugin/finder/highlight/FinderLiveHighlight;)V", "Undefined", "scrollToPosition", "(I)V");
                this.f105621h = 0;
                return;
            }
            return;
        }
        Iterator it = this.f105616c.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((d) it.next()).f105592d.getInteger(0) == dVar.f105592d.getInteger(0)) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        if (i16 == -1 || i16 == this.f105621h) {
            return;
        }
        j jVar2 = this.f105617d;
        if (jVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallBack");
            throw null;
        }
        RecyclerView recyclerView2 = jVar2.g().getRecyclerView();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(recyclerView2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightDrawerPresenter", "scrollToHighlightPosition", "(Lcom/tencent/mm/plugin/finder/highlight/FinderLiveHighlight;)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView2.Z0(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(recyclerView2, "com/tencent/mm/plugin/finder/highlight/FinderLiveHighlightDrawerPresenter", "scrollToHighlightPosition", "(Lcom/tencent/mm/plugin/finder/highlight/FinderLiveHighlight;)V", "Undefined", "scrollToPosition", "(I)V");
        this.f105621h = i16;
    }
}
