package com.tencent.mm.plugin.remittance.ui;

import android.database.Cursor;
import android.database.MergeCursor;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class e2 extends com.tencent.mm.ui.contact.z4 implements ht4.x0 {

    /* renamed from: n */
    public Cursor f148372n;

    /* renamed from: o */
    public int f148373o;

    /* renamed from: p */
    public int f148374p;

    /* renamed from: q */
    public final List f148375q;

    /* renamed from: r */
    public final int f148376r;

    /* renamed from: s */
    public int f148377s;

    public e2(MMBaseSelectContactUI mMBaseSelectContactUI, List list, List list2, int i16, boolean z16) {
        super(mMBaseSelectContactUI, list2, z16, false);
        this.f148377s = 0;
        this.f148375q = list;
        this.f148376r = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentConversationAdapter", "create!", null);
        s();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().a(this);
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        s();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f148372n.getCount() + this.f148377s;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0019  */
    @Override // com.tencent.mm.ui.contact.o4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.ui.contact.item.d j(int r6) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.ui.e2.j(int):com.tencent.mm.ui.contact.item.d");
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentConversationAdapter", "finish!", null);
        Cursor cursor = this.f148372n;
        if (cursor != null) {
            cursor.close();
            this.f148372n = null;
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().e(this);
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        int count;
        List list;
        Cursor cursorD;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecentConversationAdapter", "resetData", null);
        Cursor cursor = this.f148372n;
        if (cursor != null) {
            cursor.close();
            this.f148372n = null;
        }
        this.f148377s = 0;
        ArrayList arrayList = new ArrayList();
        this.f148373o = -1;
        this.f148374p = -1;
        com.tencent.mm.ui.contact.k4 k4Var = this.f194112d;
        List list2 = this.f148375q;
        if (list2 == null || list2.size() <= 0) {
            count = 0;
        } else {
            rg0.j1.i();
            Cursor cursorC = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().C(list2);
            arrayList.add(cursorC);
            count = cursorC.getCount();
            if (count > 0) {
                this.f148373o = k4Var.M3().getHeaderViewsCount();
                this.f148377s++;
            } else {
                this.f148373o = -1;
            }
        }
        List list3 = this.f194328m;
        if (list3 != null) {
            list3.addAll(list2);
            list = list3;
        } else {
            list = list2;
        }
        int i16 = this.f148376r;
        if (i16 == 1 || i16 == 3) {
            com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            ht4.e0 e0Var = no.a.K1;
            cursorD = q3VarGa.D(1, list, null, this.f194327i, "");
        } else {
            com.tencent.mm.storage.q3 q3VarGa2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            ht4.e0 e0Var2 = no.a.K1;
            cursorD = q3VarGa2.D(3, list, null, this.f194327i, "");
        }
        if (cursorD.getCount() > 0) {
            this.f148377s++;
            if (count > 0) {
                this.f148374p = this.f148373o + count + 1;
            } else {
                this.f148374p = k4Var.M3().getHeaderViewsCount();
            }
        } else {
            this.f148374p = -1;
        }
        arrayList.add(cursorD);
        this.f148372n = new MergeCursor((Cursor[]) arrayList.toArray(new Cursor[0]));
    }
}
