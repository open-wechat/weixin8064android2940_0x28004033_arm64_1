package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class pg extends s65.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f98571a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qg f98572b;

    public pg(qg qgVar) {
        this.f98572b = qgVar;
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        View viewB3;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        LinkedList linkedList = new LinkedList();
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            if (h3Var instanceof c75.s0) {
                Object obj = ((c75.s0) h3Var).f20435i;
                if (obj instanceof sf2.h1) {
                    HashSet hashSet = this.f98571a;
                    sf2.h1 h1Var = (sf2.h1) obj;
                    if (!hashSet.contains(Long.valueOf(h1Var.getItemId()))) {
                        hashSet.add(Long.valueOf(h1Var.getItemId()));
                        linkedList.add(obj);
                    }
                }
            }
        }
        qg qgVar = this.f98572b;
        qg.n(qgVar);
        StringBuilder sb6 = new StringBuilder("[onChildExposeChanged] exposed=");
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it5 = linkedList.iterator();
        while (it5.hasNext()) {
            arrayList.add(ah0.v.t(((sf2.h1) it5.next()).getItemId()));
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedLiveListConvert", sb6.toString(), null);
        if (!linkedList.isEmpty()) {
            ah0.v.N("FinderFeedLiveListExpose", new og(linkedList, qgVar));
        }
        if (!exposedHolders.isEmpty()) {
            com.tencent.mm.plugin.finder.feed.j8 j8Var = qgVar.f98645e;
            yx yxVar = j8Var instanceof yx ? (yx) j8Var : null;
            FinderHomeTabFragment finderHomeTabFragment = yxVar != null ? yxVar.f105315h : null;
            if (!(finderHomeTabFragment instanceof Fragment)) {
                finderHomeTabFragment = null;
            }
            if (finderHomeTabFragment != null) {
                com.tencent.mm.plugin.finder.viewmodel.component.eh ehVar = (com.tencent.mm.plugin.finder.viewmodel.component.eh) d05.z.f207384a.b(finderHomeTabFragment).a(com.tencent.mm.plugin.finder.viewmodel.component.eh.class);
                StringBuilder sb7 = new StringBuilder("hideTips\uff0c ");
                View viewB32 = ehVar.B3();
                sb7.append(viewB32 != null && viewB32.getVisibility() == 0);
                com.tencent.mm.sdk.platformtools.m2.j("FinderFriendsLeftSlideGuideUIC", sb7.toString(), null);
                View viewB33 = ehVar.B3();
                if (!(viewB33 != null && viewB33.getVisibility() == 0) || (viewB3 = ehVar.B3()) == null) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewB3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFriendsLeftSlideGuideUIC", "hideTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewB3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewB3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFriendsLeftSlideGuideUIC", "hideTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ehVar.C3();
                com.tencent.mm.plugin.finder.viewmodel.component.eh.f126237m = null;
                ehVar.f126244i = false;
            }
        }
    }
}
