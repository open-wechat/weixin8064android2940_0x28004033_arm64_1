package i05;

import android.database.Cursor;
import android.util.SparseArray;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.privacy.ContactMgrUIBase;
import com.tencent.mm.ui.contact.z4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import nt0.b2;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class y extends z4 {

    /* renamed from: n */
    public Cursor f266065n;

    /* renamed from: o */
    public final HashMap f266066o;

    /* renamed from: p */
    public final SparseArray f266067p;

    /* renamed from: q */
    public String f266068q;

    /* renamed from: r */
    public final List f266069r;

    public y(ContactMgrUIBase contactMgrUIBase, k4 k4Var) {
        super(k4Var, qp4.c.a(), true, false);
        new ArrayList();
        new ArrayList();
        this.f266066o = new HashMap();
        this.f266067p = new SparseArray();
        this.f266068q = "";
        this.f266069r = new LinkedList();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor = this.f266065n;
        int count = cursor == null ? 0 : cursor.getCount();
        SparseArray sparseArray = this.f266067p;
        return count + (sparseArray != null ? sparseArray.size() : 0) + (!x8.K0("") ? 1 : 0);
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        if ((!x8.K0("")) && i16 == 0) {
            return t(i16, "");
        }
        SparseArray sparseArray = this.f266067p;
        if (sparseArray.indexOfKey(i16) >= 0) {
            return t(i16, (String) sparseArray.get(i16));
        }
        int i17 = !x8.K0("") ? 1 : 0;
        int i18 = i16;
        while (i17 <= sparseArray.size()) {
            if (sparseArray.indexOfKey(i18) >= 0) {
                i17++;
            }
            i18--;
            if (i18 < 0) {
                break;
            }
        }
        int i19 = i16 - i17;
        if (!this.f266065n.moveToPosition(i19)) {
            m2.j("MicroMsg.ContactMgrUIBase", "create contact item error: position=%d | index=%d", Integer.valueOf(i16), Integer.valueOf(i19));
            return null;
        }
        d3 d3Var = new d3();
        d3Var.convertFrom(this.f266065n);
        com.tencent.mm.ui.contact.item.u uVar = new com.tencent.mm.ui.contact.item.u(i16);
        uVar.f(d3Var);
        if (d3.E4(d3Var.h1())) {
            uVar.f193914e = false;
            uVar.f193917h = false;
            uVar.f193916g = false;
            uVar.E = true;
        } else {
            uVar.f193914e = this.f194114f;
            uVar.f193917h = this.f194115g;
            uVar.E = false;
        }
        return uVar;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        m2.j("MicroMsg.ContactMgrUIBase", "finish!", null);
        Cursor cursor = this.f266065n;
        if (cursor != null) {
            cursor.close();
            this.f266065n = null;
        }
    }

    @Override // com.tencent.mm.ui.contact.z4
    public int r(String str) {
        HashMap map = this.f266066o;
        if (map == null || !map.containsKey(str)) {
            return -1;
        }
        return ((Integer) map.get(str)).intValue() + this.f194112d.M3().getHeaderViewsCount();
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        Cursor cursor = this.f266065n;
        if (cursor != null) {
            cursor.close();
            this.f266065n = null;
        }
        HashMap map = this.f266066o;
        map.clear();
        SparseArray sparseArray = this.f266067p;
        sparseArray.clear();
        j1.i();
        this.f266065n = ((u1) ((i3) j1.s(i3.class))).fa().U(null, this.f266068q, v(), "", this.f194328m);
        String strV = v();
        String str = this.f266068q;
        List list = this.f194328m;
        String[] strArrW = b2.w(null, strV, "", str, list);
        int[] iArrU = b2.u(null, v(), "", list, this.f266068q);
        if (strArrW != null && iArrU != null) {
            int i16 = !x8.K0("") ? 1 : 0;
            for (int i17 = 0; i17 < strArrW.length; i17++) {
                if (i17 < iArrU.length) {
                    map.put(strArrW[i17], Integer.valueOf(iArrU[i17] + i16));
                    sparseArray.put(iArrU[i17] + i16, strArrW[i17]);
                    i16++;
                }
            }
        }
        m2.j("MicroMsg.ContactMgrUIBase", "datacount:%d headerPosMap=%s, getdat: %s, this.query: %s.", Integer.valueOf(this.f266065n.getCount()), map.toString(), v(), this.f266068q);
        h();
        notifyDataSetChanged();
    }

    public com.tencent.mm.ui.contact.item.d t(int i16, String str) {
        com.tencent.mm.ui.contact.item.n0 n0Var = new com.tencent.mm.ui.contact.item.n0(i16);
        n0Var.f193980x = str;
        return n0Var;
    }

    public int u() {
        Cursor cursor = this.f266065n;
        if (cursor != null) {
            return cursor.getCount();
        }
        return 0;
    }

    public abstract String v();
}
