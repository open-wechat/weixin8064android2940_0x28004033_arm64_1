package i05;

import android.database.Cursor;
import android.util.SparseArray;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.privacy.SelectPrivacyContactsFromRangeUI;
import com.tencent.mm.ui.contact.z4;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import nt0.b2;
import r53.i3;
import rg0.j1;
import tw4.e1;

/* loaded from: classes7.dex */
public class p0 extends z4 {

    /* renamed from: n, reason: collision with root package name */
    public Cursor f266042n;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f266043o;

    /* renamed from: p, reason: collision with root package name */
    public final SparseArray f266044p;

    /* renamed from: q, reason: collision with root package name */
    public String f266045q;

    /* renamed from: r, reason: collision with root package name */
    public final List f266046r;

    /* renamed from: s, reason: collision with root package name */
    public final int f266047s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ SelectPrivacyContactsFromRangeUI f266048t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI, k4 k4Var, int i16) {
        super(k4Var, qp4.c.a(), true, false);
        this.f266048t = selectPrivacyContactsFromRangeUI;
        this.f266043o = new HashMap();
        this.f266044p = new SparseArray();
        this.f266045q = "";
        this.f266046r = new LinkedList();
        this.f266047s = i16;
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor = this.f266042n;
        if (cursor == null) {
            return 0;
        }
        int count = cursor.getCount();
        SparseArray sparseArray = this.f266044p;
        return count + (sparseArray != null ? sparseArray.size() : 0);
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        com.tencent.mm.ui.contact.item.u uVar;
        SparseArray sparseArray = this.f266044p;
        if (sparseArray.indexOfKey(i16) >= 0) {
            String str = (String) sparseArray.get(i16);
            com.tencent.mm.ui.contact.item.n0 n0Var = new com.tencent.mm.ui.contact.item.n0(i16);
            n0Var.f193980x = str;
            return n0Var;
        }
        int i17 = i16;
        int i18 = 0;
        while (i18 <= sparseArray.size()) {
            if (sparseArray.indexOfKey(i17) >= 0) {
                i18++;
            }
            i17--;
            if (i17 < 0) {
                break;
            }
        }
        if (this.f266042n.moveToPosition(i16 - i18)) {
            d3 d3Var = new d3();
            d3Var.convertFrom(this.f266042n);
            com.tencent.mm.ui.contact.item.u uVar2 = new com.tencent.mm.ui.contact.item.u(i16);
            uVar2.f(d3Var);
            if (d3.E4(d3Var.h1())) {
                uVar2.f193914e = false;
                uVar2.f193917h = false;
                uVar2.f193916g = false;
                uVar2.E = true;
            } else {
                uVar2.f193914e = p();
                uVar2.f193917h = this.f194115g;
                uVar2.E = false;
            }
            SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI = this.f266048t;
            if (selectPrivacyContactsFromRangeUI.m5(uVar2)) {
                ((LinkedList) selectPrivacyContactsFromRangeUI.D.f266046r).remove(d3Var.h1());
            }
            uVar = uVar2;
        } else {
            uVar = null;
        }
        uVar.f193914e = true;
        return uVar;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        m2.j("MicroMsg.SelectPrivacyContactsFromRangeUI", "finish!", null);
        Cursor cursor = this.f266042n;
        if (cursor != null) {
            cursor.close();
            this.f266042n = null;
        }
    }

    @Override // com.tencent.mm.ui.contact.o4
    public boolean p() {
        return !this.f266048t.N;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public int r(String str) {
        HashMap map = this.f266043o;
        if (map == null || !map.containsKey(str)) {
            return -1;
        }
        return ((Integer) map.get(str)).intValue() + this.f194112d.M3().getHeaderViewsCount();
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        String[] strArr;
        Cursor cursor = this.f266042n;
        if (cursor != null) {
            cursor.close();
            this.f266042n = null;
        }
        HashMap map = this.f266043o;
        map.clear();
        SparseArray sparseArray = this.f266044p;
        sparseArray.clear();
        SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI = this.f266048t;
        if (("@all.contact.android".equals(selectPrivacyContactsFromRangeUI.G) || "@all.contact.without.chatroom.without.openim".equals(selectPrivacyContactsFromRangeUI.G)) && ((strArr = selectPrivacyContactsFromRangeUI.I) == null || strArr.length == 0)) {
            return;
        }
        j1.i();
        this.f266042n = ((u1) ((i3) j1.s(i3.class))).fa().U(selectPrivacyContactsFromRangeUI.I, this.f266045q, selectPrivacyContactsFromRangeUI.G, "", this.f194328m);
        String[] strArr2 = selectPrivacyContactsFromRangeUI.I;
        String str = selectPrivacyContactsFromRangeUI.G;
        String str2 = this.f266045q;
        List list = this.f194328m;
        String[] strArrW = b2.w(strArr2, str, "", str2, list);
        int[] iArrU = b2.u(selectPrivacyContactsFromRangeUI.I, selectPrivacyContactsFromRangeUI.G, "", list, this.f266045q);
        if (strArrW != null && iArrU != null) {
            int i16 = 0;
            for (int i17 = 0; i17 < strArrW.length; i17++) {
                if (i17 < iArrU.length) {
                    map.put(strArrW[i17], Integer.valueOf(iArrU[i17] + i16));
                    sparseArray.put(iArrU[i17] + i16, strArrW[i17]);
                    i16++;
                }
            }
        }
        h();
        notifyDataSetChanged();
    }

    public void t(String str) {
        List list = this.f266046r;
        if (((LinkedList) list).contains(str)) {
            ((LinkedList) list).remove(str);
        } else {
            int size = ((LinkedList) list).size();
            int i16 = this.f266047s;
            if (size >= i16) {
                SelectPrivacyContactsFromRangeUI selectPrivacyContactsFromRangeUI = this.f266048t;
                e1.s(selectPrivacyContactsFromRangeUI.getContext(), selectPrivacyContactsFromRangeUI.getString(R.string.f45852ea, Integer.valueOf(i16)), "", new o0(this));
                return;
            }
            ((LinkedList) list).add(str);
        }
        notifyDataSetChanged();
    }
}
