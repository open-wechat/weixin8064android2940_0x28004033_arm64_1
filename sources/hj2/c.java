package hj2;

import android.view.View;
import android.view.ViewGroup;
import c75.s0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.b0;
import ph5.b1;
import ph5.c0;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a */
    public static final c f262138a = new c();

    /* renamed from: b */
    public static final ConcurrentHashMap f262139b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f262140c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final List f262141d = c0.i(a.E, a.F);

    /* renamed from: e */
    public static final Map f262142e = b1.d(new l(a.f262121n, b0.c(a.f262123p)));

    public final View a(View view, int i16) {
        if (view.hashCode() == i16) {
            return view;
        }
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = viewGroup.getChildAt(i17);
            o.d(childAt);
            View viewA = a(childAt, i16);
            if (viewA != null) {
                return viewA;
            }
        }
        return null;
    }

    public final boolean b(a aVar, a aVar2) {
        List list = (List) f262142e.get(aVar);
        if (list != null) {
            return list.contains(aVar2);
        }
        return false;
    }

    public final boolean c(int i16, a priority) {
        o.g(priority, "priority");
        if (f262141d.contains(priority)) {
            m2.j("FinderFeedViewPriorityManager", "[isPriorityOk] holder:" + i16 + " priority:" + priority + " isPriorityWhite:true", null);
            return true;
        }
        if (((Boolean) a20.f118939a.R().p()).booleanValue()) {
            m2.j("FinderFeedViewPriorityManager", "[isPriorityOk] use backend priority, return true", null);
            return true;
        }
        a aVar = (a) f262139b.get(Integer.valueOf(i16));
        if (aVar == null) {
            aVar = a.D;
        }
        if (a.D != aVar && priority.compareTo(aVar) > 0) {
            return b(aVar, priority);
        }
        return true;
    }

    public final void d(int i16, int i17, a aVar, l lVar, int i18) {
        m2.j("FinderFeedViewPriorityManager", "[setPriorityFlag] " + i18 + ", holder:" + i16 + " viewHash:" + i17 + " priority:" + aVar + " config.first:" + lVar.f319907d + " config.second:" + lVar.f319908e, null);
    }

    public final void e(s0 holder, View view, a priority, boolean z16) {
        o.g(holder, "holder");
        o.g(view, "view");
        o.g(priority, "priority");
        if (f262141d.contains(priority)) {
            m2.j("FinderFeedViewPriorityManager", "[setPriorityFlag] priority:" + priority + " isPriorityWhite", null);
            return;
        }
        if (((Boolean) a20.f118939a.R().p()).booleanValue()) {
            m2.j("FinderFeedViewPriorityManager", "[setPriorityFlag] use backend priority, return", null);
            return;
        }
        if (view.getVisibility() == 0 || z16) {
            int iHashCode = view.hashCode();
            int iHashCode2 = holder.hashCode();
            ConcurrentHashMap concurrentHashMap = f262139b;
            a aVar = (a) concurrentHashMap.get(Integer.valueOf(iHashCode2));
            if (aVar == null) {
                aVar = a.D;
            }
            if (priority.compareTo(aVar) < 0) {
                concurrentHashMap.put(Integer.valueOf(iHashCode2), priority);
            }
            ConcurrentHashMap concurrentHashMap2 = f262140c;
            Object obj = concurrentHashMap2.get(Integer.valueOf(iHashCode2));
            if (obj == null) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(Integer.valueOf(iHashCode));
                l lVar = new l(priority, linkedList);
                concurrentHashMap2.put(Integer.valueOf(iHashCode2), lVar);
                d(iHashCode2, iHashCode, priority, lVar, 1);
                return;
            }
            l lVar2 = (l) obj;
            Object obj2 = lVar2.f319907d;
            Object obj3 = lVar2.f319908e;
            if (priority == obj2) {
                LinkedList linkedList2 = (LinkedList) obj3;
                if (!linkedList2.contains(Integer.valueOf(iHashCode))) {
                    linkedList2.add(Integer.valueOf(iHashCode));
                }
                d(iHashCode2, iHashCode, priority, lVar2, 3);
                return;
            }
            if (priority.compareTo((a) obj2) >= 0) {
                if (b((a) obj2, priority)) {
                    LinkedList linkedList3 = (LinkedList) obj3;
                    if (linkedList3.contains(Integer.valueOf(iHashCode))) {
                        return;
                    }
                    linkedList3.add(Integer.valueOf(iHashCode));
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/priority/FinderFeedViewPriorityManager", "setPriorityFlag", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/priority/FinderFeedViewPriority;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/priority/FinderFeedViewPriorityManager", "setPriorityFlag", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/priority/FinderFeedViewPriority;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            LinkedList linkedList4 = new LinkedList();
            linkedList4.add(Integer.valueOf(iHashCode));
            l lVar3 = new l(priority, linkedList4);
            boolean zB = b(priority, priority);
            Iterator it = ((LinkedList) obj3).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (zB) {
                    ((LinkedList) lVar3.f319908e).add(Integer.valueOf(iIntValue));
                } else {
                    c cVar = f262138a;
                    View itemView = holder.itemView;
                    o.f(itemView, "itemView");
                    View viewA = cVar.a(itemView, iIntValue);
                    if (viewA != null) {
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal2 = je0.c.f279565a;
                        arrayList2.add(8);
                        Collections.reverse(arrayList2);
                        ie0.a.d(viewA, arrayList2.toArray(), "com/tencent/mm/plugin/finder/priority/FinderFeedViewPriorityManager", "setPriorityFlag", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/priority/FinderFeedViewPriority;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewA.setVisibility(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(viewA, "com/tencent/mm/plugin/finder/priority/FinderFeedViewPriorityManager", "setPriorityFlag", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/priority/FinderFeedViewPriority;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                }
            }
            concurrentHashMap2.put(Integer.valueOf(iHashCode2), lVar3);
            d(iHashCode2, iHashCode, priority, lVar3, 2);
        }
    }
}
