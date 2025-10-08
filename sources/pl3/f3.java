package pl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.LinkedList;
import java.util.List;
import tw4.t4;

/* loaded from: classes10.dex */
public final class f3 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final ll3.d f328196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i3 f328197e;

    public f3(i3 i3Var, ll3.d dataItem, int i16) {
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        this.f328197e = i3Var;
        this.f328196d = dataItem;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        MvvmList mvvmList;
        ft4.f stateCenter;
        ol3.b bVar;
        MvvmList mvvmList2;
        ft4.f stateCenter2;
        ol3.b bVar2;
        if (menuItem != null) {
            int itemId = menuItem.getItemId();
            ll3.d dVar = this.f328196d;
            i3 i3Var = this.f328197e;
            if (itemId == 0) {
                v55.c1 c1Var = v55.c1.f378898a;
                v55.y yVar = v55.y.RepairerConfig_Inner_TopKey_String;
                String strL = c1Var.l(yVar, "");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Repairer.RepairerListUIC", "favKeyString: ".concat(strL), null);
                List listB0 = wk5.n0.b0(strL, new String[]{","}, false, 0, 6, null);
                if (listB0.contains(dVar.f298702f.f394669d)) {
                    return;
                }
                LinkedList linkedList = new LinkedList(listB0);
                linkedList.add(0, dVar.f298702f.f394669d);
                c1Var.p(yVar, ph5.n0.e0(linkedList, ",", null, null, 0, null, null, 62, null));
                BaseMvvmActivity baseMvvmActivityC3 = i3Var.C3();
                if (!((baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null || (bVar = (ol3.b) stateCenter.getState()) == null || !bVar.f320520e) ? false : true) || (mvvmList = i3Var.f328233d) == null) {
                    return;
                }
                mvvmList.n(new ll3.d(0, 0, dVar.f298702f, dVar.f298703g), false);
                return;
            }
            if (itemId != 1) {
                return;
            }
            v55.c1 c1Var2 = v55.c1.f378898a;
            v55.y yVar2 = v55.y.RepairerConfig_Inner_TopKey_String;
            String strL2 = c1Var2.l(yVar2, "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Repairer.RepairerListUIC", "favKeyString: ".concat(strL2), null);
            List listB02 = wk5.n0.b0(strL2, new String[]{","}, false, 0, 6, null);
            if (listB02.contains(dVar.f298702f.f394669d)) {
                LinkedList linkedList2 = new LinkedList(listB02);
                linkedList2.remove(dVar.f298702f.f394669d);
                c1Var2.p(yVar2, ph5.n0.e0(linkedList2, ",", null, null, 0, null, null, 62, null));
                BaseMvvmActivity baseMvvmActivityC32 = i3Var.C3();
                if (!((baseMvvmActivityC32 == null || (stateCenter2 = baseMvvmActivityC32.getStateCenter()) == null || (bVar2 = (ol3.b) stateCenter2.getState()) == null || !bVar2.f320520e) ? false : true) || (mvvmList2 = i3Var.f328233d) == null) {
                    return;
                }
                mvvmList2.t(new ll3.d(0, 0, dVar.f298702f, dVar.f298703g));
            }
        }
    }
}
