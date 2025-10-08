package d35;

import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.view.recyclerview.WxLinearLayoutManager;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import tw4.o9;

/* loaded from: classes.dex */
public final class a3 implements o9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f207811d;

    public a3(f3 f3Var) {
        this.f207811d = f3Var;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        ft4.f stateCenter;
        if (str != null) {
            f3 f3Var = this.f207811d;
            if (!kotlin.jvm.internal.o.b(f3Var.f207863g, str)) {
                int i16 = f3Var.f207862f + 1;
                f3Var.f207862f = i16;
                BaseMvvmActivity baseMvvmActivityC3 = f3Var.C3();
                if (baseMvvmActivityC3 != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
                    stateCenter.v(new x25.s(i16));
                }
                f3Var.getClass();
                f3Var.f207863g = str;
            }
        }
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 35) {
                if (iHashCode != 8593) {
                    if (iHashCode != 9734) {
                        if (iHashCode == 1772656 && str.equals("\u1f50d")) {
                            a(0, true);
                            return;
                        }
                    } else if (str.equals("\u2606")) {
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
        f3 f3Var = this.f207811d;
        WxRecyclerView wxRecyclerViewK = f3Var.K3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        pb3.t0 t0VarB = pb3.u0.b(wxRecyclerViewK);
        int iX = t0VarB != null ? t0VarB.X() : 0;
        if (z16) {
            WxRecyclerView wxRecyclerViewK2 = f3Var.K3().k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK2, "getSelectContactRv(...)");
            WxLinearLayoutManager wxLinearLayoutManagerC = pb3.u0.c(wxRecyclerViewK2);
            if (wxLinearLayoutManagerC != null) {
                int iJ3 = f3.J3(f3Var);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(iJ3));
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(wxLinearLayoutManagerC, arrayList2.toArray(), "com/tencent/mm/ui/mvvm/uic/base/SelectContactScrollBarUIC$ScrollBarTouchListener", "scrollToShowHead", "(IZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                wxLinearLayoutManagerC.P(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                ie0.a.f(wxLinearLayoutManagerC, "com/tencent/mm/ui/mvvm/uic/base/SelectContactScrollBarUIC$ScrollBarTouchListener", "scrollToShowHead", "(IZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                return;
            }
            return;
        }
        WxRecyclerView wxRecyclerViewK3 = f3Var.K3().k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK3, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK3);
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
                WxRecyclerView wxRecyclerViewK4 = f3Var.K3().k();
                kotlin.jvm.internal.o.f(wxRecyclerViewK4, "getSelectContactRv(...)");
                WxLinearLayoutManager wxLinearLayoutManagerC2 = pb3.u0.c(wxRecyclerViewK4);
                if (wxLinearLayoutManagerC2 != null) {
                    int i19 = i17 + iX;
                    int iJ32 = f3.J3(f3Var);
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(Integer.valueOf(iJ32));
                    arrayList3.add(Integer.valueOf(i19));
                    Collections.reverse(arrayList3);
                    ie0.a.d(wxLinearLayoutManagerC2, arrayList3.toArray(), "com/tencent/mm/ui/mvvm/uic/base/SelectContactScrollBarUIC$ScrollBarTouchListener", "scrollToShowHead", "(IZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    wxLinearLayoutManagerC2.P(((Integer) arrayList3.get(0)).intValue(), ((Integer) arrayList3.get(1)).intValue());
                    ie0.a.f(wxLinearLayoutManagerC2, "com/tencent/mm/ui/mvvm/uic/base/SelectContactScrollBarUIC$ScrollBarTouchListener", "scrollToShowHead", "(IZ)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                    return;
                }
                return;
            }
            i17 = i18;
        }
    }
}
