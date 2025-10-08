package com.tencent.mm.plugin.finder.live.plugin;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class j7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f107053d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f107054e;

    public j7(q7 q7Var, int i16) {
        this.f107053d = q7Var;
        this.f107054e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        this.f107053d.f107936t.f();
        q7 q7Var = this.f107053d;
        int i16 = this.f107054e;
        List list = ((zd2.d4) q7Var.P0(zd2.d4.class)).f443698o;
        kotlin.jvm.internal.o.f(list, "<get-linkMicUserList>(...)");
        synchronized (list) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (true ^ ((xd2.p) obj).f422726h) {
                    arrayList.add(obj);
                }
            }
        }
        List list2 = ((zd2.d4) q7Var.P0(zd2.d4.class)).f443698o;
        kotlin.jvm.internal.o.f(list2, "<get-linkMicUserList>(...)");
        synchronized (list2) {
            arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (((xd2.p) obj2).f422726h) {
                    arrayList2.add(obj2);
                }
            }
        }
        List list3 = ((zd2.d4) q7Var.P0(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list3, "<get-audienceLinkMicUserList>(...)");
        synchronized (list3) {
            arrayList3 = new ArrayList();
            for (Object obj3 : list3) {
                if (!kotlin.jvm.internal.o.b(((xd2.p) obj3).f422738t, Boolean.TRUE)) {
                    arrayList3.add(obj3);
                }
            }
        }
        int size = arrayList3.size();
        int size2 = ((zd2.d4) q7Var.P0(zd2.d4.class)).f443706s.size();
        if (i16 >= 0) {
            RecyclerView recyclerView = q7Var.f107934r;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList4.add(Integer.valueOf(i16));
            Collections.reverse(arrayList4);
            ie0.a.d(recyclerView, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin", "smartScroll", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin", "smartScroll", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            return;
        }
        if (arrayList.isEmpty() && size == 0 && (!arrayList2.isEmpty() || size2 > 0)) {
            RecyclerView recyclerView2 = q7Var.f107934r;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList5.add(1);
            Collections.reverse(arrayList5);
            ie0.a.d(recyclerView2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin", "smartScroll", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView2.b1(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(recyclerView2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin", "smartScroll", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            return;
        }
        if ((!arrayList.isEmpty() || size > 0) && arrayList2.isEmpty() && size2 == 0) {
            RecyclerView recyclerView3 = q7Var.f107934r;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(recyclerView3, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin", "smartScroll", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView3.b1(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(recyclerView3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin", "smartScroll", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }
}
