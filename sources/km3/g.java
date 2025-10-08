package km3;

import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import ph5.c0;
import tw4.o9;

/* loaded from: classes.dex */
public final class g implements o9 {

    /* renamed from: d */
    public final /* synthetic */ n f291493d;

    public g(n nVar) {
        this.f291493d = nVar;
    }

    @Override // tw4.o9
    public final void Q0(String str) {
        n nVar = this.f291493d;
        if (!kotlin.jvm.internal.o.b(nVar.A, str)) {
            kotlin.jvm.internal.o.d(str);
            nVar.A = str;
        }
        boolean zB = kotlin.jvm.internal.o.b(str, "\u1f50d");
        oh5.g gVar = nVar.f291508z;
        if (zB) {
            WxLinearLayoutManager wxLinearLayoutManager = (WxLinearLayoutManager) ((oh5.n) gVar).getValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(wxLinearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/ringtone/widget/at/RingtoneAtSomeoneDialog$initContentView$2", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            wxLinearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(wxLinearLayoutManager, "com/tencent/mm/plugin/ringtone/widget/at/RingtoneAtSomeoneDialog$initContentView$2", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            return;
        }
        Iterator it = nVar.C().f143239o.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            p pVar = (p) next;
            if (kotlin.jvm.internal.o.b(pVar.f291515m, str) && pVar.f291513h) {
                WxLinearLayoutManager wxLinearLayoutManager2 = (WxLinearLayoutManager) ((oh5.n) gVar).getValue();
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                arrayList2.add(Integer.valueOf(i16));
                Collections.reverse(arrayList2);
                ie0.a.d(wxLinearLayoutManager2, arrayList2.toArray(), "com/tencent/mm/plugin/ringtone/widget/at/RingtoneAtSomeoneDialog$initContentView$2", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                wxLinearLayoutManager2.P(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                ie0.a.f(wxLinearLayoutManager2, "com/tencent/mm/plugin/ringtone/widget/at/RingtoneAtSomeoneDialog$initContentView$2", "onScollBarTouch", "(Ljava/lang/String;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                return;
            }
            i16 = i17;
        }
    }
}
