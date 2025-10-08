package com.tencent.mm.plugin.finder.ui;

import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/AllFragment;", "Lcom/tencent/mm/plugin/finder/ui/SettingFragment;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class AllFragment extends SettingFragment {
    public AllFragment() {
        super("    \u6240\u6709    ", 1);
    }

    @Override // com.tencent.mm.plugin.finder.ui.SettingFragment
    public ArrayList e0() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ArrayList<o32.g> arrayList = new ArrayList();
        HashMap map = new HashMap();
        List listD0 = d0();
        LinkedList linkedList = new LinkedList();
        Iterator it = listD0.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            o32.g gVar = (o32.g) it.next();
            kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.config.base.FinderFakeConfig<*>");
            if (gVar.f316321p.length() > 0) {
                if (!map.containsKey(gVar.f316321p)) {
                    map.put(gVar.f316321p, new LinkedList());
                }
                LinkedList linkedList2 = (LinkedList) map.get(gVar.f316321p);
                if (linkedList2 != null) {
                    linkedList2.add(gVar);
                }
            } else {
                linkedList.add(gVar);
            }
        }
        LinkedList linkedList3 = new LinkedList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            LinkedList linkedList4 = (LinkedList) entry.getValue();
            if (kotlin.jvm.internal.o.b(str, "\u5e38\u7528")) {
                linkedList3.add(new o32.a(str));
                linkedList3.addAll(linkedList4);
            } else {
                arrayList.add(new o32.a(str));
                arrayList.addAll(linkedList4);
            }
        }
        arrayList.addAll(0, linkedList3);
        arrayList.add(new o32.a("\u5176\u5b83"));
        arrayList.addAll(linkedList);
        for (o32.g gVar2 : arrayList) {
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            gVar2.getClass();
            if (fragmentActivityRequireActivity != null) {
                gVar2.f316326f = new WeakReference(fragmentActivityRequireActivity);
            }
        }
        arrayList.add(0, new o32.a("\u5171 " + arrayList.size() + " \u4e2a\u914d\u7f6e"));
        return arrayList;
    }
}
