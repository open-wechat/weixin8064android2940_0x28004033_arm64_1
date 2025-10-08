package com.tencent.mm.plugin.aa.ui;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.contact.MMBaseSelectContactUI;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class w1 extends com.tencent.mm.ui.contact.e5 {

    /* renamed from: n, reason: collision with root package name */
    public String[] f68641n;

    /* renamed from: o, reason: collision with root package name */
    public Cursor f68642o;

    /* renamed from: p, reason: collision with root package name */
    public final String f68643p;

    /* renamed from: q, reason: collision with root package name */
    public String f68644q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f68645r;

    public w1(MMBaseSelectContactUI mMBaseSelectContactUI, String str, List list, List list2, boolean z16) {
        super(mMBaseSelectContactUI, null, true, 0);
        this.f68643p = str;
        this.f68645r = z16;
        if (list != null) {
            this.f68641n = x8.d1(list);
        }
    }

    @Override // com.tencent.mm.ui.contact.e5, android.widget.Adapter
    public int getCount() {
        Cursor cursor = this.f68642o;
        if (cursor == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        if (!this.f68642o.moveToPosition(i16)) {
            return null;
        }
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        d3Var.convertFrom(this.f68642o);
        com.tencent.mm.ui.contact.item.u uVar = new com.tencent.mm.ui.contact.item.u(i16);
        uVar.f(d3Var);
        uVar.f193914e = true;
        uVar.f193920k = true;
        if (com.tencent.mm.storage.d3.d4(d3Var.h1()) || com.tencent.mm.storage.d3.g4(d3Var.h1())) {
            uVar.f193919j = true;
        }
        uVar.f193923n = Boolean.valueOf(this.f68645r).booleanValue();
        uVar.f193924o = Boolean.valueOf(iz0.o.o(this.f68643p, d3Var.h1())).booleanValue();
        return uVar;
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.o4
    public void k() {
        super.k();
        Cursor cursor = this.f68642o;
        if (cursor != null) {
            cursor.close();
            this.f68642o = null;
        }
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.n4
    public void s(String str, int[] iArr, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AASelectSearchContactItem", "doSearch: %s", str);
        h();
        this.f68644q = str;
        Cursor cursor = this.f68642o;
        if (cursor != null) {
            cursor.close();
            this.f68642o = null;
        }
        if (!x8.K0(this.f68644q) && this.f68641n != null) {
            rg0.j1.i();
            this.f68642o = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().V(this.f68641n, "@all.chatroom", this.f68644q, new LinkedList(), null);
        }
        notifyDataSetChanged();
        f(str, true);
    }
}
