package com.tencent.mm.plugin.finder.ui.at;

import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import ph5.c0;
import tw4.o9;

/* loaded from: classes.dex */
public final class d implements o9 {

    /* renamed from: d */
    public final /* synthetic */ k f121212d;

    public d(k kVar) {
        this.f121212d = kVar;
    }

    @Override // tw4.o9
    public final void Q0(String str) {
        k kVar = this.f121212d;
        if (!kotlin.jvm.internal.o.b(kVar.f121227z, str)) {
            kotlin.jvm.internal.o.d(str);
            kVar.f121227z = str;
        }
        boolean zB = kotlin.jvm.internal.o.b(str, "\u1f50d");
        oh5.g gVar = kVar.f121226y;
        if (zB) {
            WxLinearLayoutManager wxLinearLayoutManager = (WxLinearLayoutManager) ((oh5.n) gVar).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(wxLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/at/BaseFinderAtSomeoneDialog$initContentView$2", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            wxLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(wxLinearLayoutManager, "com/tencent/mm/plugin/finder/ui/at/BaseFinderAtSomeoneDialog$initContentView$2", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            return;
        }
        Iterator it = kVar.N().f143239o.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            s sVar = (s) next;
            if (kotlin.jvm.internal.o.b(sVar.f121240n, str) && sVar.f121238i) {
                WxLinearLayoutManager wxLinearLayoutManager2 = (WxLinearLayoutManager) ((oh5.n) gVar).getValue();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                arrayList2.add(Integer.valueOf(i16));
                Collections.reverse(arrayList2);
                ie0.a.d(wxLinearLayoutManager2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/at/BaseFinderAtSomeoneDialog$initContentView$2", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                wxLinearLayoutManager2.P(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                ie0.a.f(wxLinearLayoutManager2, "com/tencent/mm/plugin/finder/ui/at/BaseFinderAtSomeoneDialog$initContentView$2", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                return;
            }
            i16 = i17;
        }
    }
}
