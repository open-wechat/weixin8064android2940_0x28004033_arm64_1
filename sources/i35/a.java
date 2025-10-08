package i35;

import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import hl.i1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.n;
import pb3.u0;
import ph5.c0;
import ph5.n0;
import s25.j;
import x25.l0;

/* loaded from: classes.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f266610d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f266611e;

    public a(e eVar, l0 l0Var) {
        this.f266610d = eVar;
        this.f266611e = l0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        Integer numValueOf;
        ArrayList arrayList;
        int i16;
        o.g(it, "it");
        e eVar = this.f266610d;
        AppCompatActivity activity = eVar.getActivity();
        Intent intent = new Intent();
        HashSet hashSet = new HashSet();
        LinkedList linkedList = this.f266611e.f419610o;
        if (!(!x8.L0(linkedList))) {
            linkedList = null;
        }
        if (linkedList != null) {
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                List listJ = ((kz2.b) lz2.a.a()).j((String) it5.next());
                if (listJ != null) {
                    if (!(!x8.L0(listJ))) {
                        listJ = null;
                    }
                    if (listJ != null) {
                        hashSet.addAll(listJ);
                    }
                }
            }
        }
        intent.putExtra("KSelectUserList", x8.c1(n0.Q0(hashSet), ","));
        WxRecyclerView wxRecyclerViewK = ((i1) ((n) eVar.f266615d).getValue()).k();
        o.f(wxRecyclerViewK, "getSelectContactRv(...)");
        MvvmList mvvmListA = u0.a(wxRecyclerViewK);
        if (mvvmListA == null || (arrayList = mvvmListA.f143239o) == null) {
            numValueOf = null;
        } else {
            if (arrayList.isEmpty()) {
                i16 = 0;
            } else {
                Iterator it6 = arrayList.iterator();
                i16 = 0;
                while (it6.hasNext()) {
                    if (((j) it6.next()).f351544w && (i16 = i16 + 1) < 0) {
                        c0.o();
                        throw null;
                    }
                }
            }
            numValueOf = Integer.valueOf(i16);
        }
        m2.j("MicroMsg.SelectLabelTopMenuUIC", "clickConfirmMenu: size:" + numValueOf, null);
        intent.putExtra("INTENT_KEY_SIZE", numValueOf);
        activity.setResult(-1, intent);
        eVar.getActivity().finish();
        return false;
    }
}
