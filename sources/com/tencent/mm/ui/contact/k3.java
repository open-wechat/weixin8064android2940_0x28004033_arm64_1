package com.tencent.mm.ui.contact;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class k3 extends z4 {

    /* renamed from: n */
    public Cursor f194051n;

    public k3(MMBaseSelectContactUI mMBaseSelectContactUI, boolean z16, List list, List list2) {
        super(mMBaseSelectContactUI, list2, true, z16);
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (list2 != null) {
            arrayList.removeAll(list2);
        }
        if (arrayList.isEmpty()) {
            rg0.j1.i();
            this.f194051n = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().D();
        } else {
            rg0.j1.i();
            this.f194051n = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().B(arrayList);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f194051n.getCount();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        if (i16 < 0 || !this.f194051n.moveToPosition(i16)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CustomContactAdapter", "create Data Item Error position=%d", Integer.valueOf(i16));
            return null;
        }
        com.tencent.mm.ui.contact.item.u uVar = new com.tencent.mm.ui.contact.item.u(i16);
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.convertFrom(this.f194051n);
        uVar.f(d3Var);
        uVar.f193914e = this.f194114f;
        return uVar;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CustomContactAdapter", "finish!", null);
        Cursor cursor = this.f194051n;
        if (cursor != null) {
            cursor.close();
            this.f194051n = null;
        }
    }
}
