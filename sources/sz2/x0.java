package sz2;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class x0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f360005d;

    public x0(h1 h1Var) {
        this.f360005d = h1Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        Integer numValueOf;
        ArrayList arrayList;
        int i16;
        kotlin.jvm.internal.o.g(it, "it");
        h1 h1Var = this.f360005d;
        WxRecyclerView wxRecyclerViewK = ((hl.i1) ((oh5.n) h1Var.f359872d).getValue()).k();
        kotlin.jvm.internal.o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = pb3.u0.a(wxRecyclerViewK);
        if (mvvmListA == null || (arrayList = mvvmListA.f143239o) == null) {
            numValueOf = null;
        } else {
            if (arrayList.isEmpty()) {
                i16 = 0;
            } else {
                Iterator it5 = arrayList.iterator();
                i16 = 0;
                while (it5.hasNext()) {
                    if (((s25.j) it5.next()).f351544w && (i16 = i16 + 1) < 0) {
                        ph5.c0.o();
                        throw null;
                    }
                }
            }
            numValueOf = Integer.valueOf(i16);
        }
        StringBuilder sb6 = new StringBuilder("clickConfirmMenu: count:");
        HashSet hashSet = h1Var.f359874f;
        sb6.append(hashSet.size());
        sb6.append(" size:");
        sb6.append(numValueOf);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectChatroomContactTopMenuUIC", sb6.toString(), null);
        Intent intent = new Intent();
        for (String str : (List) ((oh5.n) h1Var.f359873e).getValue()) {
            if (hashSet.contains(str)) {
                hashSet.remove(str);
            }
        }
        List listQ0 = ph5.n0.Q0(hashSet);
        if (!x8.L0(listQ0)) {
            intent.putExtra("KSelectUserList", x8.c1(listQ0, ","));
        }
        intent.putExtra("INTENT_KEY_SIZE", numValueOf);
        h1Var.getActivity().setResult(-1, intent);
        h1Var.getActivity().finish();
        return false;
    }
}
