package com.tencent.mm.ui.contact;

import android.database.Cursor;
import android.util.SparseArray;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes7.dex */
public class h0 extends z4 implements ht4.x0 {
    public int A;
    public final boolean B;
    public final boolean C;
    public final List D;
    public final List E;
    public final j1 F;

    /* renamed from: n */
    public final i0 f193807n;

    /* renamed from: o */
    public int f193808o;

    /* renamed from: p */
    public int f193809p;

    /* renamed from: q */
    public int f193810q;

    /* renamed from: r */
    public int f193811r;

    /* renamed from: s */
    public int f193812s;

    /* renamed from: t */
    public int f193813t;

    /* renamed from: u */
    public int f193814u;

    /* renamed from: v */
    public int f193815v;

    /* renamed from: w */
    public int f193816w;

    /* renamed from: x */
    public HashMap f193817x;

    /* renamed from: y */
    public SparseArray f193818y;

    /* renamed from: z */
    public Cursor f193819z;

    public h0(MMBaseSelectContactUI mMBaseSelectContactUI, List list, List list2, List list3, boolean z16, boolean z17, i0 i0Var, boolean z18, boolean z19, boolean z26) {
        super(mMBaseSelectContactUI, list3, z16, z17, z18);
        this.f193808o = Integer.MAX_VALUE;
        this.f193809p = Integer.MAX_VALUE;
        this.f193810q = Integer.MAX_VALUE;
        this.f193811r = Integer.MAX_VALUE;
        this.f193812s = Integer.MAX_VALUE;
        this.f193813t = Integer.MAX_VALUE;
        this.f193814u = Integer.MAX_VALUE;
        this.f193815v = Integer.MAX_VALUE;
        this.f193816w = Integer.MAX_VALUE;
        this.f193817x = null;
        this.f193818y = null;
        this.A = 0;
        this.B = false;
        this.C = false;
        this.F = new j1();
        this.B = z19;
        this.C = z26;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphabetContactAdapter", "create!", null);
        if (i0Var != null) {
            this.f193807n = i0Var;
        } else {
            this.f193807n = new i0();
        }
        this.E = list;
        this.D = list2;
        rg0.j1.i();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().a(this);
        s();
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphabetContactAdapter", "onNotifyChange evnet = " + i16, null);
        if (y0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphabetContactAdapter", "onNotifyChange stg = " + y0Var.toString(), null);
        }
        if (obj != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphabetContactAdapter", "onNotifyChange obj = " + obj.toString(), null);
        }
        if (obj != null) {
            rg0.j1.i();
            com.tencent.mm.storage.d3 d3VarL = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().L(obj.toString());
            if (d3VarL == null || !d3VarL.u2()) {
                return;
            }
            s();
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        int count = this.f193819z.getCount();
        SparseArray sparseArray = this.f193818y;
        return count + (sparseArray == null ? 0 : sparseArray.size());
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        int i17 = this.f193816w;
        k4 k4Var = this.f194112d;
        if (i16 == i17) {
            return t(i16, k4Var.getActivity().getString(R.string.ig1));
        }
        int i18 = this.f193808o;
        i0 i0Var = this.f193807n;
        if (i16 == i18) {
            return t(i16, i0Var.f193872m);
        }
        if (i16 == this.f193809p) {
            return t(i16, k4Var.getActivity().getString(R.string.ifm));
        }
        if (i16 == this.f193810q) {
            return t(i16, k4Var.getActivity().getString(R.string.ifw));
        }
        if (i16 == this.f193811r) {
            return t(i16, k4Var.getActivity().getString(R.string.ifx));
        }
        if (i16 == this.f193812s) {
            return t(i16, k4Var.getActivity().getString(R.string.iff));
        }
        if (i16 == this.f193813t) {
            return t(i16, k4Var.getActivity().getString(R.string.dw));
        }
        if (i16 == this.f193814u) {
            return t(i16, k4Var.getActivity().getString(R.string.ift));
        }
        if (i16 == this.f193815v) {
            return new com.tencent.mm.ui.contact.item.d1(i16);
        }
        if (this.f193818y.indexOfKey(i16) >= 0) {
            return t(i16, (String) this.f193818y.get(i16));
        }
        int i19 = i16;
        int i26 = 0;
        while (i26 <= this.f193818y.size()) {
            if (this.f193818y.indexOfKey(i19) >= 0) {
                i26++;
            }
            i19--;
            if (i19 < 0) {
                break;
            }
        }
        int i27 = i16 - i26;
        if (!this.f193819z.moveToPosition(i27)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphabetContactAdapter", "create contact item error: position=%d | index=%d", Integer.valueOf(i16), Integer.valueOf(i27));
            return null;
        }
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.convertFrom(this.f193819z);
        com.tencent.mm.ui.contact.item.u uVar = new com.tencent.mm.ui.contact.item.u(i16);
        uVar.f(d3Var);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(i0Var.f193873n)) {
            uVar.f193926q = i0Var.f193873n;
        }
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
        uVar.f193912c = this.B;
        uVar.F = this.C;
        return uVar;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AlphabetContactAdapter", "finish!", null);
        Cursor cursor = this.f193819z;
        if (cursor != null) {
            cursor.close();
            this.f193819z = null;
        }
        rg0.j1.i();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().e(this);
    }

    @Override // com.tencent.mm.ui.contact.o4
    public int m() {
        return this.A;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public boolean o(com.tencent.mm.ui.contact.item.d dVar) {
        int i16 = dVar.f193911b + 1;
        int[] iArr = {this.f193816w, this.f193808o, this.f193809p, this.f193810q, this.f193811r, this.f193812s, this.f193813t, this.f193814u};
        for (int i17 = 0; i17 < 8; i17++) {
            if (i16 == iArr[i17]) {
                return true;
            }
        }
        return this.f193818y.indexOfKey(i16) >= 0;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public int r(String str) {
        if (str.equals("\u2191")) {
            return 0;
        }
        HashMap map = this.f193817x;
        if (map == null || !map.containsKey(str)) {
            return -1;
        }
        return ((Integer) this.f193817x.get(str)).intValue() + this.f194112d.M3().getHeaderViewsCount();
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0246 A[PHI: r14
  0x0246: PHI (r14v7 int) = (r14v6 int), (r14v8 int) binds: [B:230:0x0237, B:232:0x0243] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0483  */
    @Override // com.tencent.mm.ui.contact.z4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s() {
        /*
            Method dump skipped, instructions count: 1260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.h0.s():void");
    }

    public final com.tencent.mm.ui.contact.item.d t(int i16, String str) {
        com.tencent.mm.ui.contact.item.n0 n0Var = new com.tencent.mm.ui.contact.item.n0(i16);
        n0Var.f193980x = str;
        n0Var.f193912c = this.B;
        return n0Var;
    }

    public final void u(int i16, String str) {
        this.f193817x.put(str, Integer.valueOf(i16));
        this.f193818y.put(i16, str);
    }

    public h0(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, boolean z17, i0 i0Var) {
        this(mMBaseSelectContactUI, null, null, list, z16, z17, i0Var, false, false, false);
    }
}
