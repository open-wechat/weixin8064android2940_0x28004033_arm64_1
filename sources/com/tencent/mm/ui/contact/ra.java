package com.tencent.mm.ui.contact;

import android.database.Cursor;
import android.util.SparseArray;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class ra extends z4 {

    /* renamed from: n, reason: collision with root package name */
    public Cursor f194214n;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f194215o;

    /* renamed from: p, reason: collision with root package name */
    public final SparseArray f194216p;

    /* renamed from: q, reason: collision with root package name */
    public String f194217q;

    /* renamed from: r, reason: collision with root package name */
    public final List f194218r;

    /* renamed from: s, reason: collision with root package name */
    public final int f194219s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ SelectContactsFromRangeUI f194220t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(SelectContactsFromRangeUI selectContactsFromRangeUI, k4 k4Var, int i16) {
        super(k4Var, qp4.c.a(), true, false);
        this.f194220t = selectContactsFromRangeUI;
        this.f194215o = new HashMap();
        this.f194216p = new SparseArray();
        this.f194217q = "";
        this.f194218r = new LinkedList();
        this.f194219s = i16;
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor = this.f194214n;
        if (cursor == null) {
            return 0;
        }
        int count = cursor.getCount();
        SparseArray sparseArray = this.f194216p;
        return count + (sparseArray != null ? sparseArray.size() : 0);
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        SparseArray sparseArray = this.f194216p;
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
        int i19 = i16 - i18;
        if (!this.f194214n.moveToPosition(i19)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactsFromRangeUI", "create contact item error: position=%d | index=%d", Integer.valueOf(i16), Integer.valueOf(i19));
            return null;
        }
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.convertFrom(this.f194214n);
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactsFromRangeUI", "finish!", null);
        Cursor cursor = this.f194214n;
        if (cursor != null) {
            cursor.close();
            this.f194214n = null;
        }
    }

    @Override // com.tencent.mm.ui.contact.z4
    public int r(String str) {
        HashMap map = this.f194215o;
        if (map == null || !map.containsKey(str)) {
            return -1;
        }
        return ((Integer) map.get(str)).intValue() + this.f194112d.M3().getHeaderViewsCount();
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        String[] strArr;
        Cursor cursor = this.f194214n;
        if (cursor != null) {
            cursor.close();
            this.f194214n = null;
        }
        HashMap map = this.f194215o;
        map.clear();
        SparseArray sparseArray = this.f194216p;
        sparseArray.clear();
        SelectContactsFromRangeUI selectContactsFromRangeUI = this.f194220t;
        if (("@all.contact.android".equals(selectContactsFromRangeUI.G) || "@all.contact.without.chatroom.without.openim".equals(selectContactsFromRangeUI.G)) && ((strArr = selectContactsFromRangeUI.H) == null || strArr.length == 0)) {
            return;
        }
        rg0.j1.i();
        this.f194214n = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().U(selectContactsFromRangeUI.H, this.f194217q, selectContactsFromRangeUI.G, "", this.f194328m);
        String[] strArr2 = selectContactsFromRangeUI.H;
        String str = selectContactsFromRangeUI.G;
        String str2 = this.f194217q;
        List list = this.f194328m;
        String[] strArrW = nt0.b2.w(strArr2, str, "", str2, list);
        int[] iArrU = nt0.b2.u(selectContactsFromRangeUI.H, selectContactsFromRangeUI.G, "", list, this.f194217q);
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
        List list = this.f194218r;
        if (((LinkedList) list).contains(str)) {
            ((LinkedList) list).remove(str);
        } else {
            int size = ((LinkedList) list).size();
            int i16 = this.f194219s;
            if (size >= i16) {
                SelectContactsFromRangeUI selectContactsFromRangeUI = this.f194220t;
                tw4.e1.s(selectContactsFromRangeUI.getContext(), selectContactsFromRangeUI.getString(R.string.f45852ea, Integer.valueOf(i16)), "", new qa(this));
                return;
            }
            ((LinkedList) list).add(str);
        }
        notifyDataSetChanged();
    }
}
