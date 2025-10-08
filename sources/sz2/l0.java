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
public final class l0 implements rc {

    /* renamed from: a */
    public final /* synthetic */ o0 f359902a;

    public l0(o0 o0Var) {
        this.f359902a = o0Var;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        int size;
        ft4.f stateCenter;
        String stringExtra;
        ArrayList arrayList;
        ArrayList arrayList2;
        o0 o0Var = this.f359902a;
        if (intent == null || (stringExtra = intent.getStringExtra("KSelectUserList")) == null) {
            size = 0;
        } else {
            List listB0 = wk5.n0.b0(stringExtra, new String[]{","}, false, 0, 6, null);
            WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) o0Var.f359942d).getValue()).k();
            kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
            MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
            if (mvvmListA == null || (arrayList2 = mvvmListA.f143239o) == null) {
                arrayList = new ArrayList();
            } else {
                ArrayList arrayList3 = new ArrayList();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((s25.j) next).f351544w) {
                        arrayList3.add(next);
                    }
                }
                arrayList = new ArrayList(ph5.d0.q(arrayList3, 10));
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    arrayList.add(((s25.j) it5.next()).f351530f);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : listB0) {
                if (true ^ arrayList.contains((String) obj)) {
                    arrayList4.add(obj);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it6 = arrayList4.iterator();
            while (it6.hasNext()) {
                Object next2 = it6.next();
                String userName = (String) next2;
                kotlin.jvm.internal.o.g(userName, "userName");
                d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(userName, true);
                if ((d3VarN == null || !d3VarN.u2() || d3VarN.r2()) ? false : true) {
                    arrayList5.add(next2);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusMenuLabelUIC", "startForResult:size:" + listB0.size() + " contactList:" + arrayList5.size() + " newUserList:" + arrayList4.size() + " oldUserNameList:" + arrayList.size(), null);
            o0.I3(o0Var, arrayList5);
            size = arrayList5.size();
        }
        if (intent != null) {
            int intExtra = intent.getIntExtra("INTENT_KEY_SIZE", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PlusMenuLabelUIC", "onImportContactFromChatRoomClick: count:" + intExtra, null);
            BaseMvvmActivity baseMvvmActivityC3 = o0Var.C3();
            if (baseMvvmActivityC3 == null || (stateCenter = baseMvvmActivityC3.getStateCenter()) == null) {
                return;
            }
            stateCenter.v(new x25.z(intExtra, size));
        }
    }
}
