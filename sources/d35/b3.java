package d35;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import tw4.o9;

/* loaded from: classes.dex */
public final class b3 implements o9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f207821d;

    public b3(f3 f3Var) {
        this.f207821d = f3Var;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 35) {
                if (iHashCode != 8593) {
                    if (iHashCode == 9734 && str.equals("\u2606")) {
                        a(32, false);
                        return;
                    }
                } else if (str.equals("\u2191")) {
                    a(0, true);
                    return;
                }
            } else if (str.equals("#")) {
                a(123, false);
                return;
            }
            char[] charArray = str.toCharArray();
            kotlin.jvm.internal.o.f(charArray, "toCharArray(...)");
            Character chO = ph5.z.O(charArray, 0);
            if (chO != null) {
                a(chO.charValue(), false);
            }
        }
    }

    public final void a(int i16, boolean z16) {
        ArrayList arrayList;
        f3 f3Var = this.f207821d;
        WxRecyclerView wxRecyclerViewH = f3Var.K3().h();
        kotlin.jvm.internal.o.f(wxRecyclerViewH, "getSearchContactRv(...)");
        pb3.t0 t0VarB = pb3.u0.b(wxRecyclerViewH);
        int iX = t0VarB != null ? t0VarB.X() : 0;
        if (z16) {
            WxRecyclerView wxRecyclerViewH2 = f3Var.K3().h();
            kotlin.jvm.internal.o.f(wxRecyclerViewH2, "getSearchContactRv(...)");
            WxLinearLayoutManager wxLinearLayoutManagerC = pb3.u0.c(wxRecyclerViewH2);
            if (wxLinearLayoutManagerC != null) {
                int iJ3 = f3.J3(f3Var);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(iJ3));
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(wxLinearLayoutManagerC, arrayList2.toArray(), "com/tencent/mm/ui/mvvm/uic/base/SelectContactScrollBarUIC$SearchScrollBarTouchListener", "scrollToShowHead", "(IZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                wxLinearLayoutManagerC.P(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                ie0.a.f(wxLinearLayoutManagerC, "com/tencent/mm/ui/mvvm/uic/base/SelectContactScrollBarUIC$SearchScrollBarTouchListener", "scrollToShowHead", "(IZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                return;
            }
            return;
        }
        WxRecyclerView wxRecyclerViewH3 = f3Var.K3().h();
        kotlin.jvm.internal.o.f(wxRecyclerViewH3, "getSearchContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewH3);
        if (mvvmListA == null || (arrayList = mvvmListA.f143239o) == null) {
            return;
        }
        int i17 = 0;
        for (Object obj : arrayList) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            s25.j jVar = (s25.j) obj;
            if (jVar.f351532h.c() == i16 && jVar.f351536o) {
                f3Var.K3().k().e1();
                WxRecyclerView wxRecyclerViewH4 = f3Var.K3().h();
                kotlin.jvm.internal.o.f(wxRecyclerViewH4, "getSearchContactRv(...)");
                WxLinearLayoutManager wxLinearLayoutManagerC2 = pb3.u0.c(wxRecyclerViewH4);
                if (wxLinearLayoutManagerC2 != null) {
                    int i19 = i17 + iX;
                    int iJ32 = f3.J3(f3Var);
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(Integer.valueOf(iJ32));
                    arrayList3.add(Integer.valueOf(i19));
                    Collections.reverse(arrayList3);
                    ie0.a.d(wxLinearLayoutManagerC2, arrayList3.toArray(), "com/tencent/mm/ui/mvvm/uic/base/SelectContactScrollBarUIC$SearchScrollBarTouchListener", "scrollToShowHead", "(IZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    wxLinearLayoutManagerC2.P(((Integer) arrayList3.get(0)).intValue(), ((Integer) arrayList3.get(1)).intValue());
                    ie0.a.f(wxLinearLayoutManagerC2, "com/tencent/mm/ui/mvvm/uic/base/SelectContactScrollBarUIC$SearchScrollBarTouchListener", "scrollToShowHead", "(IZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    return;
                }
                return;
            }
            i17 = i18;
        }
    }
}
