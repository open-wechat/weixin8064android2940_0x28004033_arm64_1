package j52;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.ListIterator;
import tw4.u7;
import wq4.f51;
import wq4.gw3;
import wq4.jo1;
import wq4.q00;

/* loaded from: classes.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f276992d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f276993e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(v1 v1Var, String str) {
        super(1);
        this.f276992d = v1Var;
        this.f276993e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedHashMap linkedHashMap;
        Object objPrevious;
        gw3 gw3Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        v1 v1Var = this.f276992d;
        View view = (View) ((oh5.n) v1Var.f277261s).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$refreshGiftPkg$2", "invoke", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i16 = 0;
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$refreshGiftPkg$2", "invoke", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        StringBuilder sb6 = new StringBuilder("FinderGetUpLevelProductRequest, errType=");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(", errCode=");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        String string = sb6.toString();
        String str = v1Var.f277249d;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (fVar != null && fVar.f66520a == 0 && fVar.f66521b == 0) {
            View view2 = (View) ((oh5.n) v1Var.f277264v).getValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$refreshGiftPkg$2", "invoke", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$refreshGiftPkg$2", "invoke", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            v1Var.G3().setVisibility(0);
            ((TextView) ((oh5.n) v1Var.f277254i).getValue()).setEnabled(true);
            f51 f51Var = (f51) fVar.f66523d;
            if (f51Var == null) {
                return null;
            }
            v1Var.J3(true);
            View view3 = (View) ((oh5.n) v1Var.f277262t).getValue();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$refreshGiftPkg$2", "invoke", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/feed/ui/uic/FinderLiveGiftPkgUIC$refreshGiftPkg$2", "invoke", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.sdk.platformtools.m2.j(str, "FinderGetUpLevelProductRequest, resp=" + ah0.b0.g(f51Var), null);
            LinkedList list = f51Var.getList(2);
            kotlin.jvm.internal.o.f(list, "getItem_list(...)");
            v1Var.D = list;
            LinkedList list2 = f51Var.getList(1);
            kotlin.jvm.internal.o.f(list2, "getProduct_meta_list(...)");
            Iterator it = list2.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                linkedHashMap = v1Var.E;
                if (!zHasNext) {
                    break;
                }
                jo1 jo1Var = (jo1) it.next();
                String string2 = jo1Var.getString(0);
                if (string2 != null) {
                    linkedHashMap.put(string2, jo1Var);
                }
            }
            v1Var.F = f51Var.getLong(3);
            LinkedList linkedList = v1Var.D;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : linkedList) {
                if (((q00) obj2).getInteger(1) > 0) {
                    arrayList4.add(obj2);
                }
            }
            Iterator it5 = arrayList4.iterator();
            long integer = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                q00 q00Var = (q00) it5.next();
                String string3 = q00Var.getString(i16);
                jo1 jo1Var2 = (jo1) linkedHashMap.get(string3 != null ? string3 : "");
                if (jo1Var2 != null) {
                    com.tencent.mm.sdk.platformtools.m2.j(str, "pkg_gift = " + jo1Var2.getString(8) + ", price = " + jo1Var2.getFloat(9) + ", count =" + q00Var.getInteger(1), null);
                }
                integer += (long) (q00Var.getInteger(1) * (jo1Var2 != null ? jo1Var2.getFloat(9) : 0.0f));
                i16 = 0;
            }
            ((TextView) ((oh5.n) v1Var.f277253h).getValue()).setText(String.valueOf(integer));
            v1Var.H = integer;
            LinkedList list3 = f51Var.getList(4);
            kotlin.jvm.internal.o.f(list3, "getLevel_config_list(...)");
            v1Var.I = list3;
            StringBuilder sb7 = new StringBuilder("");
            for (gw3 gw3Var2 : v1Var.I) {
                sb7.append("level(" + gw3Var2.getInteger(0) + ")-coin(" + gw3Var2.getLong(1) + ")\n");
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "[levelConfigList] " + ((Object) sb7), null);
            v1Var.f277248J = f51Var.getLong(5);
            v1Var.K = f51Var.getLong(6);
            long j16 = v1Var.F + integer;
            com.tencent.mm.sdk.platformtools.m2.j(str, "targetConsumedCoin = " + j16 + ", giftTotalCoin = " + integer + ", consumedCoin = " + v1Var.F, null);
            if (j16 <= ((gw3) ph5.n0.V(v1Var.I)).getLong(1)) {
                gw3Var = (gw3) ph5.n0.V(v1Var.I);
            } else {
                LinkedList linkedList2 = v1Var.I;
                ListIterator listIterator = linkedList2.listIterator(linkedList2.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                    if (j16 > ((gw3) objPrevious).getLong(1)) {
                        break;
                    }
                }
                gw3Var = (gw3) objPrevious;
                if (gw3Var == null) {
                    gw3Var = (gw3) ph5.n0.g0(v1Var.I);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "mTargetLevel = " + v1Var.L + ", svr told level = " + gw3Var.getInteger(0), null);
            if (v1Var.L < gw3Var.getInteger(0)) {
                v1Var.L = gw3Var.getInteger(0);
                v1Var.K3(null);
            }
            ((q) ((oh5.n) v1Var.B).getValue()).v();
        } else {
            String string4 = fVar != null ? fVar.f66522c : null;
            if (string4 == null) {
                string4 = v1Var.getActivity().getString(R.string.f47466dj4);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
            }
            u7.m(v1Var.getActivity(), string4);
            if (kotlin.jvm.internal.o.b(this.f276993e, "initView")) {
                v1Var.getActivity().finish();
            }
        }
        return f0Var;
    }
}
