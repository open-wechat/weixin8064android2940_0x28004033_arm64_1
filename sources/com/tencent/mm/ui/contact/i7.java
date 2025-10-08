package com.tencent.mm.ui.contact;

import android.database.Cursor;
import android.util.SparseArray;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class i7 extends z4 {

    /* renamed from: n */
    public Cursor f193882n;

    /* renamed from: o */
    public final HashMap f193883o;

    /* renamed from: p */
    public final SparseArray f193884p;

    /* renamed from: q */
    public String f193885q;

    /* renamed from: r */
    public final List f193886r;

    /* renamed from: s */
    public final /* synthetic */ OnlyChatContactMgrUI f193887s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(OnlyChatContactMgrUI onlyChatContactMgrUI, k4 k4Var) {
        super(k4Var, qp4.c.a(), true, false);
        this.f193887s = onlyChatContactMgrUI;
        this.f193883o = new HashMap();
        this.f193884p = new SparseArray();
        this.f193885q = "";
        this.f193886r = new LinkedList();
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int count = this.f193882n.getCount();
        SparseArray sparseArray = this.f193884p;
        return count + (sparseArray == null ? 0 : sparseArray.size()) + 1;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        if (i16 == 0) {
            String string = this.f193887s.getString(R.string.ee);
            com.tencent.mm.ui.contact.item.n0 n0Var = new com.tencent.mm.ui.contact.item.n0(i16);
            n0Var.f193980x = string;
            return n0Var;
        }
        SparseArray sparseArray = this.f193884p;
        if (sparseArray.indexOfKey(i16) >= 0) {
            String str = (String) sparseArray.get(i16);
            com.tencent.mm.ui.contact.item.n0 n0Var2 = new com.tencent.mm.ui.contact.item.n0(i16);
            n0Var2.f193980x = str;
            return n0Var2;
        }
        int i17 = i16;
        int i18 = 1;
        while (i18 <= sparseArray.size()) {
            if (sparseArray.indexOfKey(i17) >= 0) {
                i18++;
            }
            i17--;
            if (i17 < 0) {
                break;
            }
        }
        int i19 = i16 - i18;
        if (!this.f193882n.moveToPosition(i19)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlyChatContactMgrUI", "create contact item error: position=%d | index=%d", Integer.valueOf(i16), Integer.valueOf(i19));
            return null;
        }
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.convertFrom(this.f193882n);
        com.tencent.mm.ui.contact.item.u uVar = new com.tencent.mm.ui.contact.item.u(i16);
        uVar.f(d3Var);
        if (com.tencent.mm.storage.d3.E4(d3Var.h1())) {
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlyChatContactMgrUI", "finish!", null);
        Cursor cursor = this.f193882n;
        if (cursor != null) {
            cursor.close();
            this.f193882n = null;
        }
    }

    @Override // com.tencent.mm.ui.contact.z4
    public int r(String str) {
        HashMap map = this.f193883o;
        if (map == null || !map.containsKey(str)) {
            return -1;
        }
        return ((Integer) map.get(str)).intValue() + this.f194112d.M3().getHeaderViewsCount();
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        Cursor cursor = this.f193882n;
        if (cursor != null) {
            cursor.close();
            this.f193882n = null;
        }
        HashMap map = this.f193883o;
        map.clear();
        SparseArray sparseArray = this.f193884p;
        sparseArray.clear();
        rg0.j1.i();
        this.f193882n = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().U(null, this.f193885q, "@social.black.android", "", this.f194328m);
        String str = this.f193885q;
        List list = this.f194328m;
        String[] strArrW = nt0.b2.w(null, "@social.black.android", "", str, list);
        int[] iArrU = nt0.b2.u(null, "@social.black.android", "", list, this.f193885q);
        if (strArrW != null && iArrU != null) {
            int i16 = 1;
            for (int i17 = 0; i17 < strArrW.length; i17++) {
                if (i17 < iArrU.length) {
                    map.put(strArrW[i17], Integer.valueOf(iArrU[i17] + i16));
                    sparseArray.put(iArrU[i17] + i16, strArrW[i17]);
                    i16++;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OnlyChatContactMgrUI", "datacount:%d headerPosMap=%s", Integer.valueOf(this.f193882n.getCount()), map.toString());
        h();
        notifyDataSetChanged();
    }

    public int t() {
        Cursor cursor = this.f193882n;
        if (cursor != null) {
            return cursor.getCount();
        }
        return 0;
    }
}
