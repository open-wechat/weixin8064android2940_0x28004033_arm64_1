package sz2;

import android.content.Intent;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.rc;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r53.i3;

/* loaded from: classes.dex */
public final class m0 implements rc {

    /* renamed from: a */
    public final /* synthetic */ o0 f359925a;

    public m0(o0 o0Var) {
        this.f359925a = o0Var;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        int size;
        ft4.f stateCenter;
        String stringExtra;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        o0 o0Var = this.f359925a;
        if (intent == null || (stringExtra = intent.getStringExtra("KSelectUserList")) == null) {
            size = 0;
        } else {
            List listB0 = wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null);
            WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) o0Var.f359942d).getValue()).k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA == null || (arrayList4 = mvvmListA.f143239o) == null) {
                arrayList = new ArrayList();
            } else {
                arrayList = new ArrayList(ph5.d0.q(arrayList4, 10));
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    arrayList.add(((s25.j) it.next()).f351530f);
                }
            }
            WxRecyclerView wxRecyclerViewK2 = ((hl.i1) ((oh5.n) o0Var.f359942d).getValue()).k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK2, "getSelectContactRv(...)");
            MvvmList mvvmListA2 = pb3.u0.a(wxRecyclerViewK2);
            if (mvvmListA2 == null || (arrayList3 = mvvmListA2.f143239o) == null) {
                arrayList2 = new ArrayList();
            } else {
                ArrayList arrayList5 = new ArrayList();
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    Object next = it5.next();
                    if (((s25.j) next).f351544w) {
                        arrayList5.add(next);
                    }
                }
                arrayList2 = new ArrayList(ph5.d0.q(arrayList5, 10));
                Iterator it6 = arrayList5.iterator();
                while (it6.hasNext()) {
                    arrayList2.add(((s25.j) it6.next()).f351530f);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : listB0) {
                if (true ^ arrayList2.contains((String) obj)) {
                    arrayList6.add(obj);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it7 = arrayList6.iterator();
            while (it7.hasNext()) {
                Object next2 = it7.next();
                if (arrayList.contains((String) next2)) {
                    arrayList7.add(next2);
                }
            }
            ArrayList arrayList8 = new ArrayList();
            Iterator it8 = arrayList7.iterator();
            while (it8.hasNext()) {
                Object next3 = it8.next();
                String userName = (String) next3;
                kotlin.jvm.internal.o.g(userName, "userName");
                d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(userName, true);
                if ((d3VarN == null || !d3VarN.u2() || d3VarN.r2()) ? false : true) {
                    arrayList8.add(next3);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusMenuLabelUIC", "startForResult:userNameList:" + listB0.size() + " contactList:" + arrayList8.size() + ' ', null);
            o0.I3(o0Var, arrayList8);
            size = arrayList8.size();
        }
        if (intent != null) {
            int intExtra = intent.getIntExtra("INTENT_KEY_SIZE", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusMenuLabelUIC", "onImportContactFromLabelClick: count:" + intExtra, null);
            BaseMvvmActivity baseMvvmActivityC3 = o0Var.C3();
            if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
                return;
            }
            stateCenter.v(new x25.p0(intExtra, size));
        }
    }
}
