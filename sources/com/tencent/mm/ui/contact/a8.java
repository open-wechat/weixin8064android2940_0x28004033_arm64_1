package com.tencent.mm.ui.contact;

import android.content.Context;
import android.database.Cursor;
import com.tencent.mm.R;
import com.tencent.mm.ui.contact.OpenIMAddressUI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class a8 extends e {
    public final HashSet U;
    public final String V;
    public OpenIMAddressUI.OpenIMAddressUIFragment W;
    public List X;

    public a8(Context context, String str, String str2, int i16, boolean z16, String str3) {
        super(context, str, str2, i16, z16);
        this.U = new HashSet();
        this.X = null;
        this.V = str3;
    }

    @Override // com.tencent.mm.ui.contact.e
    public void A(com.tencent.mm.storage.g gVar, d dVar) {
        CharSequence charSequenceIa;
        gVar.getClass();
        try {
            if (com.tencent.mm.storage.d3.d4(gVar.e())) {
                mx0.b0 b0Var = (mx0.b0) bv4.n0.c(mx0.b0.class);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                String strC = gVar.c();
                is4.a.h(this.f195897h, R.dimen.ia);
                ((ox0.i2) b0Var).getClass();
                charSequenceIa = com.tencent.mm.pluginsdk.ui.span.a0.i(context, strC);
            } else {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                Context context2 = this.f195897h;
                String strC2 = gVar.c();
                String strE = gVar.e();
                if (strC2 == null || strC2.length() <= 0) {
                    strC2 = strE;
                }
                charSequenceIa = ((w90.e) xVar).Ia(context2, strC2, is4.a.h(this.f195897h, R.dimen.ia));
            }
        } catch (Exception unused) {
            charSequenceIa = null;
        }
        if (charSequenceIa == null) {
            charSequenceIa = "";
        }
        dVar.f193719b.setText(charSequenceIa);
    }

    @Override // com.tencent.mm.ui.contact.e
    public void B(com.tencent.mm.storage.g gVar, d dVar) {
        String str = gVar.field_descWordingId;
        HashSet hashSet = this.U;
        if (hashSet.contains(str)) {
            return;
        }
        hashSet.add(str);
        ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(gVar.field_openImAppid, str);
    }

    @Override // com.tencent.mm.ui.contact.e
    public Cursor D() {
        System.currentTimeMillis();
        wx0.d dVarDa = ((lx0.l) bv4.n0.c(lx0.l.class)).da();
        dVarDa.getClass();
        LinkedList linkedList = new LinkedList();
        Cursor cursorA = dVarDa.f417826d.a("select distinct appid from OpenIMAppIdInfo where acctTypeId=? ", new String[]{this.V}, 2);
        if (cursorA.moveToFirst()) {
            do {
                String string = cursorA.getString(0);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    linkedList.add(string);
                }
            } while (cursorA.moveToNext());
        }
        cursorA.close();
        Cursor cursorR = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).R(this.f193747y, com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a), linkedList);
        if (cursorR instanceof yu4.k) {
            cursorR = new yu4.g(new yu4.e[]{(yu4.e) xu4.d.a(), (yu4.k) cursorR});
        }
        System.currentTimeMillis();
        return cursorR;
    }

    @Override // com.tencent.mm.ui.contact.e
    public String E(com.tencent.mm.storage.g gVar, int i16) {
        String str = gVar.field_descWording;
        return com.tencent.mm.sdk.platformtools.x8.K0(str) ? "#" : str;
    }

    @Override // com.tencent.mm.ui.contact.e, com.tencent.mm.ui.l3
    /* renamed from: F */
    public com.tencent.mm.storage.g getItem(int i16) {
        if (!N()) {
            return super.getItem(i16);
        }
        if (i16 < 0 || i16 >= M().size()) {
            return null;
        }
        com.tencent.mm.storage.g gVar = (com.tencent.mm.storage.g) M().get(i16);
        gVar.f();
        return gVar;
    }

    @Override // com.tencent.mm.ui.contact.e
    public int G(com.tencent.mm.storage.g gVar, int i16) {
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("OpenIMContactAdapter", "contact is null, position:%d", Integer.valueOf(i16));
            return -1;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(gVar.field_descWording)) {
            return -1;
        }
        return gVar.field_descWording.hashCode();
    }

    public final List M() {
        List list = this.X;
        if (list != null) {
            return list;
        }
        this.X = new ArrayList();
        int count = super.getCount();
        boolean z16 = false;
        for (int i16 = 0; i16 < count; i16++) {
            this.X.add(super.getItem(i16));
        }
        if (N()) {
            com.tencent.mm.storage.d3 d3VarQ = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).q("wxid_wi_1d142z0zdj03");
            com.tencent.mm.storage.g gVar = new com.tencent.mm.storage.g();
            gVar.b(d3VarQ);
            int i17 = 0;
            while (true) {
                if (i17 >= this.X.size()) {
                    break;
                }
                String str = ((com.tencent.mm.storage.g) this.X.get(i17)).field_descWordingQuanpin;
                String str2 = gVar.field_descWordingQuanpin;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str) && !com.tencent.mm.sdk.platformtools.x8.K0(str2) && str.compareTo(str2) > 0) {
                    this.X.add(i17, gVar);
                    z16 = true;
                    break;
                }
                i17++;
            }
            if (!z16) {
                this.X.add(gVar);
            }
        }
        return this.X;
    }

    public final boolean N() {
        com.tencent.mm.storage.d3 d3VarQ;
        if (((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).da("wxid_wi_1d142z0zdj03") && (d3VarQ = ((com.tencent.mm.storage.o3) nt0.n8.b().r()).q("wxid_wi_1d142z0zdj03")) != null) {
            return d3VarQ.u2();
        }
        return false;
    }

    @Override // com.tencent.mm.ui.contact.e, ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        if (obj != null && (obj instanceof String) && y0Var == nt0.n8.b().r() && com.tencent.mm.storage.d3.d4((String) obj)) {
            this.W.f193601o = true;
        }
    }

    @Override // com.tencent.mm.ui.contact.e, com.tencent.mm.ui.l3, android.widget.Adapter
    public int getCount() {
        return N() ? super.getCount() + 1 : super.getCount();
    }
}
